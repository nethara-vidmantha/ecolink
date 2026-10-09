package com.ecolink.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = EcoGreenPrimary,
    onPrimary = Color.White,
    primaryContainer = EcoGreenContainer,
    onPrimaryContainer = Color.White,
    surface = EcoSurface,
    onSurface = EcoOnSurface,
    surfaceVariant = EcoSurfaceContainer,
    onSurfaceVariant = EcoOnSurfaceVariant,
    background = EcoSurface,
    onBackground = EcoOnSurface,
    error = EcoError,
    onError = Color.White,
    errorContainer = EcoErrorContainer,
    onErrorContainer = EcoOnErrorContainer
)

@Composable
fun EcoLinkTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
