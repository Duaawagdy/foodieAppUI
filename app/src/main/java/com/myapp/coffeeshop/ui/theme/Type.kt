package com.myapp.coffeeshop.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.myapp.coffeeshop.R

// Set of Material typography styles to start with
private  val unboundedShortFamily=FontFamily(
    Font(R.font.font_unbounded_bold, FontWeight.Bold, FontStyle.Normal),
    Font(R.font.font_unbounded_light, FontWeight.Light, FontStyle.Normal),
    Font(R.font.font_unbounded_regular, FontWeight.Normal, FontStyle.Normal)
)
@Immutable
data class AppTypography(
    val headline: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val titleSmall: TextStyle,
    val titleLight: TextStyle,
    val body: TextStyle,
    val bodyLight: TextStyle,
    val bodySmall: TextStyle,
    val label: TextStyle
)

val LocalAppTypography = staticCompositionLocalOf {
    AppTypography(
        headline = TextStyle.Default,
        titleLarge = TextStyle.Default,
        titleLight = TextStyle.Default,
        titleMedium = TextStyle.Default,
        titleSmall = TextStyle.Default,
        body = TextStyle.Default,
        bodyLight = TextStyle.Default,
        bodySmall = TextStyle.Default,
        label = TextStyle.Default
    )
}

val extendedTypography = AppTypography(
    headline = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 32.sp,
        fontWeight = FontWeight.Normal
    ),
    titleLarge = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 24.sp,
        fontWeight = FontWeight.Normal
    ),
    titleMedium = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 20.sp,
        fontWeight = FontWeight.Normal
    ),
    titleSmall = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    titleLight = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 20.sp,
        fontWeight = FontWeight.Light
    ),
    body = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    ),
    bodyLight = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Light
    ),
    bodySmall = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    ),
    label = TextStyle(
        fontFamily = unboundedShortFamily,
        fontSize = 11.sp,
        fontWeight = FontWeight.Light
    )
)