package com.pearlink.app.data.model

data class CallInfo(
    val callId: String,
    val phoneNumber: String,
    val contactName: String = "",
    val state: CallState = CallState.IDLE,
    val direction: CallDirection = CallDirection.UNKNOWN,
    val durationMs: Long = 0L,
    val timestamp: Long = System.currentTimeMillis()
)

enum class CallState {
    IDLE, RINGING, ACTIVE, HOLDING, ENDED, DIALING, DISCONNECTED
}

enum class CallDirection {
    UNKNOWN, INCOMING, OUTGOING
}
