package com.hazrat.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import monolithaudiorecorder.common.ui.generated.resources.Inter_medium
import monolithaudiorecorder.common.ui.generated.resources.Inter_regular
import monolithaudiorecorder.common.ui.generated.resources.Inter_semi_bold
import org.jetbrains.compose.resources.Font
import monolithaudiorecorder.common.ui.generated.resources.Res
import monolithaudiorecorder.common.ui.generated.resources.manrope_bold


/**
 * @author hazratummar
 * Created on 19/03/26
 */


@Composable
fun MonropeFontFamily() = FontFamily(
    Font(Res.font.manrope_bold, weight = FontWeight.Bold),
    Font(Res.font.manrope_bold, weight = FontWeight.SemiBold),
)

@Composable
fun InterFontFamily() = FontFamily(
    Font(Res.font.Inter_regular, weight = FontWeight.Normal),
    Font(Res.font.Inter_medium, weight = FontWeight.Medium),
    Font(Res.font.Inter_semi_bold, weight = FontWeight.SemiBold)
)

@Composable
fun AppTypography () : Typography {

    val manrope = MonropeFontFamily()
    val inter = InterFontFamily()

    return Typography(
        headlineLarge = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            lineHeight = 38.sp
        ),

        headlineMedium = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp,
            lineHeight = 30.sp
        ),

        titleLarge = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp
        ),
        // 🧾 Body
        bodyLarge = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),

        bodyMedium = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),

        // 🏷 Labels
        labelLarge = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        ),

        labelMedium = TextStyle(
            fontFamily = inter,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp
        )
    )
}