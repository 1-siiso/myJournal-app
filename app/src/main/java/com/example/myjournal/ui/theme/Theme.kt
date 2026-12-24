package com.example.myjournal.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.myjournal.domain.model.AppThemeMode

private val LightColorScheme = lightColorScheme(
    primary = LightPrimaryColor,
    onPrimary = Color.White,
    primaryContainer = LightPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = LightPrimaryColor,
    secondary = LightPrimaryColor,
    onSecondary = Color.White,
    secondaryContainer = LightPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = LightPrimaryColor,
    tertiary = LightAccentColor,
    onTertiary = Color.White,
    tertiaryContainer = LightAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = LightTextColor,
    background = LightBg,
    onBackground = LightTextColor,
    surface = LightSurfaceColor,
    surfaceContainerLow = LightSurfaceColor,
    surfaceContainer = LightSurfaceColor,
    surfaceContainerHigh = LightSurfaceColor,
    onSurface = LightTextColor,
    onSurfaceVariant = LightTextColor.copy(alpha = 0.7f),
    outline = LightTextColor.copy(alpha = 0.4f),
    outlineVariant = LightTextColor.copy(alpha = 0.2f),
    error = LightError,
    onError = LightOnError
)

private val BlackColorScheme = darkColorScheme(
    primary = BlackPrimaryColor,
    onPrimary = BlackBg,
    primaryContainer = BlackPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = BlackPrimaryColor,
    secondary = BlackPrimaryColor,
    onSecondary = BlackBg,
    secondaryContainer = BlackPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = BlackPrimaryColor,
    tertiary = BlackAccentColor,
    onTertiary = BlackBg,
    tertiaryContainer = BlackAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = BlackTextColor,
    background = BlackBg,
    onBackground = BlackTextColor,
    surface = BlackSurfaceColor,
    surfaceContainerLow = BlackSurfaceColor,
    surfaceContainer = BlackSurfaceColor,
    surfaceContainerHigh = BlackSurfaceColor,
    onSurface = BlackTextColor,
    onSurfaceVariant = BlackTextColor.copy(alpha = 0.7f),
    outline = BlackTextColor.copy(alpha = 0.4f),
    outlineVariant = BlackTextColor.copy(alpha = 0.2f),
    error = DarkError,
    onError = DarkOnError
)

private val ForestColorScheme = darkColorScheme(
    primary = ForestPrimaryColor,
    onPrimary = ForestBg,
    primaryContainer = ForestPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = ForestPrimaryColor,
    secondary = ForestPrimaryColor,
    onSecondary = ForestBg,
    secondaryContainer = ForestPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = ForestPrimaryColor,
    tertiary = ForestAccentColor,
    onTertiary = ForestBg,
    tertiaryContainer = ForestAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = ForestTextColor,
    background = ForestBg,
    onBackground = ForestTextColor,
    surface = ForestSurfaceColor,
    surfaceContainerLow = ForestSurfaceColor,
    surfaceContainer = ForestSurfaceColor,
    surfaceContainerHigh = ForestSurfaceColor,
    onSurface = ForestTextColor,
    onSurfaceVariant = ForestTextColor.copy(alpha = 0.7f),
    outline = ForestTextColor.copy(alpha = 0.4f),
    outlineVariant = ForestTextColor.copy(alpha = 0.2f),
    error = DarkError,
    onError = DarkOnError
)

private val OceanColorScheme = lightColorScheme(
    primary = OceanPrimaryColor,
    onPrimary = Color.White,
    primaryContainer = OceanPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = OceanPrimaryColor,
    secondary = OceanPrimaryColor,
    onSecondary = Color.White,
    secondaryContainer = OceanPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = OceanPrimaryColor,
    tertiary = OceanAccentColor,
    onTertiary = Color.White,
    tertiaryContainer = OceanAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = OceanTextColor,
    background = OceanBg,
    onBackground = OceanTextColor,
    surface = OceanSurfaceColor,
    surfaceContainerLow = OceanSurfaceColor,
    surfaceContainer = OceanSurfaceColor,
    surfaceContainerHigh = OceanSurfaceColor,
    onSurface = OceanTextColor,
    onSurfaceVariant = OceanTextColor.copy(alpha = 0.7f),
    outline = OceanTextColor.copy(alpha = 0.4f),
    outlineVariant = OceanTextColor.copy(alpha = 0.2f),
    error = LightError,
    onError = LightOnError
)

