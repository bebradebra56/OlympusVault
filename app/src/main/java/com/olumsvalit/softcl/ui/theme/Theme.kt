package com.olumsvalit.softcl.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val OlympusDarkColorScheme = darkColorScheme(
    primary = OlympusGold,
    onPrimary = OlympusBlue,
    primaryContainer = OlympusGoldDark,
    onPrimaryContainer = OlympusBlue,
    secondary = EtherealBlue,
    onSecondary = OlympusBlue,
    secondaryContainer = EtherealBlueDark,
    onSecondaryContainer = MarbleWhite,
    tertiary = DivinePurple,
    onTertiary = MarbleWhite,
    background = OlympusBlue,
    onBackground = MarbleWhite,
    surface = OlympusBlueLight,
    onSurface = MarbleWhite,
    surfaceVariant = OlympusBlueDark,
    onSurfaceVariant = MarbleGray,
    error = Color(0xFFFF5252),
    onError = MarbleWhite
)

private val OlympusLightColorScheme = lightColorScheme(
    primary = LightGold,
    onPrimary = Color.White,
    primaryContainer = LightGoldSoft,
    onPrimaryContainer = LightBlue,
    secondary = LightBlueAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE3F2FD),
    onSecondaryContainer = LightBlue,
    tertiary = Color(0xFF9C7AB5),
    onTertiary = Color.White,
    background = CreamBackground,
    onBackground = LightBlue,
    surface = IvoryWhite,
    onSurface = LightBlue,
    surfaceVariant = SoftGray,
    onSurfaceVariant = LightBlueSoft,
    outline = WarmGray,
    error = Color(0xFFB71C1C),
    onError = Color.White
)

@Composable
fun OlympusVaultTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) OlympusDarkColorScheme else OlympusLightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}