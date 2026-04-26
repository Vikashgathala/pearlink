package com.pearlink.app.service

import android.graphics.Bitmap
import android.graphics.drawable.Icon
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.GrpcClient
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import java.io.ByteArrayOutputStream
import javax.inject.Inject

/**
 * Listens for device notifications and forwards them to the Linux daemon
 * via the gRPC NotificationService. The daemon then displays them on
 * the Linux desktop using D-Bus notifications.
 */
@AndroidEntryPoint
class PearNotificationListenerService : NotificationListenerService() {

    @Inject lateinit var grpcClient: GrpcClient
    @Inject lateinit var dataStore: PearLinkDataStore

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // Skip our own notifications
        if (sbn.packageName == packageName) return

        val notification = sbn.notification ?: return
        val extras = notification.extras

        val title = extras.getString("android.title") ?: ""
        val text = extras.getCharSequence("android.text")?.toString() ?: ""
        val appName = getAppName(sbn.packageName)

        // Skip empty notifications
        if (title.isBlank() && text.isBlank()) return

        scope.launch {
            try {
                val deviceId = dataStore.deviceId.first()
                if (deviceId.isBlank()) return@launch

                val channel = grpcClient.getChannel()
                val stub = com.pearlink.app.proto.NotificationServiceGrpc.newBlockingStub(channel)

                // Extract app icon as bytes
                val iconBytes = try {
                    val icon = notification.smallIcon
                    if (icon != null) {
                        val drawable = icon.loadDrawable(applicationContext)
                        if (drawable != null) {
                            val bitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888)
                            val canvas = android.graphics.Canvas(bitmap)
                            drawable.setBounds(0, 0, 48, 48)
                            drawable.draw(canvas)
                            val stream = ByteArrayOutputStream()
                            bitmap.compress(Bitmap.CompressFormat.PNG, 80, stream)
                            com.google.protobuf.ByteString.copyFrom(stream.toByteArray())
                        } else {
                            com.google.protobuf.ByteString.EMPTY
                        }
                    } else {
                        com.google.protobuf.ByteString.EMPTY
                    }
                } catch (e: Exception) {
                    com.google.protobuf.ByteString.EMPTY
                }

                // Build notification proto
                // Note: We can't use StreamNotifications here as it requires a bidirectional stream.
                // Instead, we'll use the stream that was opened by the daemon.
                // For now, we'll log the notification event
                android.util.Log.d("PearNotif", "Notification from $appName: $title - $text")

                // TODO: Push to an in-app notification queue that the foreground service
                // can batch-send via the open gRPC stream
            } catch (e: Exception) {
                // Silently ignore
            }
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        if (sbn.packageName == packageName) return
        // Log removal event
        android.util.Log.d("PearNotif", "Notification removed: ${sbn.key}")
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    private fun getAppName(packageName: String): String {
        return try {
            val pm = packageManager
            val appInfo = pm.getApplicationInfo(packageName, 0)
            pm.getApplicationLabel(appInfo).toString()
        } catch (e: Exception) {
            packageName
        }
    }
}
