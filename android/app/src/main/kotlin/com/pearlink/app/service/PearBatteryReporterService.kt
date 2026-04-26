package com.pearlink.app.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.BatteryManager
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.pearlink.app.MainActivity
import com.pearlink.app.R
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.GrpcClient
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 * Monitors the phone's battery state and sends updates to the Linux daemon
 * via the gRPC Heartbeat RPC. Battery data is included in each heartbeat
 * so it's always up to date on the Linux side.
 */
@AndroidEntryPoint
class PearBatteryReporterService : Service() {

    companion object {
        private const val CHANNEL_ID = "pearlink_battery"
        private const val NOTIFICATION_ID = 1002
    }

    @Inject lateinit var dataStore: PearLinkDataStore
    @Inject lateinit var grpcClient: GrpcClient

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    private var lastLevel = -1
    private var lastIsCharging = false

    private val batteryReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            val percentage = if (scale > 0) (level * 100) / scale else -1
            val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL
            val temp = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f

            // Only send if changed
            if (percentage != lastLevel || isCharging != lastIsCharging) {
                lastLevel = percentage
                lastIsCharging = isCharging
                sendBatteryUpdate(percentage, isCharging, temp)
            }
        }
    }

    private fun sendBatteryUpdate(level: Int, isCharging: Boolean, temperature: Float) {
        scope.launch {
            try {
                val deviceId = dataStore.deviceId.first()
                if (deviceId.isBlank()) return@launch

                val channel = grpcClient.getChannel()
                val stub = com.pearlink.app.proto.PairingServiceGrpc.newBlockingStub(channel)

                val batteryInfo = com.pearlink.app.proto.BatteryInfo.newBuilder()
                    .setLevel(level)
                    .setIsCharging(isCharging)
                    .setChargeType(if (isCharging) "ac" else "none")
                    .setTemperature(temperature)
                    .build()

                val request = com.pearlink.app.proto.HeartbeatRequest.newBuilder()
                    .setDeviceId(deviceId)
                    .setTimestamp(System.currentTimeMillis())
                    .setBattery(batteryInfo)
                    .setConnectionType("wifi")
                    .setUptimeMs(android.os.SystemClock.elapsedRealtime())
                    .build()

                stub.heartbeat(request)
            } catch (e: Exception) {
                // Silently ignore — heartbeat will retry
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()

        // Start as foreground service to prevent being killed
        val notification = buildNotification()
        startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE)

        // ACTION_BATTERY_CHANGED is a sticky intent - we need to register it differently
        // We'll manually query the battery state and then monitor for changes
        scope.launch {
            while (isActive) {
                queryAndSendBatteryInfo()
                delay(30_000) // Check every 30 seconds
            }
        }

        // Also monitor for charging state changes
        val chargingFilter = IntentFilter().apply {
            addAction(Intent.ACTION_POWER_CONNECTED)
            addAction(Intent.ACTION_POWER_DISCONNECTED)
        }
        registerReceiver(batteryReceiver, chargingFilter)
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "PearLink Battery Monitor",
            NotificationManager.IMPORTANCE_MIN
        ).apply {
            description = "Monitors battery status for PearLink"
            setShowBadge(false)
        }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    private fun buildNotification(): Notification {
        val openIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("PearLink Active")
            .setContentText("Battery monitoring enabled")
            .setSmallIcon(android.R.drawable.ic_menu_info_details)
            .setContentIntent(openIntent)
            .setOngoing(true)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .build()
    }

    private fun queryAndSendBatteryInfo() {
        val batteryStatus: Intent? = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        batteryStatus?.let {
            val level = it.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = it.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            val percentage = if (scale > 0) (level * 100) / scale else -1
            val status = it.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL
            val temp = it.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f

            sendBatteryUpdate(percentage, isCharging, temp)
        }
    }

    override fun onDestroy() {
        try {
            unregisterReceiver(batteryReceiver)
        } catch (e: Exception) {
            // Receiver might not be registered
        }
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
