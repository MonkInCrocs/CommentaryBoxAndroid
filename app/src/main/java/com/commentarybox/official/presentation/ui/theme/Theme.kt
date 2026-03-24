package com.commentarybox.official.presentation.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Gold,
    secondary = AccentGreen,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = OnDark,
    onSecondary = OnDark,
    onBackground = OnDark,
    onSurface = OnDark,
    onSurfaceVariant = OnDarkSecondary // Mapping iOS secondary label
)

private val LightColorScheme = lightColorScheme(
    primary = Gold,
    secondary = AccentGreen,
    background = LightBackground,
    surface = LightSurface,
    onPrimary = OnLight,
    onSecondary = OnLight,
    onBackground = OnLight,
    onSurface = OnLight,
    onSurfaceVariant = OnLightSecondary // Mapping iOS secondary label
)

@Composable
fun CommentaryBoxTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
