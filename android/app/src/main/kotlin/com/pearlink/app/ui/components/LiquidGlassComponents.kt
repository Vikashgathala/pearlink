package com.pearlink.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pearlink.app.ui.theme.*

/**
 * Apple-inspired liquid glass card with frosted background,
 * gradient border, and subtle inner glow.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    borderWidth: Dp = 1.dp,
    glowColor: Color = PearLime.copy(alpha = 0.05f),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        GlassPrimary,
                        GlassOverlay,
                        GlassPrimary.copy(alpha = 0.06f)
                    )
                )
            )
            .border(
                width = borderWidth,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        GlassHighlight,
                        GlassBorder,
                        GlassBorder.copy(alpha = 0.08f)
                    )
                ),
                shape = shape
            )
            .drawBehind {
                // Inner top highlight — simulates light refraction
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.06f),
                            Color.Transparent
                        ),
                        startY = 0f,
                        endY = size.height * 0.3f
                    ),
                    cornerRadius = CornerRadius(cornerRadius.toPx())
                )
            }
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            content = content
        )
    }
}

/**
 * Glass surface — lighter glass effect suitable for smaller elements.
 */
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(GlassPrimary)
            .border(0.5.dp, GlassBorder, RoundedCornerShape(cornerRadius)),
        content = content
    )
}

/**
 * Liquid button with depth effect, inner glow, and spring press animation.
 */
@Composable
fun LiquidButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = Spring.StiffnessMediumLow),
        label = "buttonScale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "btnGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.35f,
        animationSpec = infiniteRepeatable(
            tween(2000, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "btnGlowAlpha"
    )

    val shape = RoundedCornerShape(20.dp)

    Box(
        modifier = modifier
            .scale(scale)
            .height(56.dp)
            .clip(shape)
            .background(
                brush = Brush.horizontalGradient(
                    colors = if (enabled) listOf(
                        PearEmerald,
                        PearEmerald.copy(alpha = 0.9f),
                        PearTeal
                    ) else listOf(
                        DarkSurfaceVariant,
                        DarkSurfaceVariant
                    )
                )
            )
            .border(
                1.dp,
                Brush.verticalGradient(
                    listOf(
                        PearLime.copy(alpha = if (enabled) glowAlpha else 0.05f),
                        Color.Transparent
                    )
                ),
                shape
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
            .drawBehind {
                // Top shine
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.12f),
                            Color.Transparent
                        ),
                        startY = 0f,
                        endY = size.height * 0.5f
                    ),
                    cornerRadius = CornerRadius(20.dp.toPx())
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            icon?.invoke()
            if (icon != null) Spacer(Modifier.width(8.dp))
            Text(
                text = text,
                color = if (enabled) TextPrimary else TextMuted,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)
            )
        }
    }
}

/**
 * Frosted glass bottom navigation bar with animated pill indicator.
 */
@Composable
fun GlassBottomBar(
    selectedIndex: Int,
    items: List<GlassNavItem>,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            GlassFrost,
                            GlassPrimary
                        )
                    )
                )
                .border(
                    0.5.dp,
                    GlassBorder,
                    RoundedCornerShape(32.dp)
                )
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                GlassNavItemView(
                    item = item,
                    isSelected = selectedIndex == index,
                    onClick = { onItemSelected(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

data class GlassNavItem(
    val label: String,
    val icon: @Composable () -> Unit,
    val selectedIcon: @Composable () -> Unit = icon
)

@Composable
private fun GlassNavItemView(
    item: GlassNavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgAlpha by animateFloatAsState(
        targetValue = if (isSelected) 0.15f else 0f,
        animationSpec = tween(300),
        label = "navBg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) PearLime else TextMuted,
        animationSpec = tween(300),
        label = "navColor"
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(PearLime.copy(alpha = bgAlpha))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
            if (isSelected) item.selectedIcon() else item.icon()
        }
        Spacer(Modifier.height(4.dp))
        Text(
            item.label,
            color = contentColor,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
        )
    }
}

/**
 * Animated mesh gradient background — creates an organic, flowing ambient effect.
 */
@Composable
fun MeshGradientBackground(
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(MeshGradient1, MeshGradient2, MeshGradient3, MeshGradient4)
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mesh")
    val time by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.2832f, // 2*PI
        animationSpec = infiniteRepeatable(
            tween(20_000, easing = LinearEasing)
        ),
        label = "meshTime"
    )

    // Pre-compute all trig values OUTSIDE the Canvas/DrawScope
    // to avoid conflicts with Compose's internal math operators
    val sinT = java.lang.Math.sin(time.toDouble()).toFloat()
    val cosT05 = java.lang.Math.cos((time * 0.5f).toDouble()).toFloat()
    val sinT06 = java.lang.Math.sin((time * 0.6f).toDouble()).toFloat()
    val cosT07 = java.lang.Math.cos((time * 0.7f).toDouble()).toFloat()
    val sinT08 = java.lang.Math.sin((time * 0.8f).toDouble()).toFloat()
    val cosT09 = java.lang.Math.cos((time * 0.9f).toDouble()).toFloat()
    val cosT04 = java.lang.Math.cos((time * 0.4f).toDouble()).toFloat()
    val sinT11 = java.lang.Math.sin((time * 1.1f).toDouble()).toFloat()

    // Pre-compute offset multipliers
    val offsets = listOf(
        0.3f + 0.15f * sinT to 0.2f + 0.1f * cosT07,
        0.7f + 0.1f * cosT05 to 0.3f + 0.15f * sinT08,
        0.5f + 0.2f * sinT06 to 0.7f + 0.1f * cosT09,
        0.2f + 0.1f * cosT04 to 0.8f + 0.1f * sinT11,
    )

    androidx.compose.foundation.Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        drawRect(color = DarkBackground)

        val blobRadius = w * 0.6f
        offsets.forEachIndexed { idx, (xMul, yMul) ->
            val center = Offset(w * xMul, h * yMul)
            val blobColor = colors[idx % colors.size]
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(blobColor.copy(alpha = 0.25f), Color.Transparent),
                    center = center,
                    radius = blobRadius
                ),
                radius = blobRadius,
                center = center
            )
        }
    }
}

