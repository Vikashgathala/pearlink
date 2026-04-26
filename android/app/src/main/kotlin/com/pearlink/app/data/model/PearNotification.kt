package com.pearlink.app.data.model

data class PearNotification(
    val id: String,
    val packageName: String,
    val appName: String,
    val title: String,
    val text: String,
    val timestamp: Long,
    val iconBytes: ByteArray? = null,
    val category: String = "",
    val hasReply: Boolean = false,
    val isOngoing: Boolean = false
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PearNotification) return false
        return id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}
