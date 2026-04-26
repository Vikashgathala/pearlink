package com.pearlink.app.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PearLinkDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        val IS_PAIRED = booleanPreferencesKey("is_paired")
        val DEVICE_ID = stringPreferencesKey("device_id")
        val DEVICE_NAME = stringPreferencesKey("device_name")
        val GRPC_HOST = stringPreferencesKey("grpc_host")
        val GRPC_PORT = intPreferencesKey("grpc_port")
        val WS_HOST = stringPreferencesKey("ws_host")
        val WS_PORT = intPreferencesKey("ws_port")
        val LAN_IPS = stringPreferencesKey("lan_ips")
        val CA_CERT = stringPreferencesKey("ca_cert")
        val CLIENT_CERT = stringPreferencesKey("client_cert")
        val CLIENT_KEY = stringPreferencesKey("client_key")
        val WG_CONFIG = stringPreferencesKey("wg_config")
        val SSH_PRIVATE_KEY = stringPreferencesKey("ssh_private_key")
        val SSH_HOST = stringPreferencesKey("ssh_host")
        val SSH_PORT = intPreferencesKey("ssh_port")
        val SSH_USER = stringPreferencesKey("ssh_user")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val CALLS_ENABLED = booleanPreferencesKey("calls_enabled")
        val CLIPBOARD_ENABLED = booleanPreferencesKey("clipboard_enabled")
        val MIRRORING_ENABLED = booleanPreferencesKey("mirroring_enabled")
        val FILES_ENABLED = booleanPreferencesKey("files_enabled")
        val BATTERY_ENABLED = booleanPreferencesKey("battery_enabled")
        val CONNECTED_SINCE = longPreferencesKey("connected_since")
        val CA_FINGERPRINT = stringPreferencesKey("ca_fingerprint")
    }

    val isPaired: Flow<Boolean> = dataStore.data.map { it[IS_PAIRED] ?: false }
    val deviceId: Flow<String> = dataStore.data.map { it[DEVICE_ID] ?: "" }
    val deviceName: Flow<String> = dataStore.data.map { it[DEVICE_NAME] ?: "" }
    val grpcHost: Flow<String> = dataStore.data.map { it[GRPC_HOST] ?: "" }
    val grpcPort: Flow<Int> = dataStore.data.map { it[GRPC_PORT] ?: 9740 }
    val onboardingCompleted: Flow<Boolean> = dataStore.data.map { it[ONBOARDING_COMPLETED] ?: false }
    val lanIps: Flow<String> = dataStore.data.map { it[LAN_IPS] ?: "" }
    val caCert: Flow<String> = dataStore.data.map { it[CA_CERT] ?: "" }
    val clientCert: Flow<String> = dataStore.data.map { it[CLIENT_CERT] ?: "" }
    val clientKey: Flow<String> = dataStore.data.map { it[CLIENT_KEY] ?: "" }
    val caFingerprint: Flow<String> = dataStore.data.map { it[CA_FINGERPRINT] ?: "" }
    val sshHost: Flow<String> = dataStore.data.map { it[SSH_HOST] ?: "" }
    val sshPort: Flow<Int> = dataStore.data.map { it[SSH_PORT] ?: 22 }
    val sshUser: Flow<String> = dataStore.data.map { it[SSH_USER] ?: "" }
    val sshPrivateKey: Flow<String> = dataStore.data.map { it[SSH_PRIVATE_KEY] ?: "" }
    val connectedSince: Flow<Long> = dataStore.data.map { it[CONNECTED_SINCE] ?: 0L }

    val notificationsEnabled: Flow<Boolean> = dataStore.data.map { it[NOTIFICATIONS_ENABLED] ?: true }
    val callsEnabled: Flow<Boolean> = dataStore.data.map { it[CALLS_ENABLED] ?: true }
    val clipboardEnabled: Flow<Boolean> = dataStore.data.map { it[CLIPBOARD_ENABLED] ?: true }
    val mirroringEnabled: Flow<Boolean> = dataStore.data.map { it[MIRRORING_ENABLED] ?: true }
    val filesEnabled: Flow<Boolean> = dataStore.data.map { it[FILES_ENABLED] ?: true }
    val batteryEnabled: Flow<Boolean> = dataStore.data.map { it[BATTERY_ENABLED] ?: true }

    suspend fun savePairingResult(
        deviceId: String,
        deviceName: String,
        grpcHost: String,
        grpcPort: Int,
        wsHost: String,
        wsPort: Int,
        lanIps: List<String>,
        caCert: String,
        clientCert: String,
        clientKey: String,
        caFingerprint: String,
        sshHost: String,
        sshPort: Int,
        sshUser: String,
        sshPrivateKey: String
    ) {
        dataStore.edit { prefs ->
            prefs[IS_PAIRED] = true
            prefs[DEVICE_ID] = deviceId
            prefs[DEVICE_NAME] = deviceName
            prefs[GRPC_HOST] = grpcHost
            prefs[GRPC_PORT] = grpcPort
            prefs[WS_HOST] = wsHost
            prefs[WS_PORT] = wsPort
            prefs[LAN_IPS] = lanIps.joinToString(",")
            prefs[CA_CERT] = caCert
            prefs[CLIENT_CERT] = clientCert
            prefs[CLIENT_KEY] = clientKey
            prefs[CA_FINGERPRINT] = caFingerprint
            prefs[SSH_HOST] = sshHost
            prefs[SSH_PORT] = sshPort
            prefs[SSH_USER] = sshUser
            prefs[SSH_PRIVATE_KEY] = sshPrivateKey
            prefs[CONNECTED_SINCE] = System.currentTimeMillis()
        }
    }

    suspend fun setOnboardingCompleted() {
        dataStore.edit { it[ONBOARDING_COMPLETED] = true }
    }

    suspend fun setFeatureEnabled(key: Preferences.Key<Boolean>, enabled: Boolean) {
        dataStore.edit { it[key] = enabled }
    }

    suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }

    suspend fun isPairedSync(): Boolean = dataStore.data.first()[IS_PAIRED] ?: false
}
