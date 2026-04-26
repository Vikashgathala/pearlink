package com.pearlink.app.ui.screens.settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.components.GlassCard
import com.pearlink.app.ui.components.MeshGradientBackground
import com.pearlink.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onUnlink: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    var showUnlinkDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        MeshGradientBackground()

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Settings", color = TextPrimary, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = TextPrimary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
                // Connected Device
                SectionHeader("Connected Device")
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    SettingRow("Device", "Linux PC")
                    SettingRow("Connection", "WiFi (LAN)")
                    SettingRow("Paired", "April 23, 2026")
                }

                Spacer(Modifier.height(20.dp))

                // Security
                SectionHeader("🔒 Security")
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    SettingRow("Encryption", "TLS 1.3 (mTLS)")
                    SettingRow("Key Storage", "Hardware Keystore")
                    SettingRow("Cert Pinning", "Active")
                    SettingRow("Auth Token", "Valid")
                }

                Spacer(Modifier.height(20.dp))

                // Features
                SectionHeader("Features")
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    ToggleRow("Notifications")
                    ToggleRow("Calls")
                    ToggleRow("Clipboard Sync")
                    ToggleRow("Screen Mirroring")
                    ToggleRow("File Sharing")
                }

                Spacer(Modifier.height(20.dp))

                // About
                SectionHeader("About")
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    SettingRow("Version", "1.0.0")
                    SettingRow("Protocol", "gRPC + WireGuard")
                    SettingRow("License", "GPL-3.0")
                }

                Spacer(Modifier.height(20.dp))

                // Danger
                SectionHeader("Danger Zone")
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = { showUnlinkDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = StatusDisconnected.copy(alpha = 0.15f),
                            contentColor = StatusDisconnected
                        ),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("Unlink Device", fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(Modifier.height(32.dp))
            }
        }
    }

    if (showUnlinkDialog) {
        AlertDialog(
            onDismissRequest = { showUnlinkDialog = false },
            icon = { Icon(Icons.Default.Warning, null, tint = StatusDisconnected) },
            title = { Text("Unlink Device?", color = TextPrimary) },
            text = {
                Text(
                    "This will delete all certificates, keys, and connection data. You'll need to re-pair.",
                    color = TextSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.unlinkDevice()
                    showUnlinkDialog = false
                    onUnlink()
                }) { Text("Unlink", color = StatusDisconnected) }
            },
            dismissButton = {
                TextButton(onClick = { showUnlinkDialog = false }) { Text("Cancel", color = TextSecondary) }
            },
            containerColor = DarkSurface
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall.copy(
            color = PearLime,
            fontWeight = FontWeight.SemiBold
        ),
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun SettingRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
        Text(value, color = TextPrimary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ToggleRow(label: String) {
    var enabled by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
        Switch(
            checked = enabled,
            onCheckedChange = { enabled = it },
            colors = SwitchDefaults.colors(
                checkedTrackColor = PearEmerald.copy(alpha = 0.5f),
                checkedThumbColor = PearLime,
                uncheckedThumbColor = TextMuted,
                uncheckedTrackColor = DarkSurfaceVariant
            )
        )
    }
}
