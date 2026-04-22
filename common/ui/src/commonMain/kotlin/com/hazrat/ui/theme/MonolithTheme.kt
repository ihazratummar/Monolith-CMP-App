package com.hazrat.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider


/**
 * @author hazratummar
 * Created on 19/03/26
 */
 
@Composable
fun MonolithTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme)  AppDarkColorScheme else AppLightColorScheme

    CompositionLocalProvider(){
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography(),
            content = content
        )
    }
}