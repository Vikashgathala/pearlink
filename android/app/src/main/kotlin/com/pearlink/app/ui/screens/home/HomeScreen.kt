package com.pearlink.app.ui.screens.home

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.components.*
import com.pearlink.app.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToSettings: () -> Unit,
    onNavigateToTerminal: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val features by viewModel.features.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        MeshGradientBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Content area
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                // Header
                Text(
                    "PearLink",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = PearLime,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Connection Card
                ConnectionStatusCard(uiState = uiState)

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    "Features",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Feature Grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.heightIn(max = 500.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    userScrollEnabled = false
                ) {
                    itemsIndexed(features) { index, feature ->
                        FeatureCard(
                            feature = feature,
                            delay = index * 60L,
                            onToggle = { viewModel.toggleFeature(index) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(100.dp)) // Space for bottom bar
            }

            // Frosted glass bottom bar
            GlassBottomBar(
                selectedIndex = selectedTab,
                items = listOf(
                    GlassNavItem(
                        label = "Home",
                        icon = { Icon(Icons.Outlined.Home, "Home", modifier = Modifier.size(22.dp)) },
                        selectedIcon = { Icon(Icons.Filled.Home, "Home", modifier = Modifier.size(22.dp)) }
                    ),
                    GlassNavItem(
                        label = "Terminal",
                        icon = { Icon(Icons.Outlined.Terminal, "Terminal", modifier = Modifier.size(22.dp)) },
                        selectedIcon = { Icon(Icons.Filled.Terminal, "Terminal", modifier = Modifier.size(22.dp)) }
                    ),
                    GlassNavItem(
                        label = "Settings",
                        icon = { Icon(Icons.Outlined.Settings, "Settings", modifier = Modifier.size(22.dp)) },
                        selectedIcon = { Icon(Icons.Filled.Settings, "Settings", modifier = Modifier.size(22.dp)) }
                    )
                ),
                onItemSelected = { index ->
                    selectedTab = index
                    when (index) {
                        1 -> onNavigateToTerminal()
                        2 -> onNavigateToSettings()
                    }
                }
            )
        }
    }
}

@Composable
private fun ConnectionStatusCard(uiState: HomeUiState) {
    val infiniteTransition = rememberInfiniteTransition(label = "connGlow")

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (uiState.isConnected) 1.4f else 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "connPulse"
    )

    val statusColor = if (uiState.isConnected) StatusConnected else StatusDisconnected
    val statusText = if (uiState.isConnected) "${uiState.connectionType} • Connected" else uiState.connectionType
    val batteryFraction = if (uiState.batteryLevel > 0) uiState.batteryLevel / 100f else 0f
    val batteryColor = when {
        uiState.batteryLevel > 60 -> BatteryFull
        uiState.batteryLevel > 20 -> BatteryMid
        uiState.batteryLevel > 0 -> BatteryLow
        else -> TextMuted
    }
    val batteryIcon = if (uiState.isCharging) "⚡" else "🔋"
    val deviceName = uiState.deviceName.ifBlank { "No device" }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    deviceName,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size((8 * pulseScale).dp)
                            .clip(CircleShape)
                            .background(statusColor)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        statusText,
                        style = MaterialTheme.typography.bodySmall.copy(color = statusColor)
                    )
                }
            }

            if (uiState.batteryLevel > 0) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "$batteryIcon ${uiState.batteryLevel}%",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = batteryColor,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        if (uiState.isCharging) "Charging" else "On battery",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (uiState.isCharging) BatteryCharging else TextMuted
                        )
                    )
                }
            }
        }

        if (uiState.batteryLevel > 0) {
            Spacer(Modifier.height(14.dp))

            // Battery bar with gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(DarkSurfaceVariant)
            ) {
                val animatedWidth by animateFloatAsState(
                    targetValue = batteryFraction,
                    animationSpec = tween(1500, easing = FastOutSlowInEasing),
                    label = "batteryBar"
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedWidth)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(2.dp))
                        .background(
                            Brush.horizontalGradient(listOf(batteryColor, PearLime))
                        )
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        // Quick stats - real data
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            QuickStat("📁", "Files", if (uiState.isConnected) "Ready" else "—")
            QuickStat("🔔", "Notifs", if (uiState.isConnected) "Active" else "—")
            QuickStat("📋", "Clip", if (uiState.clipboardSynced) "Synced" else "—")
            QuickStat("🔒", "TLS", if (uiState.tlsActive) "Active" else "—")
        }
    }
}

@Composable
private fun QuickStat(icon: String, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 18.sp)
        Spacer(Modifier.height(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextMuted)
        Text(
            value,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
        )
    }
}

@Composable
private fun FeatureCard(feature: FeatureItem, delay: Long, onToggle: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.6f),
        label = "featureScale"
    )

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
                .scale(scale)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {
                        pressed = true
                        onToggle()
                    }
                ),
            cornerRadius = 20.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(feature.icon, fontSize = 26.sp)

                Switch(
                    checked = feature.isEnabled,
                    onCheckedChange = { onToggle() },
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = Color(feature.color).copy(alpha = 0.4f),
                        checkedThumbColor = Color(feature.color),
                        uncheckedTrackColor = DarkSurfaceVariant,
                        uncheckedThumbColor = TextMuted
                    ),
                    modifier = Modifier.scale(0.8f)
                )
            }

            Spacer(Modifier.height(6.dp))

            Text(
                feature.name,
                style = MaterialTheme.typography.titleSmall.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            )

            Text(
                if (feature.isEnabled) feature.status else "Disabled",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = if (feature.isEnabled) Color(feature.color) else TextMuted
                )
            )
        }
    }

    LaunchedEffect(pressed) {
        if (pressed) {
            kotlinx.coroutines.delay(200)
            pressed = false
        }
    }
}
