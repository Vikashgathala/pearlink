package com.pearlink.app.ui.screens.connection

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.components.GlassCard
import com.pearlink.app.ui.components.MeshGradientBackground
import com.pearlink.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun ConnectionScreen(
    onConnected: () -> Unit,
    viewModel: ConnectionViewModel = hiltViewModel()
) {
    val steps by viewModel.steps.collectAsState()
    val isComplete by viewModel.isComplete.collectAsState()

    LaunchedEffect(isComplete) {
        if (isComplete) {
            delay(2000)
            onConnected()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        MeshGradientBackground()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(32.dp)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            if (isComplete) {
                val scale by animateFloatAsState(
                    targetValue = 1f,
                    animationSpec = spring(dampingRatio = 0.4f),
                    label = "celebrateScale"
                )
                Text("🎉", fontSize = 80.sp, modifier = Modifier.scale(scale))
                Spacer(Modifier.height(16.dp))
                Text(
                    "Connected!",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        color = StatusConnected,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "Secure mTLS channel established",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                )
            } else {
                CircularProgressIndicator(
                    color = PearLime,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(Modifier.height(20.dp))
                Text(
                    "Establishing Connection",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Setting up encrypted tunnel...",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                )
            }

            Spacer(Modifier.height(36.dp))

            // Steps in glass cards
            steps.forEachIndexed { index, step ->
                ConnectionStepItem(step = step, delay = index * 150L)
                if (index < steps.lastIndex) {
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
private fun ConnectionStepItem(step: ConnectionStep, delay: Long) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(delay)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInHorizontally(tween(300)) { -20 }
    ) {
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 16.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AnimatedContent(
                    targetState = step.isComplete,
                    transitionSpec = { scaleIn() + fadeIn() togetherWith scaleOut() + fadeOut() },
                    label = "stepCheck"
                ) { complete ->
                    if (complete) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint = StatusConnected,
                            modifier = Modifier.size(22.dp)
                        )
                    } else {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = PearLime.copy(alpha = 0.5f)
                        )
                    }
                }

                Spacer(Modifier.width(14.dp))

                Text(
                    text = step.name,
                    color = if (step.isComplete) TextPrimary else TextMuted,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
