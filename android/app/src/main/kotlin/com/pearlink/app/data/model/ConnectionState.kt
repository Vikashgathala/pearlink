package com.pearlink.app.data.model

sealed class ConnectionState {
    data object Disconnected : ConnectionState()
    data object Connecting : ConnectionState()
    data class Connected(val device: Device) : ConnectionState()
    data object Pairing : ConnectionState()
    data class Error(val message: String) : ConnectionState()
}
