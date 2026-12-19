package com.example.mobileapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    //Main Purple
    primary = Color(0xFFD08CFF),
    onPrimary = Color(0xFF381E72),
    //Lavender highlights
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    //Dark Purple Background
    background = Color(0xFF171123),
    onBackground = Color(0xFFE8DEF8),
    //Cards and Surface
    surface = Color(0xFF261D35),
    onSurface = Color(0xFFE8DEF8),
    //Secondary colors
    secondary = Color(0xFFCCC2DC),
    onSecondary = Color(0xFF332D41)
)

private val LightColorScheme = lightColorScheme(
    //Main purple color
    primary = Color(0xFF6750A4),
    onPrimary = Color.White,
    //Lavender
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    //Background
    background = Color(0xFFF0E6FF),
    onBackground = Color(0xFF21005D),
    //Cards
    surface = Color.White,
    onSurface = Color(0xFF21005D)



    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MobileAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}