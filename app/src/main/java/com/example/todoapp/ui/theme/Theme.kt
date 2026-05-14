package com.example.todoapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Color(0xFF4F46E5),           // Indigo
    onPrimary = Color.White,
    secondary = Color(0xFF14B8A6),         // Teal
    background = Color(0xFFF6F7FB),
    surface = Color.White,
    error = Color(0xFFEF4444)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB4B1FF),
    onPrimary = Color(0xFF1B1B4D),
    secondary = Color(0xFF5EEAD4),
    background = Color(0xFF0B0B10),
    surface = Color(0xFF141420),
    error = Color(0xFFFF6B6B)
)

@Composable
fun ToDoAppTheme(content: @Composable () -> Unit) {
    val darkTheme = isSystemInDarkTheme()
    val colorScheme = if (darkTheme) DarkColors else LightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = Shapes(
            extraLarge = RoundedCornerShape(28.dp),
            large = RoundedCornerShape(22.dp),
            medium = RoundedCornerShape(18.dp),
            small = RoundedCornerShape(14.dp)
        ),
        content = content
    )
}