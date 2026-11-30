package com.solarview.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SolarColorScheme = lightColorScheme(
    primary = OlivePrimary,
    onPrimary = CardWhite,
    secondary = OliveSoft,
    onSecondary = CardWhite,
    background = OffWhite,
    onBackground = TextDark,
    surface = CardWhite,
    onSurface = TextDark,
    surfaceVariant = DayNormal,
    onSurfaceVariant = TextMuted
)

@Composable
fun SolarViewTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SolarColorScheme,
        typography = SolarTypography,
        content = content
    )
}
