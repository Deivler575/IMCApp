package com.example.imcapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary   = Color(0xFF1565C0),
    secondary = Color(0xFF43A047),
    tertiary  = Color(0xFFFF6F00),
    background = Color(0xFFF8F9FA),
    surface    = Color(0xFFFFFFFF),
    onPrimary  = Color.White,
    onBackground = Color(0xFF1C1C1E),
    onSurface    = Color(0xFF1C1C1E)
)

@Composable
fun IMCAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
