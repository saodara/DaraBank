package com.dara.mobilebankingapp.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val LightBankColors
    @Composable get() = lightColorScheme(
        primary = Color(0xFFE2232A),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFDAD9),
        onPrimaryContainer = Color(0xFF410004),
        secondary = Color(0xFF003B71),
        background = Color(0xFFF5F7FB),
        surface = Color.White,
        surfaceVariant = Color(0xFFEAF2FA),
        outline = Color(0xFFD7DFEA),
    )

val DarkBankColors
    @Composable get() = darkColorScheme(
        primary = Color(0xFFFFB3B0),
        onPrimary = Color(0xFF690009),
        primaryContainer = Color(0xFFA60012),
        onPrimaryContainer = Color(0xFFFFDAD9),
        secondary = Color(0xFF9DCAFF),
        background = Color(0xFF101923),
        surface = Color(0xFF17212C),
        surfaceVariant = Color(0xFF243447),
        outline = Color(0xFF64748B),
    )
