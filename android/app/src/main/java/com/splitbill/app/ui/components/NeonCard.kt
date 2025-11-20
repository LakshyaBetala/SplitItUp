package com.splitbill.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.matchParentSize
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.splitbill.app.ui.theme.AquaBlue
import com.splitbill.app.ui.theme.MintGreen
import com.splitbill.app.ui.theme.NeonPurple
import com.splitbill.app.ui.theme.SoftWhite

@Composable
fun NeonGlowCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    accentColor: Color = NeonPurple,
    cornerRadius: Dp = 28.dp,
    content: @Composable () -> Unit = {}
) {
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(
                    radiusX = 24.dp,
                    radiusY = 24.dp,
                    edgeTreatment = BlurredEdgeTreatment.Unbounded
                )
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(accentColor.copy(alpha = 0.8f), Color.Transparent)
                    )
                )
        )

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(cornerRadius))
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            accentColor.copy(alpha = 0.9f),
                            AquaBlue.copy(alpha = 0.7f),
                            MintGreen.copy(alpha = 0.6f)
                        )
                    )
                )
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            androidx.compose.material3.Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = SoftWhite
            )
            androidx.compose.material3.Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftWhite.copy(alpha = 0.85f),
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(top = 6.dp, bottom = 12.dp)
            )
            content()
        }
    }
}