private val LavenderColorScheme = lightColorScheme(
    primary = LavenderPrimaryColor,
    onPrimary = Color.White,
    primaryContainer = LavenderPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = LavenderPrimaryColor,
    secondary = LavenderPrimaryColor,
    onSecondary = Color.White,
    secondaryContainer = LavenderPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = LavenderPrimaryColor,
    tertiary = LavenderAccentColor,
    onTertiary = Color.White,
    tertiaryContainer = LavenderAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = LavenderTextColor,
    background = LavenderBg,
    onBackground = LavenderTextColor,
    surface = LavenderSurfaceColor,
    surfaceContainerLow = LavenderSurfaceColor,
    surfaceContainer = LavenderSurfaceColor,
    surfaceContainerHigh = LavenderSurfaceColor,
    onSurface = LavenderTextColor,
    onSurfaceVariant = LavenderTextColor.copy(alpha = 0.7f),
    outline = LavenderTextColor.copy(alpha = 0.4f),
    outlineVariant = LavenderTextColor.copy(alpha = 0.2f),
    error = LightError,
    onError = LightOnError
)

private val RoseColorScheme = lightColorScheme(
    primary = RosePrimaryColor,
    onPrimary = Color.White,
    primaryContainer = RosePrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = RosePrimaryColor,
    secondary = RosePrimaryColor,
    onSecondary = Color.White,
    secondaryContainer = RosePrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = RosePrimaryColor,
    tertiary = RoseAccentColor,
    onTertiary = Color.White,
    tertiaryContainer = RoseAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = RoseTextColor,
    background = RoseBg,
    onBackground = RoseTextColor,
    surface = RoseSurfaceColor,
    surfaceContainerLow = RoseSurfaceColor,
    surfaceContainer = RoseSurfaceColor,
    surfaceContainerHigh = RoseSurfaceColor,
    onSurface = RoseTextColor,
    onSurfaceVariant = RoseTextColor.copy(alpha = 0.7f),
    outline = RoseTextColor.copy(alpha = 0.4f),
    outlineVariant = RoseTextColor.copy(alpha = 0.2f),
    error = LightError,
    onError = LightOnError
)

private val SandColorScheme = lightColorScheme(
    primary = SandPrimaryColor,
    onPrimary = Color.White,
    primaryContainer = SandPrimaryColor.copy(alpha = 0.2f),
    onPrimaryContainer = SandPrimaryColor,
    secondary = SandPrimaryColor,
    onSecondary = Color.White,
    secondaryContainer = SandPrimaryColor.copy(alpha = 0.1f),
    onSecondaryContainer = SandPrimaryColor,
    tertiary = SandAccentColor,
    onTertiary = Color.White,
    tertiaryContainer = SandAccentColor.copy(alpha = 0.2f),
    onTertiaryContainer = SandTextColor,
    background = SandBg,
    onBackground = SandTextColor,
    surface = SandSurfaceColor,
    surfaceContainerLow = SandSurfaceColor,
    surfaceContainer = SandSurfaceColor,
    surfaceContainerHigh = SandSurfaceColor,
    onSurface = SandTextColor,
    onSurfaceVariant = SandTextColor.copy(alpha = 0.7f),
    outline = SandTextColor.copy(alpha = 0.4f),
    outlineVariant = SandTextColor.copy(alpha = 0.2f),
    error = LightError,
    onError = LightOnError
)

@Composable
fun MyJournalTheme(
    themeMode: AppThemeMode = AppThemeMode.LIGHT,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val colorScheme = when (themeMode) {
        AppThemeMode.LIGHT -> LightColorScheme
        AppThemeMode.BLACK -> BlackColorScheme
        AppThemeMode.FOREST -> ForestColorScheme
        AppThemeMode.OCEAN -> OceanColorScheme
        AppThemeMode.LAVENDER -> LavenderColorScheme
        AppThemeMode.ROSE -> RoseColorScheme
        AppThemeMode.SAND -> SandColorScheme
        AppThemeMode.SYSTEM -> if (systemDark) ForestColorScheme else LightColorScheme
        AppThemeMode.DARK -> BlackColorScheme
    }

    val isDarkTheme = when (themeMode) {
        AppThemeMode.BLACK, AppThemeMode.FOREST, AppThemeMode.DARK -> true
        AppThemeMode.SYSTEM -> systemDark
        else -> false
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                @Suppress("DEPRECATION")
                window.statusBarColor = colorScheme.surface.toArgb()
                @Suppress("DEPRECATION")
                window.navigationBarColor = colorScheme.surface.toArgb()
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !isDarkTheme
                controller.isAppearanceLightNavigationBars = !isDarkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
