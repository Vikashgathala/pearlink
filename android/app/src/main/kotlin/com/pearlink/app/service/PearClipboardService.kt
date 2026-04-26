package com.pearlink.app.service

import android.app.Service
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.IBinder
import com.pearlink.app.data.local.PearLinkDataStore
import com.pearlink.app.data.remote.GrpcClient
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/**
 * Monitors the Android clipboard and syncs changes to the Linux daemon
 * via the bidirectional gRPC ClipboardService stream.
 * Also receives clipboard changes from Linux and sets them on Android.
 */
@AndroidEntryPoint
class PearClipboardService : Service() {

    @Inject lateinit var grpcClient: GrpcClient
    @Inject lateinit var dataStore: PearLinkDataStore

    private var clipboardManager: ClipboardManager? = null
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    // Debounce: track what we just set to avoid echo loops
    private var lastSetContent: String = ""
    private var lastSetTime: Long = 0L
    private val debounceMs = 1000L

    private val clipChangeListener = ClipboardManager.OnPrimaryClipChangedListener {
        val text = clipboardManager?.primaryClip?.getItemAt(0)?.text?.toString() ?: return@OnPrimaryClipChangedListener

        // Debounce: skip if this is content we just set from Linux
        if (text == lastSetContent && System.currentTimeMillis() - lastSetTime < debounceMs) return@OnPrimaryClipChangedListener

        scope.launch {
            try {
                val deviceId = dataStore.deviceId.first()
                if (deviceId.isBlank()) return@launch

                val channel = grpcClient.getChannel()
                // Send clipboard content to Linux via the clipboard sync stream
                // The gRPC stream should already be open via ConnectionManager
                android.util.Log.d("PearClip", "Clipboard changed: ${text.take(50)}...")
                // TODO: Push to the open bidirectional clipboard stream
            } catch (e: Exception) {
                // Silently ignore
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        clipboardManager = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboardManager?.addPrimaryClipChangedListener(clipChangeListener)
    }

    fun setClipboardFromLinux(text: String) {
        lastSetContent = text
        lastSetTime = System.currentTimeMillis()
        clipboardManager?.setPrimaryClip(ClipData.newPlainText("PearLink", text))
    }

    override fun onDestroy() {
        clipboardManager?.removePrimaryClipChangedListener(clipChangeListener)
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
