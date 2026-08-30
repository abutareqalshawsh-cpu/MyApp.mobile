package com.example.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object GlassTokens {
    val CardRadiusLarge = 24.dp
    val CardRadiusMedium = 18.dp
    val CardRadiusSmall = 12.dp
    val ButtonRadius = 16.dp
    val PillRadius = 32.dp

    val BorderSubtleWidth = 1.dp
    val BorderGoldWidth = 1.2.dp

    val ShadowSoft = 10.dp
    val ShadowMedium = 16.dp
}

@Composable
fun Modifier.liquidGlassCard(
    shape: Shape = RoundedCornerShape(GlassTokens.CardRadiusLarge),
    isDark: Boolean = true,
    hasGoldBorder: Boolean = false,
    elevation: Dp = 8.dp
): Modifier {
    val backgroundColor = if (isDark) {
        Color(0xD90B2E6B) // 85% opacity dark blue
    } else {
        Color(0xF2FFFFFF) // 95% opacity crisp white
    }

    val borderColor = if (hasGoldBorder) {
        Color(0x66F4B51B)
    } else if (isDark) {
        Color(0x33FFFFFF)
    } else {
        Color(0x1F123B83)
    }

    return this
        .shadow(
            elevation = elevation,
            shape = shape,
            ambientColor = if (isDark) Color(0x66071C42) else Color(0x1A123B83),
            spotColor = if (hasGoldBorder) Color(0x33F4B51B) else Color(0x330B2E6B)
        )
        .clip(shape)
        .background(backgroundColor)
        .border(
            width = if (hasGoldBorder) GlassTokens.BorderGoldWidth else GlassTokens.BorderSubtleWidth,
            color = borderColor,
            shape = shape
        )
}

@Composable
fun Modifier.glassHeroCard(
    shape: Shape = RoundedCornerShape(26.dp)
): Modifier {
    val gradientBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xF20B2E6B),
            Color(0xE6123B83),
            Color(0xDB1E4F91)
        )
    )

    return this
        .shadow(
            elevation = 12.dp,
            shape = shape,
            ambientColor = Color(0x66071C42),
            spotColor = Color(0x4DF4B51B)
        )
        .clip(shape)
        .background(gradientBrush)
        .border(
            width = 1.2.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0x80F4B51B),
                    Color(0x33FFFFFF),
                    Color(0x401E4F91)
                )
            ),
            shape = shape
        )
}

@Composable
fun Modifier.glassNavbar(
    shape: Shape = RoundedCornerShape(30.dp)
): Modifier {
    return this
        .shadow(
            elevation = 20.dp,
            shape = shape,
            ambientColor = Color(0x40071C42),
            spotColor = Color(0x33123B83)
        )
        .clip(shape)
        .background(Color(0xF50B2E6B))
        .border(
            width = 1.dp,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0x4DF4B51B), Color(0x26FFFFFF))
            ),
            shape = shape
        )
}
