package app.mardsoul.hexbintrain.presentation.theme

import android.app.Activity
import android.os.Build
import android.view.Window
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat


private val LocalDimensions = staticCompositionLocalOf { AppDimensions() }
val appDimensions
    @Composable
    get() = LocalDimensions.current

private val LocalTypography = staticCompositionLocalOf { AppTypography() }
val appTypography
    @Composable
    get() = LocalTypography.current

private val LocalShapes = staticCompositionLocalOf { AppShapes() }
val appShapes
    @Composable
    get() = LocalShapes.current

private val LocalIsLandscape = compositionLocalOf { false }
val isLandscape
    @Composable
    get() = LocalIsLandscape.current

private val LocalIsDarkTheme = compositionLocalOf { false }
val isDarkTheme
    @Composable
    get() = LocalIsDarkTheme.current

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current

    val rememberAppDimensions = remember { AppDimensions() }
    val rememberAppTypography = remember { AppTypography() }
    val rememberAppShapes = remember { AppShapes() }

    val configuration = LocalConfiguration.current
    val isLandscapeConf = configuration.screenWidthDp > configuration.screenHeightDp

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    SideEffect {
        val window = (context as Activity).window

        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !darkTheme
            isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalDimensions provides rememberAppDimensions,
        LocalTypography provides rememberAppTypography,
        LocalShapes provides rememberAppShapes,
        LocalIsLandscape provides isLandscapeConf,
        LocalIsDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = shapes,
            content = content
        )
    }
}