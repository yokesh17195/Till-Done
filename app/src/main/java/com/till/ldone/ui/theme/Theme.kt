package com.till.ldone.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val Light = lightColorScheme(
    primary = Color(0xFF6750A4), background = Color(0xFFFEF7FF),
    surface = Color(0xFFFEF7FF), error = Color(0xFFB3261E)
)
private val Dark = darkColorScheme(
    primary = Color(0xFFD0BCFF), background = Color(0xFF141218),
    surface = Color(0xFF141218), error = Color(0xFFF2B8B5)
)

@Composable
fun TillDoneTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) Dark else Light
        }

        darkTheme -> Dark
        else -> Light
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}