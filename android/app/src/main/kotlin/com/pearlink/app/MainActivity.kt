package com.pearlink.app

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.pearlink.app.service.PearLinkForegroundService
import com.pearlink.app.service.PearBatteryReporterService
import com.pearlink.app.ui.navigation.PearNavGraph
import com.pearlink.app.ui.theme.PearLinkTheme
import com.pearlink.app.ui.screens.connection.ConnectionViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val connectionViewModel: ConnectionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Start all critical services
        startPearLinkServices()

        setContent {
            PearLinkTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PearNavGraph()
                }
            }
        }
    }

    private fun startPearLinkServices() {
        // Start the main foreground service
        val serviceIntent = Intent(this, PearLinkForegroundService::class.java).apply {
            action = PearLinkForegroundService.ACTION_START
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }

        // Start battery reporter service
        val batteryIntent = Intent(this, PearBatteryReporterService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(batteryIntent)
        } else {
            startService(batteryIntent)
        }

        // Initialize connection if paired
        connectionViewModel.initializeConnection()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Don't stop services - they need to keep running in background
    }
}
