package com.pearlink.app.domain.usecase

import com.pearlink.app.data.model.PearNotification
import com.pearlink.app.data.repository.NotificationRepository
import javax.inject.Inject

class SendNotificationUseCase @Inject constructor(
    private val notificationRepository: NotificationRepository
) {
    fun send(notification: PearNotification) {
        notificationRepository.addNotification(notification)
    }

    fun dismiss(id: String) {
        notificationRepository.removeNotification(id)
    }
}
