package com.pearlink.app.ui.theme

import android.app.Activity
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PearEmerald,
    onPrimary = Color.White,
    primaryContainer = PearEmerald.copy(alpha = 0.2f),
    onPrimaryContainer = PearLime,
    secondary = PearTeal,
    onSecondary = Color.White,
    secondaryContainer = PearTeal.copy(alpha = 0.15f),
    tertiary = PearLime,
    onTertiary = DarkBackground,
    background = DarkBackground,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = GlassBorder,
    outlineVariant = GlassHighlight,
    error = StatusDisconnected,
    onError = Color.White,
    surfaceContainerHighest = GlassPrimary,
)

@Composable
fun PearLinkTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Fully transparent system bars for edge-to-edge glass effect
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PearLinkTypography,
        shapes = PearLinkShapes,
        content = content
    )
}
