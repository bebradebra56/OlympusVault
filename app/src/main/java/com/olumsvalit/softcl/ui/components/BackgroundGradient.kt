package com.olumsvalit.softcl.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.olumsvalit.softcl.ui.theme.*

@Composable
fun Modifier.olympusBackground(isDark: Boolean = isSystemInDarkTheme()): Modifier {
    return this.background(
        brush = if (isDark) {
            Brush.verticalGradient(
                colors = listOf(
                    OlympusBlueDark,
                    OlympusBlue,
                    OlympusBlueLight
                )
            )
        } else {
            Brush.verticalGradient(
                colors = listOf(
                    CreamBackground,
                    IvoryWhite,
                    SoftGray
                )
            )
        }
    )
}

@Composable
fun Modifier.olympusSimpleBackground(isDark: Boolean = isSystemInDarkTheme()): Modifier {
    return this.background(
        brush = if (isDark) {
            Brush.verticalGradient(
                colors = listOf(
                    OlympusBlueDark,
                    OlympusBlue
                )
            )
        } else {
            Brush.verticalGradient(
                colors = listOf(
                    IvoryWhite,
                    CreamBackground
                )
            )
        }
    )
}

