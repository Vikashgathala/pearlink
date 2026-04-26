package com.pearlink.app.ui.screens.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pearlink.app.ui.components.MeshGradientBackground
import com.pearlink.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToPermissions: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val destination by viewModel.destination.collectAsState()

    var logoVisible by remember { mutableStateOf(false) }
    var textVisible by remember { mutableStateOf(false) }

    val logoScale by animateFloatAsState(
        targetValue = if (logoVisible) 1f else 0.2f,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessLow),
        label = "logoScale"
    )
    val logoAlpha by animateFloatAsState(
        targetValue = if (logoVisible) 1f else 0f,
        animationSpec = tween(600),
        label = "logoAlpha"
    )
    val logoRotation by animateFloatAsState(
        targetValue = if (logoVisible) 0f else -15f,
        animationSpec = spring(dampingRatio = 0.5f),
        label = "logoRotation"
    )

    LaunchedEffect(Unit) {
        delay(300)
        logoVisible = true
        delay(700)
        textVisible = true
    }

    LaunchedEffect(destination) {
        when (destination) {
            SplashDestination.PERMISSIONS -> onNavigateToPermissions()
            SplashDestination.HOME -> onNavigateToHome()
            null -> {}
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        MeshGradientBackground()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🍐",
                fontSize = 88.sp,
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha)
                    .rotate(logoRotation)
            )

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(
                visible = textVisible,
                enter = fadeIn(tween(500))
            ) {
                TypewriterText(
                    text = "PearLink",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        color = PearLime,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            AnimatedVisibility(
                visible = textVisible,
                enter = fadeIn(tween(500, delayMillis = 400))
            ) {
                Text(
                    text = "Link Your World",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = TextSecondary
                    )
                )
            }
        }
    }
}

@Composable
fun TypewriterText(text: String, style: androidx.compose.ui.text.TextStyle) {
    var visibleChars by remember { mutableIntStateOf(0) }

    LaunchedEffect(text) {
        for (i in 1..text.length) {
            delay(70)
            visibleChars = i
        }
    }

    Row {
        Text(text = text.take(visibleChars), style = style)
        // Blinking cursor
        val cursorAlpha by rememberInfiniteTransition(label = "cursor").animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse),
            label = "cursorBlink"
        )
        if (visibleChars < text.length) {
            Text("|", style = style.copy(color = style.color.copy(alpha = cursorAlpha)))
        }
    }
}
