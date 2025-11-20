package com.splitbill.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = NeonPurple,
    onPrimary = Color.White,
    secondary = AquaBlue,
    onSecondary = MidnightBlue,
    tertiary = MintGreen,
    background = DarkGradientStart,
    onBackground = SoftWhite,
    surface = DeepIndigo,
    onSurface = SoftWhite,
    surfaceVariant = DeepIndigo.copy(alpha = 0.7f),
    onSurfaceVariant = WarmGray
)

private val DarkColorScheme = darkColorScheme(
    primary = NeonPurple,
    onPrimary = Color.White,
    secondary = AquaBlue,
    onSecondary = MidnightBlue,
    tertiary = MintGreen,
    background = MidnightBlue,
    onBackground = SoftWhite,
    surface = DeepIndigo,
    onSurface = SoftWhite,
    surfaceVariant = DeepIndigo.copy(alpha = 0.85f),
    onSurfaceVariant = WarmGray
)

@Composable
fun SplitBillAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}


