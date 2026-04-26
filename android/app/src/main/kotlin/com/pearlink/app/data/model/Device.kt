package com.pearlink.app.data.model

data class Device(
    val deviceId: String = "",
    val name: String = "",
    val androidId: String = "",
    val connectionType: ConnectionType = ConnectionType.DISCONNECTED,
    val batteryLevel: Int = -1,
    val isCharging: Boolean = false,
    val connectedSince: Long = 0L,
    val lastHeartbeat: Long = 0L,
    val certFingerprint: String = "",
    val wgPublicKey: String = "",
    val grpcHost: String = "",
    val grpcPort: Int = 9740,
    val wsHost: String = "",
    val wsPort: Int = 9741,
    val lanIps: List<String> = emptyList(),
    val wireguardIp: String = ""
)

enum class ConnectionType(val displayName: String) {
    WIFI("WiFi"),
    HOTSPOT("Hotspot"),
    INTERNET("Internet"),
    WIREGUARD("WireGuard"),
    DISCONNECTED("Disconnected")
}
