package com.pearlink.app.data.repository

import android.content.ClipboardManager
import android.content.Context
import com.pearlink.app.data.remote.GrpcClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClipboardRepository @Inject constructor(
    private val grpcClient: GrpcClient,
    private val context: Context
) {
    private val _lastClipboard = MutableStateFlow("")
    val lastClipboard: StateFlow<String> = _lastClipboard

    private val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    fun getCurrentClipboard(): String {
        return clipboardManager.primaryClip?.getItemAt(0)?.text?.toString() ?: ""
    }

    fun setClipboard(text: String) {
        val clip = android.content.ClipData.newPlainText("PearLink", text)
        clipboardManager.setPrimaryClip(clip)
        _lastClipboard.value = text
    }
}
