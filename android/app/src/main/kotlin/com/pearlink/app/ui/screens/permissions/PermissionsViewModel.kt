package com.pearlink.app.ui.screens.permissions

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

data class PermissionItem(
    val name: String,
    val description: String,
    val icon: String,
    val permissions: List<String>,          // Actual Android permission strings
    val isGranted: Boolean = false,
    val isCritical: Boolean = true,
    val isSystemSetting: Boolean = false,   // Requires opening system settings
    val settingsAction: String? = null       // Intent action for system settings
)

@HiltViewModel
class PermissionsViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _permissions = MutableStateFlow(buildPermissionList())
    val permissions: StateFlow<List<PermissionItem>> = _permissions

    private fun buildPermissionList(): List<PermissionItem> {
        val items = mutableListOf<PermissionItem>()

        // Camera — needed for QR scanning
        items.add(
            PermissionItem(
                name = "Camera",
                description = "Scan QR code to pair with your PC",
                icon = "📷",
                permissions = listOf(Manifest.permission.CAMERA),
                isGranted = hasPermission(Manifest.permission.CAMERA)
            )
        )

        // Notifications — POST_NOTIFICATIONS (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            items.add(
                PermissionItem(
                    name = "Notifications",
                    description = "Mirror phone notifications to your PC",
                    icon = "🔔",
                    permissions = listOf(Manifest.permission.POST_NOTIFICATIONS),
                    isGranted = hasPermission(Manifest.permission.POST_NOTIFICATIONS)
                )
            )
        }

        // Notification Listener — requires system settings
        items.add(
            PermissionItem(
                name = "Notification Access",
                description = "Read notifications to forward to PC",
                icon = "📡",
                permissions = emptyList(),
                isGranted = isNotificationListenerEnabled(),
                isSystemSetting = true,
                settingsAction = "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"
            )
        )

        // Phone permissions
        items.add(
            PermissionItem(
                name = "Phone",
                description = "Handle calls from your Linux PC",
                icon = "📞",
                permissions = buildList {
                    add(Manifest.permission.READ_PHONE_STATE)
                    add(Manifest.permission.CALL_PHONE)
                    add(Manifest.permission.ANSWER_PHONE_CALLS)
                    add(Manifest.permission.READ_CALL_LOG)
                }
            )
        )

        // Storage — varies by API level
        items.add(
            PermissionItem(
                name = "Files",
                description = "Share files between phone and PC",
                icon = "📁",
                permissions = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    listOf(
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.READ_MEDIA_VIDEO,
                        Manifest.permission.READ_MEDIA_AUDIO
                    )
                } else {
                    listOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                }
            )
        )

        // Battery optimization
        items.add(
            PermissionItem(
                name = "Battery",
                description = "Keep connection alive in background",
                icon = "🔋",
                permissions = emptyList(),
                isCritical = false,
                isSystemSetting = true,
                settingsAction = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"
            )
        )

        // Microphone for calls
        items.add(
            PermissionItem(
                name = "Microphone",
                description = "Audio for calls routed to PC",
                icon = "🎙️",
                permissions = listOf(Manifest.permission.RECORD_AUDIO),
                isCritical = false
            )
        )

        // Re-check grant status for all
        return items.map { item ->
            if (item.permissions.isNotEmpty()) {
                item.copy(isGranted = item.permissions.all { hasPermission(it) })
            } else item
        }
    }

    /**
     * Refresh grant status from the actual Android permission system.
     */
    fun refreshPermissions() {
        _permissions.value = buildPermissionList()
    }

    /**
     * Called after a permission request result — refresh the specific permission.
     */
    fun onPermissionResult(permissions: Map<String, Boolean>) {
        _permissions.value = buildPermissionList()
    }

    fun allCriticalGranted(): Boolean {
        return _permissions.value.filter { it.isCritical }.all { it.isGranted }
    }

    /**
     * Get the actual Android permission strings needed for a request.
     */
    fun getPermissionsToRequest(index: Int): Array<String> {
        val item = _permissions.value.getOrNull(index) ?: return emptyArray()
        return item.permissions
            .filter { !hasPermission(it) }
            .toTypedArray()
    }

    private fun hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    }

    private fun isNotificationListenerEnabled(): Boolean {
        val flat = android.provider.Settings.Secure.getString(
            context.contentResolver,
            "enabled_notification_listeners"
        ) ?: return false
        return flat.contains(context.packageName)
    }
}
