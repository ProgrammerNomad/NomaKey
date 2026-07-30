package com.nomakey.authenticator.watch.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Colors

val WearPrimary = Color(0xFF1976D2)
val WearUrgent = Color(0xFFF57C00)
val WearBackground = Color(0xFF000000)
val WearOnSurface = Color(0xFFFFFFFF)

object WearTypography {
    fun otpDisplay(round: Boolean = true) = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = if (round) 28.sp else 32.sp
    )

    val issuer = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )

    val caption = TextStyle(
        fontSize = 11.sp
    )
}

private val wearColors = Colors(
    primary = WearPrimary,
    secondary = WearPrimary,
    background = WearBackground,
    surface = Color(0xFF1A1A1A),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = WearOnSurface,
    onSurface = WearOnSurface,
    error = Color(0xFFCF6679),
    onError = Color.Black
)

@Composable
fun NomaWearTheme(content: @Composable () -> Unit) {
    MaterialTheme(colors = wearColors, content = content)
}
