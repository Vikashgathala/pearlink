package com.pearlink.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.math.*
import kotlin.random.Random

data class Particle(
    var x: Float,
    var y: Float,
    val radius: Float,
    val speed: Float,
    val alpha: Float,
    val angle: Float
)

@Composable
fun ParticleBackground(
    particleCount: Int = 30,
    color: Color = Color(0xFF0D7C66)
) {
    val particles = remember {
        List(particleCount) {
            Particle(
                x = Random.nextFloat() * 1000f,
                y = Random.nextFloat() * 2000f,
                radius = Random.nextFloat() * 3f + 1f,
                speed = Random.nextFloat() * 0.5f + 0.1f,
                alpha = Random.nextFloat() * 0.4f + 0.1f,
                angle = Random.nextFloat() * PI.toFloat() * 2f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "particles")
    val time by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(60_000, easing = LinearEasing)
        ),
        label = "particleTime"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        particles.forEach { p ->
            val px = (p.x + sin(time * p.speed * 0.02f + p.angle) * 50f) % w
            val py = (p.y + cos(time * p.speed * 0.01f + p.angle) * 30f) % h

            drawCircle(
                color = color.copy(alpha = p.alpha),
                radius = p.radius,
                center = Offset(
                    if (px < 0) px + w else px,
                    if (py < 0) py + h else py
                )
            )
        }

        // Draw connecting lines for nearby particles
        particles.forEach { p1 ->
            particles.forEach { p2 ->
                val x1 = (p1.x + sin(time * p1.speed * 0.02f + p1.angle) * 50f) % w
                val y1 = (p1.y + cos(time * p1.speed * 0.01f + p1.angle) * 30f) % h
                val x2 = (p2.x + sin(time * p2.speed * 0.02f + p2.angle) * 50f) % w
                val y2 = (p2.y + cos(time * p2.speed * 0.01f + p2.angle) * 30f) % h

                val dist = sqrt((x1 - x2).pow(2) + (y1 - y2).pow(2))
                if (dist < 150f && dist > 0f) {
                    drawLine(
                        color = color.copy(alpha = (1f - dist / 150f) * 0.15f),
                        start = Offset(x1, y1),
                        end = Offset(x2, y2),
                        strokeWidth = 0.5f
                    )
                }
            }
        }
    }
}
