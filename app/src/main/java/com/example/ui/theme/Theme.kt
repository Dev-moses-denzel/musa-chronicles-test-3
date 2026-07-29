package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MusaDarkColorScheme = darkColorScheme(
    primary = IceBluePrimary,
    onPrimary = OnIceBluePrimary,
    secondary = IceBlueContainer,
    onSecondary = TextLight,
    tertiary = GoldNeon,
    background = DarkBackground,
    onBackground = TextLight,
    surface = DarkSurface,
    onSurface = TextLight,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextMuted,
    outline = BorderGlow
)

@Composable
fun MusaChroniclesTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MusaDarkColorScheme,
        typography = Typography,
        content = content
    )
}

