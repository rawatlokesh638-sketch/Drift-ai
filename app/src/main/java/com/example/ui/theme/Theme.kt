package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NexusDarkColorScheme = darkColorScheme(
    primary = NexusPurple,
    onPrimary = Color.White,
    primaryContainer = NexusPurpleContainer,
    onPrimaryContainer = NexusPurpleLight,
    secondary = NexusCyan,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF0C3547),
    onSecondaryContainer = NexusCyanLight,
    tertiary = NexusPink,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFF4A122E),
    onTertiaryContainer = NexusPinkLight,
    background = NexusBackground,
    onBackground = NexusTextPrimary,
    surface = NexusSurface,
    onSurface = NexusTextPrimary,
    surfaceVariant = NexusSurfaceVariant,
    onSurfaceVariant = NexusTextSecondary,
    outline = NexusBorder,
    outlineVariant = NexusBorderGlow
)

@Composable
fun NexusAITheme(
    darkTheme: Boolean = true, // NEXUS AI is designed as a rich deep cosmic experience
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NexusDarkColorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    NexusAITheme(darkTheme = darkTheme, content = content)
}
