package com.pearlink.app.data.remote

import android.util.Base64
import android.util.Log
import com.pearlink.app.data.local.CertificateManager
import com.pearlink.app.data.local.PearLinkDataStore
import io.grpc.ManagedChannel
import io.grpc.Metadata
import io.grpc.okhttp.OkHttpChannelBuilder
import io.grpc.stub.MetadataUtils
import kotlinx.coroutines.flow.first
import java.io.ByteArrayInputStream
import java.security.KeyStore
import java.security.SecureRandom
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory

@Singleton
class GrpcClient @Inject constructor(
    private val dataStore: PearLinkDataStore,
    private val certificateManager: CertificateManager
) {
    private var channel: ManagedChannel? = null

    companion object {
        private const val TAG = "GrpcClient"
        private const val CONNECT_TIMEOUT_SECONDS = 5L
        private const val KEEPALIVE_SECONDS = 30L
        private const val KEEPALIVE_TIMEOUT_SECONDS = 10L
        private const val IDLE_TIMEOUT_MINUTES = 5L
        private const val AUTH_TOKEN_KEY = "x-pearlink-auth"
    }

    /**
     * Get or create a gRPC channel using TLS with the stored CA cert.
     */
    suspend fun getChannel(): ManagedChannel {
        val existing = channel
        if (existing != null && !existing.isShutdown && !existing.isTerminated) {
            return existing
        }

        val host = dataStore.grpcHost.first()
        val port = dataStore.grpcPort.first()

        val newChannel = createSecureChannel(host, port)
        channel = newChannel
        return newChannel
    }

    /**
     * Create a channel for the initial pairing handshake.
     * Uses TLS with the CA cert from the QR code for server verification.
     * No client cert is presented (server doesn't require mTLS).
     */
    fun createPairingChannel(host: String, port: Int, caCertPem: String): ManagedChannel {
        return try {
            val sslContext = createTlsContextFromCaCert(caCertPem)
            OkHttpChannelBuilder
                .forAddress(host, port)
                .sslSocketFactory(sslContext.socketFactory)
                .keepAliveTime(KEEPALIVE_SECONDS, TimeUnit.SECONDS)
                .build()
        } catch (e: Exception) {
            Log.w(TAG, "Failed to create TLS pairing channel, falling back to plaintext: ${e.message}")
            // Fallback to plaintext if TLS setup fails (e.g., cert parsing issue)
            OkHttpChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .keepAliveTime(KEEPALIVE_SECONDS, TimeUnit.SECONDS)
                .build()
        }
    }

    /**
     * Create a TLS channel using stored certs for post-pairing communication.
     */
    private suspend fun createSecureChannel(host: String, port: Int): ManagedChannel {
        val caCert = dataStore.caCert.first()

        // Use TLS with CA cert for server verification
        if (caCert.isNotBlank() && certificateManager.isCACertValid()) {
            val clientCert = dataStore.clientCert.first()
            val clientKey = dataStore.clientKey.first()

            val builder = OkHttpChannelBuilder
                .forAddress(host, port)
                .keepAliveTime(KEEPALIVE_SECONDS, TimeUnit.SECONDS)
                .keepAliveTimeout(KEEPALIVE_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .idleTimeout(IDLE_TIMEOUT_MINUTES, TimeUnit.MINUTES)

            // If we have client certs, use them for mTLS
            if (clientCert.isNotBlank() && clientKey.isNotBlank()) {
                val sslContext = certificateManager.getSSLContext(clientCert, clientKey)
                builder.sslSocketFactory(sslContext.socketFactory)
            } else {
                // TLS with just CA cert (server-only verification)
                val sslContext = createTlsContextFromCaCert(caCert)
                builder.sslSocketFactory(sslContext.socketFactory)
            }

            // Add device ID header to all requests
            val deviceId = dataStore.deviceId.first()
            if (deviceId.isNotBlank()) {
                val metadata = Metadata()
                metadata.put(
                    Metadata.Key.of(AUTH_TOKEN_KEY, Metadata.ASCII_STRING_MARSHALLER),
                    deviceId
                )
                builder.intercept(MetadataUtils.newAttachHeadersInterceptor(metadata))
            }

            return builder.build()
        }

        // No CA cert stored — use plaintext (pre-pairing or error state)
        Log.w(TAG, "No CA cert available, using plaintext channel")
        return OkHttpChannelBuilder
            .forAddress(host, port)
            .usePlaintext()
            .keepAliveTime(KEEPALIVE_SECONDS, TimeUnit.SECONDS)
            .build()
    }

    /**
     * Create an SSLContext that trusts only the given CA certificate PEM.
     */
    private fun createTlsContextFromCaCert(caCertPem: String): SSLContext {
        val cleaned = caCertPem
            .replace("-----BEGIN CERTIFICATE-----", "")
            .replace("-----END CERTIFICATE-----", "")
            .replace("\\s".toRegex(), "")
        val decoded = Base64.decode(cleaned, Base64.DEFAULT)
        val cf = CertificateFactory.getInstance("X.509")
        val cert = cf.generateCertificate(ByteArrayInputStream(decoded)) as X509Certificate

        val trustStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null)
            setCertificateEntry("server_ca", cert)
        }
        val tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
        tmf.init(trustStore)

        val sslContext = SSLContext.getInstance("TLS")
        sslContext.init(null, tmf.trustManagers, SecureRandom())
        return sslContext
    }

    fun shutdown() {
        try {
            channel?.shutdown()?.awaitTermination(5, TimeUnit.SECONDS)
        } catch (_: Exception) { }
        channel = null
    }

    fun isConnected(): Boolean {
        val ch = channel ?: return false
        return !ch.isShutdown && !ch.isTerminated
    }
}
