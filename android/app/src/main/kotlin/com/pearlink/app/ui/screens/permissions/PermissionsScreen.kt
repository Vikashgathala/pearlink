package com.pearlink.app.ui.screens.permissions

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.components.GlassCard
import com.pearlink.app.ui.components.LiquidButton
import com.pearlink.app.ui.components.MeshGradientBackground
import com.pearlink.app.ui.theme.*

@Composable
fun PermissionsScreen(
    onComplete: () -> Unit,
    viewModel: PermissionsViewModel = hiltViewModel()
) {
    val permissions by viewModel.permissions.collectAsState()
    val context = LocalContext.current

    // Real permission request launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        viewModel.onPermissionResult(results)
    }

    // Refresh on resume (for system settings)
    LaunchedEffect(Unit) {
        viewModel.refreshPermissions()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        MeshGradientBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                "Permissions",
                style = MaterialTheme.typography.headlineLarge.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "PearLink needs these to work its magic",
                style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(permissions) { index, permission ->
                    PermissionCard(
                        permission = permission,
                        delay = index * 80L,
                        onClick = {
                            if (permission.isGranted) return@PermissionCard

                            if (permission.isSystemSetting && permission.settingsAction != null) {
                                // Open system settings
                                val intent = if (permission.settingsAction == "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") {
                                    Intent(
                                        Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                                        Uri.parse("package:${context.packageName}")
                                    )
                                } else {
                                    Intent(permission.settingsAction)
                                }
                                context.startActivity(intent)
                            } else {
                                // Request real Android permissions
                                val toRequest = viewModel.getPermissionsToRequest(index)
                                if (toRequest.isNotEmpty()) {
                                    permissionLauncher.launch(toRequest)
                                }
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val allGranted = viewModel.allCriticalGranted()

            LiquidButton(
                text = if (allGranted) "Continue" else "Grant required permissions",
                onClick = {
                    if (allGranted) onComplete()
                },
                enabled = allGranted,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun PermissionCard(permission: PermissionItem, delay: Long, onClick: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(delay)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInVertically(tween(300)) { 20 }
    ) {
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() },
            cornerRadius = 20.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon with glow
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            if (permission.isGranted) StatusConnected.copy(alpha = 0.1f)
                            else GlassPrimary
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(permission.icon, fontSize = 22.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = permission.name,
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        if (!permission.isCritical) {
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "Optional",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = TextMuted
                                )
                            )
                        }
                    }
                    Text(
                        text = permission.description,
                        style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Status indicator
                AnimatedContent(
                    targetState = permission.isGranted,
                    transitionSpec = { scaleIn() + fadeIn() togetherWith scaleOut() + fadeOut() },
                    label = "permStatus"
                ) { granted ->
                    if (granted) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(StatusConnected.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = "Granted",
                                tint = StatusConnected,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else {
                        Icon(
                            Icons.Default.ChevronRight,
                            contentDescription = "Grant",
                            tint = TextMuted,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}
