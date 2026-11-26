package app.mardsoul.hexbintrain.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext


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

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val rememberAppDimensions = remember { AppDimensions() }
    val rememberAppTypography = remember { AppTypography() }
    val rememberAppShapes = remember { AppShapes() }

    val configuration = LocalConfiguration.current
    val isLandscapeConf = configuration.screenWidthDp > configuration.screenHeightDp

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(
        LocalDimensions provides rememberAppDimensions,
        LocalTypography provides rememberAppTypography,
        LocalShapes provides rememberAppShapes,
        LocalIsLandscape provides isLandscapeConf
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = shapes,
            content = content
        )
    }
}