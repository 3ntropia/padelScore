package com.example.myapplication.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material3.ColorScheme
import androidx.wear.compose.material3.MaterialTheme

// Colores de alto contraste para uso bajo el sol
private val HighContrastColorScheme = ColorScheme(
    primary = Color(0xFF00FF00),              // Verde brillante
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF00DD00),
    onPrimaryContainer = Color.Black,
    
    secondary = Color(0xFFFFFF00),            // Amarillo brillante
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFFDDDD00),
    onSecondaryContainer = Color.Black,
    
    tertiary = Color(0xFF00FFFF),             // Cyan brillante
    onTertiary = Color.Black,
    tertiaryContainer = Color(0xFF00DDDD),
    onTertiaryContainer = Color.Black,
    
    //surface = Color.Black,                     // Fondo negro puro
    onSurface = Color.White,
    surfaceContainer = Color(0xFF1A1A1A),
    onSurfaceVariant = Color.White,
    
    background = Color.Black,                  // Fondo negro puro
    onBackground = Color.White,
    
    error = Color(0xFFFF0000),                // Rojo brillante
    onError = Color.Black,
    errorContainer = Color(0xFFDD0000),
    onErrorContainer = Color.White,
    
    outline = Color.White,
    outlineVariant = Color(0xFF999999)
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HighContrastColorScheme,
        content = content
    )
}