package com.splitbill.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import com.splitbill.app.ui.theme.AquaBlue
import com.splitbill.app.ui.theme.DarkGradientEnd
import com.splitbill.app.ui.theme.DarkGradientStart
import com.splitbill.app.ui.theme.NeonPurple

@Composable
fun GradientBackground(
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(DarkGradientStart, DarkGradientEnd, NeonPurple.copy(alpha = 0.8f), AquaBlue.copy(alpha = 0.6f)),
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = colors,
                    tileMode = TileMode.Clamp
                )
            )
    ) {
        content()
    }
}

