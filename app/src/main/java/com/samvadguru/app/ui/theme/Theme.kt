package com.samvadguru.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AmoledBackground = Color(0xFF0D0D12)
val CardSurface = Color(0xFF181822)
val CardSurfaceElevated = Color(0xFF212130)
val RoseCoral = Color(0xFFFF4B72)
val SoftPurple = Color(0xFF8A56AC)
val TextPrimary = Color(0xFFF5F5F7)
val TextSecondary = Color(0xFFA0A0B2)
val DividerSubtle = Color(0xFF2A2A38)

private val SamvadDarkColorScheme = darkColorScheme(
    primary = RoseCoral,
    onPrimary = Color.White,
    secondary = SoftPurple,
    onSecondary = Color.White,
    background = AmoledBackground,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = CardSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = DividerSubtle
)

private val SamvadTypography = Typography(
    headlineSmall = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = TextPrimary
    ),
    titleLarge = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = TextPrimary
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = TextPrimary
    ),
    bodyLarge = TextStyle(
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = TextSecondary
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = TextSecondary
    )
)

@Composable
fun SamvadGuruTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SamvadDarkColorScheme,
        typography = SamvadTypography,
        content = content
    )
}
