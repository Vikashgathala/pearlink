package com.pearlink.app.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue

object PearLinkAnimations {
    const val SCREEN_TRANSITION_DURATION = 400
    const val BUTTON_PRESS_SCALE = 0.96f
    const val BUTTON_PRESS_DURATION = 100
    const val BUTTON_RELEASE_DURATION = 150
    const val CARD_STAGGER_DELAY = 50L
    const val PULSING_DURATION = 1500
    const val SHIMMER_DURATION = 1200
    const val GLOW_DURATION = 2000

    @Composable
    fun pulsingScale(): Float {
        val infiniteTransition = rememberInfiniteTransition(label = "pulse")
        val scale by infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.3f,
            animationSpec = infiniteRepeatable(
                animation = tween(PULSING_DURATION, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulseScale"
        )
        return scale
    }

    @Composable
    fun floatingOffset(): Float {
        val infiniteTransition = rememberInfiniteTransition(label = "float")
        val offset by infiniteTransition.animateFloat(
            initialValue = -2f,
            targetValue = 2f,
            animationSpec = infiniteRepeatable(
                animation = tween(3000, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "floatOffset"
        )
        return offset
    }

    @Composable
    fun glowAlpha(): Float {
        val infiniteTransition = rememberInfiniteTransition(label = "glow")
        val alpha by infiniteTransition.animateFloat(
            initialValue = 0.3f,
            targetValue = 0.8f,
            animationSpec = infiniteRepeatable(
                animation = tween(GLOW_DURATION, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "glowAlpha"
        )
        return alpha
    }
}
