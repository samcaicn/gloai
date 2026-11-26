package com.tuptup.speech.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Accent = Color(0xFF00D4A0)
val Bg = Color(0xFF0F1115)
val Card = Color(0xFF1A1D24)
val Card2 = Color(0xFF222630)
val Muted = Color(0xFF9AA0A6)

@Composable
fun TuptupTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val colors = darkColorScheme(
        primary = Accent,
        onPrimary = Color(0xFF04231A),
        surface = Card,
        onSurface = Color(0xFFE8EAED),
        background = Bg,
        onBackground = Color(0xFFE8EAED),
        surfaceVariant = Card2,
        error = Color(0xFFFF5D5D)
    )
    MaterialTheme(colorScheme = colors, content = content)
}
