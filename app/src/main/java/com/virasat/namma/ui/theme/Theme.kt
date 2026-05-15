package com.virasat.namma.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD4AF37), // Heritage Gold
    secondary = Color(0xFF8B4513), // Sandalwood Brown
    tertiary = Color(0xFFB8860B)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFD4AF37),
    secondary = Color(0xFF8B4513),
    tertiary = Color(0xFFB8860B),
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
)

@Composable
fun VirasatNammaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(), // Using default Typography for now
        shapes = Shapes,
        content = content
    )
}
