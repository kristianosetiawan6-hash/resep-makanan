package com.example.tugass.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrangeDark,
    onPrimary = Color(0xFF4E1500),
    primaryContainer = Color(0xFF702200),
    onPrimaryContainer = Color(0xFFFFDBCF),
    secondary = SecondaryOrangeDark,
    onSecondary = Color(0xFF472A00),
    tertiary = TertiaryOrangeDark,
    background = Color(0xFF1A110E),
    onBackground = Color(0xFFF0DFDA),
    surface = Color(0xFF231916),
    onSurface = Color(0xFFF0DFDA),
    surfaceVariant = Color(0xFF382A26),
    onSurfaceVariant = Color(0xFFD8C2BC)
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryOrangeLight,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBCF),
    onPrimaryContainer = Color(0xFF3B0900),
    secondary = SecondaryOrangeLight,
    onSecondary = Color.White,
    tertiary = TertiaryOrangeLight,
    background = Color(0xFFFFF8F6),
    onBackground = Color(0xFF231916),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF231916),
    surfaceVariant = Color(0xFFF5E0D9),
    onSurfaceVariant = Color(0xFF53433F)
)

@Composable
fun TugassTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
