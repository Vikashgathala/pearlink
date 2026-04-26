package com.pearlink.app.data.repository

import com.pearlink.app.data.remote.GrpcClient
import com.pearlink.app.data.model.PearNotification
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationRepository @Inject constructor(private val grpcClient: GrpcClient) {
    private val _notifications = MutableStateFlow<List<PearNotification>>(emptyList())
    val notifications: StateFlow<List<PearNotification>> = _notifications.asStateFlow()

    fun addNotification(notification: PearNotification) {
        _notifications.value = _notifications.value + notification
    }

    fun removeNotification(id: String) {
        _notifications.value = _notifications.value.filter { it.id != id }
    }

    fun clearAll() {
        _notifications.value = emptyList()
    }
}
