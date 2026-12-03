package com.example.fianzapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Navy,
    onPrimary = Surface,
    primaryContainer = Navy,
    onPrimaryContainer = Surface,
    secondary = Teal,
    onSecondary = Surface,
    secondaryContainer = TealContainer,
    onSecondaryContainer = OnTealContainer,
    tertiary = Amber,
    onTertiary = Surface,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = Amber,
    background = Background,
    onBackground = OnSurface,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,
    outline = Outline,
    outlineVariant = OutlineVariant,
    error = ErrorRed,
    onError = Surface
)

private val DarkColorScheme = darkColorScheme(
    primary = SkyBlue,
    onPrimary = NavyNight,
    primaryContainer = NavyNight,
    onPrimaryContainer = OnSurfaceDark,
    secondary = TealBright,
    onSecondary = NavyNight,
    secondaryContainer = TealContainerDark,
    onSecondaryContainer = OnTealContainerDark,
    tertiary = AmberDark,
    onTertiary = NavyNight,
    tertiaryContainer = AmberContainerDark,
    onTertiaryContainer = AmberContainer,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = ErrorRedDark,
    onError = NavyNight
)

/**
 * Fianzapp's theme. Dynamic colour is off on purpose: the app keeps its own look whatever the
 * wallpaper of the phone is.
 */
@Composable
fun FianzappTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
