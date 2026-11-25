package com.example.writeworld.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val WriteWorldColorScheme = darkColorScheme(
    primary = AccentColor,
    onPrimary = BackgroundColor,

    secondary = AccentLightColor,
    onSecondary = BackgroundColor,

    primaryContainer = CoverColor,
    onPrimaryContainer = TextColor,

    secondaryContainer = CoverColor,
    onSecondaryContainer = TextColor,

    background = BackgroundColor,
    onBackground = TextColor,

    surface = CardColor,
    onSurface = TextColor,

    surfaceVariant = CoverColor,
    onSurfaceVariant = SecondaryTextColor,

    outline = SecondaryTextColor
)

@Composable
fun WriteWorldTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = WriteWorldColorScheme,
        typography = Typography,
        content = content
    )
}
