package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = AlNasserPrimaryBlue,
    onPrimary = AlNasserWhite,
    primaryContainer = AlNasserDarkBlue,
    onPrimaryContainer = AlNasserSkySoft,
    secondary = AlNasserGold,
    onSecondary = AlNasserMidnight,
    secondaryContainer = AlNasserDeepGold,
    onSecondaryContainer = AlNasserWhite,
    tertiary = AlNasserLightNavy,
    onTertiary = AlNasserWhite,
    background = AlNasserMidnight,
    onBackground = AlNasserWhite,
    surface = AlNasserDarkBlue,
    onSurface = AlNasserWhite,
    surfaceVariant = AlNasserPrimaryBlue,
    onSurfaceVariant = AlNasserSkySoft,
    outline = GlassBorderSubtle,
    error = StateError,
    onError = AlNasserWhite
)

private val LightColorScheme = lightColorScheme(
    primary = AlNasserPrimaryBlue,
    onPrimary = AlNasserWhite,
    primaryContainer = AlNasserSkySoft,
    onPrimaryContainer = AlNasserDarkBlue,
    secondary = AlNasserGold,
    onSecondary = AlNasserMidnight,
    secondaryContainer = Color(0xFFFEF3C7),
    onSecondaryContainer = Color(0xFF92400E),
    tertiary = AlNasserSupportingBlue,
    onTertiary = AlNasserWhite,
    background = AlNasserBackgroundLight,
    onBackground = AlNasserDarkText,
    surface = AlNasserSurfaceLight,
    onSurface = AlNasserDarkText,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = AlNasserSecondaryNeutral,
    outline = AlNasserBorderLight,
    error = StateError,
    onError = AlNasserWhite
)

@Composable
fun AlNasserTheme(
    darkTheme: Boolean = true, // Elegant Dark design theme
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
