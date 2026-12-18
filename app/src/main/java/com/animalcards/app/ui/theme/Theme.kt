package com.animalcards.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val WarmLightColorScheme = lightColorScheme(
    primary = Color(0xFFFF8A4C),
    onPrimary = Color.White,
    secondary = Color(0xFF4CAF50),
    onSecondary = Color.White,
    background = Color(0xFFFFFBF4),
    onBackground = Color(0xFF2B241E),
    surface = Color.White,
    onSurface = Color(0xFF2B241E),
    surfaceVariant = Color(0xFFF5EFE6),
    onSurfaceVariant = Color(0xFF6E6258)
)

@Composable
fun AnimalCardsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WarmLightColorScheme,
        content = content
    )
}
