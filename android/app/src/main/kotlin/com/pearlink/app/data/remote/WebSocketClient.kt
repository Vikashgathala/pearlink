package com.pearlink.app.data.remote

import com.pearlink.app.data.local.CertificateManager
import com.pearlink.app.data.local.PearLinkDataStore
import kotlinx.coroutines.flow.first
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString
import java.time.Duration
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WebSocketClient @Inject constructor(
    private val dataStore: PearLinkDataStore,
    private val certificateManager: CertificateManager
) {
    private var webSocket: WebSocket? = null
    private var client: OkHttpClient? = null

    /**
     * Connect via secure WebSocket (wss://) with cert pinning.
     * Falls back to ws:// only if no certs are available.
     */
    suspend fun connect(listener: WebSocketListener) {
        val host = dataStore.grpcHost.first()
        val port = dataStore.grpcPort.first()
        val deviceId = dataStore.deviceId.first()
        val clientCert = dataStore.clientCert.first()
        val clientKey = dataStore.clientKey.first()

        val builder = OkHttpClient.Builder()
            .pingInterval(Duration.ofSeconds(15))
            .connectTimeout(Duration.ofSeconds(10))
            .readTimeout(Duration.ofSeconds(0)) // No read timeout for WS

        // TLS with cert pinning if certs are available
        if (clientCert.isNotBlank() && clientKey.isNotBlank() && certificateManager.isCACertValid()) {
            val sslContext = certificateManager.getSSLContext(clientCert, clientKey)
            val trustManager = certificateManager.getPinnedTrustManager()
            if (trustManager != null) {
                builder.sslSocketFactory(sslContext.socketFactory, trustManager)
            }
        }

        client = builder.build()

        val scheme = if (clientCert.isNotBlank()) "wss" else "ws"
        val request = Request.Builder()
            .url("$scheme://$host:${port + 1}/ws")
            .addHeader("X-PearLink-Device", deviceId)
            .addHeader("X-PearLink-Version", "1.0.0")
            .build()

        webSocket = client?.newWebSocket(request, listener)
    }

    fun send(data: ByteArray): Boolean {
        return webSocket?.send(ByteString.of(*data)) ?: false
    }

    fun send(text: String): Boolean {
        return webSocket?.send(text) ?: false
    }

    fun disconnect() {
        webSocket?.close(1000, "Client disconnect")
        webSocket = null
        client?.dispatcher?.executorService?.shutdown()
        client = null
    }

    fun isConnected(): Boolean = webSocket != null
}
