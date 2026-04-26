package com.pearlink.app.data.local

import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.io.ByteArrayInputStream
import java.security.KeyFactory
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.MessageDigest
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.security.spec.PKCS8EncodedKeySpec
import javax.inject.Inject
import javax.inject.Singleton
import javax.net.ssl.KeyManagerFactory
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager

@Singleton
class CertificateManager @Inject constructor() {
    private val keyStore: KeyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

    companion object {
        private const val KEY_ALIAS = "pearlink_client_key"
        private const val CA_ALIAS = "pearlink_ca_cert"
        private const val CLIENT_CERT_ALIAS = "pearlink_client_cert"
    }

    /**
     * Generate an EC P-256 key pair in the Android hardware-backed Keystore.
     * On devices with StrongBox, keys are stored in the secure element.
     */
    fun generateClientKeyPair(): java.security.KeyPair {
        val builder = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_SIGN or KeyProperties.PURPOSE_VERIFY
        )
            .setKeySize(256)
            .setDigests(KeyProperties.DIGEST_SHA256, KeyProperties.DIGEST_SHA384)
            .setAlgorithmParameterSpec(java.security.spec.ECGenParameterSpec("secp256r1"))
            .setUserAuthenticationRequired(false)

        // Use StrongBox if available (hardware secure element)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            builder.setIsStrongBoxBacked(isStrongBoxAvailable())
        }

        val spec = builder.build()

        val keyPairGenerator = KeyPairGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_EC,
            "AndroidKeyStore"
        )
        keyPairGenerator.initialize(spec)
        return keyPairGenerator.generateKeyPair()
    }

    fun hasClientKey(): Boolean = keyStore.containsAlias(KEY_ALIAS)

    fun deleteClientKey() {
        listOf(KEY_ALIAS, CA_ALIAS, CLIENT_CERT_ALIAS).forEach { alias ->
            if (keyStore.containsAlias(alias)) {
                keyStore.deleteEntry(alias)
            }
        }
    }

    /**
     * Store the server CA certificate for pinning and TLS verification.
     */
    fun storeCACert(pemCert: String) {
        val cert = parsePemCertificate(pemCert)
        keyStore.setCertificateEntry(CA_ALIAS, cert)
    }

    /**
     * Store the client certificate issued by the server CA during pairing.
     */
    fun storeClientCert(pemCert: String) {
        val cert = parsePemCertificate(pemCert)
        keyStore.setCertificateEntry(CLIENT_CERT_ALIAS, cert)
    }

    /**
     * Get the SHA-256 fingerprint of the stored CA certificate for pinning verification.
     */
    fun getCACertFingerprint(): String? {
        val cert = keyStore.getCertificate(CA_ALIAS) as? X509Certificate ?: return null
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(cert.encoded)
        return hash.joinToString(":") { "%02X".format(it) }
    }

    /**
     * Verify that a given fingerprint matches our stored CA cert — prevents MITM.
     */
    fun verifyCACertFingerprint(expectedFingerprint: String): Boolean {
        val actual = getCACertFingerprint() ?: return false
        return actual.equals(expectedFingerprint, ignoreCase = true)
    }

    /**
     * Check if the stored CA certificate is still valid (not expired).
     */
    fun isCACertValid(): Boolean {
        val cert = keyStore.getCertificate(CA_ALIAS) as? X509Certificate ?: return false
        return try {
            cert.checkValidity()
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Create an SSLContext configured for mutual TLS:
     * - TrustManager trusts only our pinned CA cert
     * - KeyManager presents our client cert + private key
     */
    fun getSSLContext(clientCertPem: String, clientKeyPem: String): SSLContext {
        // Trust manager: only trust our CA
        val caCert = keyStore.getCertificate(CA_ALIAS)
        val trustStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null)
            setCertificateEntry("ca", caCert)
        }
        val tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
        tmf.init(trustStore)

        // Key manager: present our client cert + key
        val clientCert = parsePemCertificate(clientCertPem)
        val clientKey = parsePemPrivateKey(clientKeyPem)
        val clientKeyStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null)
            setKeyEntry("client", clientKey, charArrayOf(), arrayOf(clientCert))
        }
        val kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm())
        kmf.init(clientKeyStore, charArrayOf())

        // Build SSLContext with TLS 1.3
        val sslContext = SSLContext.getInstance("TLSv1.3")
        sslContext.init(kmf.keyManagers, tmf.trustManagers, java.security.SecureRandom())
        return sslContext
    }

    /**
     * Get a TrustManager that only trusts our pinned CA — for OkHttpClient cert pinning.
     */
    fun getPinnedTrustManager(): X509TrustManager? {
        val caCert = keyStore.getCertificate(CA_ALIAS) ?: return null
        val trustStore = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null)
            setCertificateEntry("ca", caCert)
        }
        val tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
        tmf.init(trustStore)
        return tmf.trustManagers.firstOrNull() as? X509TrustManager
    }

    private fun parsePemCertificate(pem: String): X509Certificate {
        val cleaned = pem
            .replace("-----BEGIN CERTIFICATE-----", "")
            .replace("-----END CERTIFICATE-----", "")
            .replace("\\s".toRegex(), "")
        val decoded = Base64.decode(cleaned, Base64.DEFAULT)
        val cf = CertificateFactory.getInstance("X.509")
        return cf.generateCertificate(ByteArrayInputStream(decoded)) as X509Certificate
    }

    private fun parsePemPrivateKey(pem: String): java.security.PrivateKey {
        val cleaned = pem
            .replace("-----BEGIN PRIVATE KEY-----", "")
            .replace("-----END PRIVATE KEY-----", "")
            .replace("-----BEGIN EC PRIVATE KEY-----", "")
            .replace("-----END EC PRIVATE KEY-----", "")
            .replace("\\s".toRegex(), "")
        val decoded = Base64.decode(cleaned, Base64.DEFAULT)
        val keySpec = PKCS8EncodedKeySpec(decoded)
        return try {
            KeyFactory.getInstance("EC").generatePrivate(keySpec)
        } catch (e: Exception) {
            KeyFactory.getInstance("RSA").generatePrivate(keySpec)
        }
    }

    private fun isStrongBoxAvailable(): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val testAlias = "pearlink_strongbox_test"
                val spec = KeyGenParameterSpec.Builder(testAlias, KeyProperties.PURPOSE_SIGN)
                    .setIsStrongBoxBacked(true)
                    .setDigests(KeyProperties.DIGEST_SHA256)
                    .build()
                val kpg = KeyPairGenerator.getInstance(KeyProperties.KEY_ALGORITHM_EC, "AndroidKeyStore")
                kpg.initialize(spec)
                kpg.generateKeyPair()
                keyStore.deleteEntry(testAlias)
                true
            } else false
        } catch (e: Exception) {
            false
        }
    }
}
