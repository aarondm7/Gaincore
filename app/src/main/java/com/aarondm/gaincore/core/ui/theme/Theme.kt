package com.aarondm.gaincore.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val GaincoreColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = GreenOnPrimary,
    primaryContainer = GreenPrimaryContainer,
    onPrimaryContainer = GreenOnPrimaryContainer,
    secondary = GreenSecondary,
    background = LightBackground,
    surface = LightSurface,
    onBackground = LightOnSurface,
    onSurface = LightOnSurface,
)

@Composable
fun GaincoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GaincoreColorScheme,
        typography = Typography,
        content = content,
    )
}