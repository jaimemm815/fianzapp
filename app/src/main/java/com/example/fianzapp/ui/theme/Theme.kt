package com.example.fianzapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Navy, onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE9F6), onPrimaryContainer = Color(0xFF102D46),
    secondary = Teal, onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFC9F0E8), onSecondaryContainer = Color(0xFF003B34),
    tertiary = Color(0xFF526578), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDAE6F2), onTertiaryContainer = Color(0xFF172B3B),
    background = LightBackground, onBackground = Color(0xFF172B3B),
    surface = Color(0xFFFFFFFF), onSurface = Color(0xFF172B3B),
    surfaceVariant = Color(0xFFE2E9EF), onSurfaceVariant = Color(0xFF425361),
    outline = Color(0xFF687784), outlineVariant = Color(0xFFCBD5DE),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
    inverseSurface = Color(0xFF293845), inverseOnSurface = Color(0xFFF0F5F9),
    inversePrimary = LightNavy,
    surfaceTint = Navy
)

private val DarkColorScheme = darkColorScheme(
    primary = LightNavy, onPrimary = Color(0xFF12324F),
    primaryContainer = Color(0xFF234765), onPrimaryContainer = Color(0xFFDCE9F6),
    secondary = LightTeal, onSecondary = Color(0xFF00382F),
    secondaryContainer = Color(0xFF075047), onSecondaryContainer = Color(0xFFC9F0E8),
    tertiary = Color(0xFFB7CADC), onTertiary = Color(0xFF233746),
    tertiaryContainer = Color(0xFF3A4E60), onTertiaryContainer = Color(0xFFDAE6F2),
    background = DarkBackground, onBackground = Color(0xFFE3EAF1),
    surface = Color(0xFF17242F), onSurface = Color(0xFFE3EAF1),
    surfaceVariant = Color(0xFF2D3D49), onSurfaceVariant = Color(0xFFC0CDD7),
    outline = Color(0xFF91A2AF), outlineVariant = Color(0xFF475966),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    inverseSurface = Color(0xFFE3EAF1), inverseOnSurface = Color(0xFF243440),
    inversePrimary = Navy,
    surfaceTint = LightNavy
)

@Suppress("UNUSED_PARAMETER")
@Composable
fun FianzappTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Retained for source compatibility; branding is fixed.
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
