package com.pearlink.app.ui.screens.scanner

import android.content.Context
import android.net.ConnectivityManager
import android.util.Base64
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pearlink.app.data.local.CertificateManager
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.GrpcClient
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.UUID
import javax.inject.Inject

data class QRPayload(
    val authToken: String,
    val serverHost: String,
    val serverPort: Int,
    val caFingerprint: String,
    val caCert: String,
    val deviceName: String,
    val timestamp: Long,
    val sshUser: String = "",
    val sshPort: Int = 22
)

sealed class ScanState {
    data object Scanning : ScanState()
    data object Connecting : ScanState()
    data class Success(val payload: QRPayload) : ScanState()
    data class Error(val message: String) : ScanState()
}

@HiltViewModel
class QRScannerViewModel @Inject constructor(
    private val certificateManager: CertificateManager,
    private val dataStore: PearLinkDataStore,
    private val grpcClient: GrpcClient,
    @ApplicationContext private val context: Context
) : ViewModel() {
    private val _scanState = MutableStateFlow<ScanState>(ScanState.Scanning)
    val scanState: StateFlow<ScanState> = _scanState

    companion object {
        private const val TAG = "QRScanner"
        private const val PAIRING_TOKEN_TTL_MS = 5 * 60 * 1000L // 5 minutes
        private const val SCHEME = "pearlink://"
    }

    /**
     * Process a detected QR code value with full security validation,
     * then call CompletePairing gRPC to exchange certificates and
     * save all connection details to DataStore.
     */
    fun onQRCodeDetected(rawValue: String) {
        if (_scanState.value !is ScanState.Scanning) return

        try {
            // 1. Scheme validation
            if (!rawValue.startsWith(SCHEME)) {
                return // Silently ignore non-PearLink QR codes
            }

            val jsonStr = rawValue.removePrefix(SCHEME)
            val decoded = try {
                String(Base64.decode(jsonStr, Base64.URL_SAFE or Base64.NO_WRAP))
            } catch (e: Exception) {
                jsonStr // Try as plain JSON
            }

            // 2. Parse JSON payload
            val json = JSONObject(decoded)
            val payload = QRPayload(
                authToken = json.getString("auth_token"),
                serverHost = json.getString("host"),
                serverPort = json.getInt("port"),
                caFingerprint = json.getString("ca_fingerprint"),
                caCert = json.getString("ca_cert"),
                deviceName = json.optString("device_name", "Linux PC"),
                timestamp = json.getLong("timestamp"),
                sshUser = json.optString("ssh_user", ""),
                sshPort = json.optInt("ssh_port", 22)
            )

            // 3. Token TTL check
            val age = System.currentTimeMillis() - payload.timestamp
            if (age > PAIRING_TOKEN_TTL_MS || age < -60_000) {
                _scanState.value = ScanState.Error("Pairing code expired. Please regenerate on your PC.")
                return
            }

            // 4. Validate host is not empty
            if (payload.serverHost.isBlank() || payload.serverPort <= 0) {
                _scanState.value = ScanState.Error("Invalid server address in QR code.")
                return
            }

            // 5. Validate auth token
            if (payload.authToken.isBlank()) {
                _scanState.value = ScanState.Error("Missing authentication token.")
                return
            }

            // 6. Store the CA certificate for TLS verification
            if (payload.caCert.isNotBlank()) {
                certificateManager.storeCACert(payload.caCert)
            }

            Log.i(TAG, "QR parsed: host=${payload.serverHost}:${payload.serverPort}, device=${payload.deviceName}")

            // 7. Call CompletePairing gRPC to exchange certs and finalize connection
            _scanState.value = ScanState.Connecting
            completePairing(payload)

        } catch (e: Exception) {
            Log.e(TAG, "QR parse error", e)
            _scanState.value = ScanState.Error("Invalid QR code: ${e.message}")
        }
    }

    /**
     * Call CompletePairing RPC on the daemon to:
     * - Exchange the auth token
     * - Receive client certificates
     * - Receive SSH keys
     * - Save everything to DataStore
     */
    private fun completePairing(payload: QRPayload) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                Log.i(TAG, "Starting pairing process...")
                Log.i(TAG, "Target: ${payload.serverHost}:${payload.serverPort}")
                Log.i(TAG, "Device: ${payload.deviceName}")
                Log.i(TAG, "CA Cert length: ${payload.caCert.length}")

                // Check network connectivity first
                if (!isNetworkAvailable()) {
                    Log.e(TAG, "No network connectivity available")
                    _scanState.value = ScanState.Error("No network connection. Please check your WiFi or mobile data.")
                    return@launch
                }

                // Check if we can reach the host
                Log.i(TAG, "Checking if host ${payload.serverHost} is reachable...")
                if (!isHostReachable(payload.serverHost, payload.serverPort)) {
                    Log.e(TAG, "Host ${payload.serverHost}:${payload.serverPort} is not reachable")
                    _scanState.value = ScanState.Error("Cannot reach ${payload.serverHost}:${payload.serverPort}\n\nPlease ensure:\n1. Linux machine is powered on\n2. Both devices are on the same network\n3. No firewall is blocking the connection")
                    return@launch
                }

                // Create a TLS channel for pairing using the CA cert from the QR code
                Log.i(TAG, "Creating TLS channel...")
                val channel = grpcClient.createPairingChannel(
                    payload.serverHost,
                    payload.serverPort,
                    payload.caCert
                )
                Log.i(TAG, "TLS channel created successfully")

                val stub = com.pearlink.app.proto.PairingServiceGrpc.newBlockingStub(channel)

                val deviceId = UUID.randomUUID().toString()

                // Build RegisterDeviceRequest (single-step pairing)
                val capabilities = com.pearlink.app.proto.DeviceCapabilities.newBuilder()
                    .setSupportsNotifications(true)
                    .setSupportsCalls(true)
                    .setSupportsClipboard(true)
                    .setSupportsMirroring(true)
                    .setSupportsFiles(true)
                    .setSupportsSsh(true)
                    .setSupportsBattery(true)
                    .build()

                val request = com.pearlink.app.proto.RegisterDeviceRequest.newBuilder()
                    .setAuthToken(payload.authToken)
                    .setDeviceName(android.os.Build.MODEL)
                    .setDeviceId(deviceId)
                    .setAndroidId(
                        try {
                            android.provider.Settings.Secure.ANDROID_ID
                        } catch (_: Exception) { "" }
                    )
                    .setPlatformVersion(android.os.Build.VERSION.RELEASE)
                    .setCapabilities(capabilities)
                    .build()

                Log.i(TAG, "Calling RegisterDevice on ${payload.serverHost}:${payload.serverPort}")
                Log.i(TAG, "Request: deviceId=$deviceId, deviceName=${android.os.Build.MODEL}, authToken=${payload.authToken.take(20)}...")

                val response = try {
                    stub.registerDevice(request)
                } catch (e: io.grpc.StatusRuntimeException) {
                    Log.e(TAG, "gRPC call failed with status: ${e.status}")
                    Log.e(TAG, "gRPC error description: ${e.status.description}")
                    Log.e(TAG, "gRPC error cause: ${e.cause}")

                    val errorMsg = when (e.status.code) {
                        io.grpc.Status.Code.UNAVAILABLE -> "Server unavailable. Please ensure:\n1. Linux machine is powered on\n2. PearLink daemon is running\n3. Both devices are on the same network\n4. Firewall allows connections"
                        io.grpc.Status.Code.DEADLINE_EXCEEDED -> "Connection timeout. Server took too long to respond."
                        io.grpc.Status.Code.PERMISSION_DENIED -> "Authentication failed. Invalid or expired QR code."
                        io.grpc.Status.Code.UNAUTHENTICATED -> "Authentication failed. Invalid credentials."
                        io.grpc.Status.Code.INVALID_ARGUMENT -> "Invalid request parameters."
                        else -> "Server error: ${e.status.code.name} - ${e.status.description}"
                    }
                    _scanState.value = ScanState.Error(errorMsg)
                    channel.shutdownNow()
                    return@launch
                } catch (e: Exception) {
                    Log.e(TAG, "Unexpected error during RegisterDevice", e)
                    _scanState.value = ScanState.Error("Connection error: ${e.message}")
                    channel.shutdownNow()
                    return@launch
                }

                if (!response.success) {
                    Log.e(TAG, "RegisterDevice failed: ${response.errorMessage}")
                    _scanState.value = ScanState.Error("Pairing rejected: ${response.errorMessage}")
                    channel.shutdownNow()
                    return@launch
                }

                Log.i(TAG, "RegisterDevice succeeded, saving credentials")

                // Extract certificates from response (correct proto field names)
                val clientCertPem = response.signedClientCert.toStringUtf8()
                val clientKeyPem = response.clientKey.toStringUtf8()

                // Extract SSH config
                val sshConfig = response.sshConfig
                val sshPrivateKey = if (sshConfig != null && sshConfig.privateKey.size() > 0) {
                    sshConfig.privateKey.toStringUtf8()
                } else ""
                val sshHost = sshConfig?.serverHost ?: payload.serverHost
                val sshPort = sshConfig?.serverPort ?: payload.sshPort
                val sshUser = sshConfig?.serverUser ?: payload.sshUser

                // Use device ID from response if available
                val finalDeviceId = if (response.deviceId.isNotBlank()) response.deviceId else deviceId

                // Save everything to DataStore
                dataStore.savePairingResult(
                    deviceId = finalDeviceId,
                    deviceName = payload.deviceName,
                    grpcHost = payload.serverHost,
                    grpcPort = payload.serverPort,
                    wsHost = payload.serverHost,
                    wsPort = payload.serverPort + 1,
                    lanIps = listOf(payload.serverHost),
                    caCert = payload.caCert,
                    clientCert = clientCertPem,
                    clientKey = clientKeyPem,
                    caFingerprint = payload.caFingerprint,
                    sshHost = sshHost,
                    sshPort = sshPort,
                    sshUser = sshUser,
                    sshPrivateKey = sshPrivateKey
                )

                // Store the client cert in CertificateManager for mTLS
                if (clientCertPem.isNotBlank()) {
                    certificateManager.storeClientCert(clientCertPem)
                }

                channel.shutdownNow()

                Log.i(TAG, "Pairing complete! Device=$finalDeviceId Host=${payload.serverHost}")
                _scanState.value = ScanState.Success(payload)

            } catch (e: Exception) {
                Log.e(TAG, "Pairing process failed", e)
                _scanState.value = ScanState.Error("Connection failed: ${e.message}")
            }
        }
    }

    private fun isNetworkAvailable(): Boolean {
        return try {
            val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            val network = connectivityManager?.activeNetworkInfo
            val isConnected = network?.isConnected == true
            Log.i(TAG, "Network connectivity check: $isConnected")
            if (!isConnected) {
                Log.w(TAG, "No network connection available")
            }
            isConnected
        } catch (e: Exception) {
            Log.w(TAG, "Could not check network connectivity", e)
            true // Assume network is available if we can't check
        }
    }

    private fun isHostReachable(host: String, port: Int, timeoutMs: Int = 5000): Boolean {
        return try {
            Log.i(TAG, "Attempting to connect to $host:$port...")

            // First try ICMP ping (may not work on all Android versions)
            try {
                val process = Runtime.getRuntime().exec("ping -c 1 -W 2 $host")
                val exitCode = process.waitFor()
                Log.i(TAG, "Ping exit code: $exitCode")
                if (exitCode == 0) {
                    Log.i(TAG, "✓ Host $host is reachable via ping")
                } else {
                    Log.w(TAG, "✗ Host $host is NOT reachable via ping")
                }
            } catch (e: Exception) {
                Log.w(TAG, "Ping not supported, trying socket connection...")
            }

            // Then try TCP connection to the specific port
            val socket = java.net.Socket()
            socket.connect(java.net.InetSocketAddress(host, port), timeoutMs)
            socket.close()
            Log.i(TAG, "✓ Successfully connected to $host:$port")
            true
        } catch (e: Exception) {
            Log.e(TAG, "✗ Failed to reach $host:$port")
            Log.e(TAG, "  Error type: ${e.javaClass.simpleName}")
            Log.e(TAG, "  Error message: ${e.message}")
            false
        }
    }

    fun resetScanner() {
        _scanState.value = ScanState.Scanning
    }
}
