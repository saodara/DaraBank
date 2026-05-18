package com.dara.mobilebankingapp.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val LightBankColors
    @Composable get() = lightColorScheme(
        primary = Color(0xFF0B6E4F),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFCDEFE1),
        onPrimaryContainer = Color(0xFF073B2B),
        secondary = Color(0xFF244C66),
        background = Color(0xFFF5F7F9),
        surface = Color.White,
        surfaceVariant = Color(0xFFE8EEF1),
        outline = Color(0xFFB8C4CA),
    )

val DarkBankColors
    @Composable get() = darkColorScheme(
        primary = Color(0xFF61D6A4),
        onPrimary = Color(0xFF063A29),
        primaryContainer = Color(0xFF0E503B),
        onPrimaryContainer = Color(0xFFDDF8EA),
        secondary = Color(0xFFA8D3EE),
        background = Color(0xFF101415),
        surface = Color(0xFF171D1F),
        surfaceVariant = Color(0xFF243035),
        outline = Color(0xFF52646C),
    )
