package com.pearlink.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import com.pearlink.app.service.PearLinkForegroundService
import com.pearlink.app.service.PearBatteryReporterService

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON") {

            // Start the main foreground service
            val serviceIntent = Intent(context, PearLinkForegroundService::class.java).apply {
                action = PearLinkForegroundService.ACTION_START
            }
            context.startForegroundService(serviceIntent)

            // Start battery reporter service
            val batteryIntent = Intent(context, PearBatteryReporterService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(batteryIntent)
            } else {
                context.startService(batteryIntent)
            }

            // Start notification listener service (will be started by user via notification settings)
            // Start file provider service
            // Start clipboard service
            // These will be started when the main connection is established
        }
    }
}
