package com.hazrat.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color


/**
 * @author hazratummar
 * Created on 19/03/26
 */

// 🎯 Brand Colors
val Primary = Color(0xFF6366F1)
val Secondary = Color(0xFF121212)
val Tertiary = Color(0xFFF8FAFC)
val BackgroundBase = Color(0xFF0F172A)

// 🎯 Extended UI Colors
val Surface = Color(0xFF111827)
val SurfaceVariant = Color(0xFF1E293B)
val Outline = Color(0xFF334155)

// 🎯 Text Colors
val OnPrimary = Color(0xFFFFFFFF)
val OnSecondary = Color(0xFFE5E7EB)
val OnBackground = Color(0xFFE2E8F0)
val OnSurface = Color(0xFFE2E8F0)

// 🎯 Status
val Error = Color(0xFFEF4444)

// 🌙 Dark Color Scheme
val AppDarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,

    secondary = Secondary,
    onSecondary = OnSecondary,

    tertiary = Tertiary,
    onTertiary = Color(0xFF0F172A),

    background = BackgroundBase,
    onBackground = OnBackground,

    surface = Surface,
    onSurface = OnSurface,

    surfaceVariant = SurfaceVariant,
    outline = Outline,

    error = Error,
    onError = Color.White
)

val AppLightColorScheme = lightColorScheme()