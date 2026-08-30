package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Primary Institutional Brand Colors for Al-Nasser University (جامعة الناصر)
val AlNasserPrimaryBlue = Color(0xFF123B83)
val AlNasserDarkBlue = Color(0xFF0B2E6B)
val AlNasserMidnight = Color(0xFF071C42)
val AlNasserSupportingBlue = Color(0xFF1E4F91)
val AlNasserLightNavy = Color(0xFF285FA8)
val AlNasserSkySoft = Color(0xFFEBF3FC)

// Luxury Gold Accents
val AlNasserGold = Color(0xFFF4B51B)
val AlNasserLightGold = Color(0xFFFFC72C)
val AlNasserDeepGold = Color(0xFFD4970E)
val AlNasserGoldGlow = Color(0x33F4B51B)
val AlNasserGoldGlowSoft = Color(0x1AF4B51B)

// Neutrals & Surfaces
val AlNasserWhite = Color(0xFFFFFFFF)
val AlNasserBackgroundLight = Color(0xFFF5F7FA)
val AlNasserSurfaceLight = Color(0xFFFFFFFF)
val AlNasserDarkText = Color(0xFF172033)
val AlNasserSecondaryNeutral = Color(0xFF667085)
val AlNasserMutedText = Color(0xFF94A3B8)
val AlNasserBorderLight = Color(0xFFE2E8F0)

// Glassmorphism System Colors
val GlassBackgroundDark = Color(0xCC0B2E6B)
val GlassCardBlue = Color(0xDD123B83)
val GlassCardNavy = Color(0xE60D3375)
val GlassSurfaceLight = Color(0xE6FFFFFF)
val GlassBorderSubtle = Color(0x33FFFFFF)
val GlassBorderGold = Color(0x59F4B51B)
val GlassHighlight = Color(0x26FFFFFF)

// Semantic Accents
val StateSuccess = Color(0xFF10B981)
val StateSuccessBg = Color(0x1F10B981)
val StateWarning = Color(0xFFF59E0B)
val StateWarningBg = Color(0x1FF59E0B)
val StateError = Color(0xFFEF4444)
val StateErrorBg = Color(0x1FEF4444)
val StateInfo = Color(0xFF3B82F6)
val StateInfoBg = Color(0x1F3B82F6)

// Gradient Brushes
val AlNasserHeroGradient = Brush.linearGradient(
    colors = listOf(AlNasserDarkBlue, AlNasserPrimaryBlue, AlNasserSupportingBlue)
)

val AlNasserBackgroundGradient = Brush.verticalGradient(
    colors = listOf(AlNasserMidnight, AlNasserDarkBlue, AlNasserPrimaryBlue)
)

val AlNasserGoldGradient = Brush.linearGradient(
    colors = listOf(AlNasserLightGold, AlNasserGold, AlNasserDeepGold)
)

val GlassCardGradient = Brush.linearGradient(
    colors = listOf(Color(0x26FFFFFF), Color(0x0DFFFFFF))
)
