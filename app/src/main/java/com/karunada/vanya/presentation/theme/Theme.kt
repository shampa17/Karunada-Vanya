package com.karunada.vanya.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColors = darkColorScheme(
    primary = ForestCanopy,
    onPrimary = ForestMist,
    secondary = EarthBrown,
    onSecondary = ForestMist,
    tertiary = ForestLeaf,
    background = ForestDeep,
    onBackground = ForestMist,
    surface = ForestLeaf.copy(alpha = 0.55f),
    onSurface = ForestMist,
    surfaceVariant = ForestLeaf.copy(alpha = 0.35f),
    onSurfaceVariant = ForestMist.copy(alpha = 0.85f),
)

private val LightColors = lightColorScheme(
    primary = ForestLeaf,
    onPrimary = ForestMist,
    secondary = EarthBrown,
    onSecondary = ForestMist,
    tertiary = ForestCanopy,
    background = ForestMist,
    onBackground = ForestDeep,
    surface = ForestMist.copy(alpha = 0.85f),
    onSurface = ForestDeep,
)

@Composable
fun KarunadaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KarunadaTypography,
        content = content,
    )
}
