package app.mardsoul.hexbintrain

import android.annotation.SuppressLint
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import app.mardsoul.hexbintrain.presentation.theme.AppDimensions
import app.mardsoul.hexbintrain.presentation.theme.AppShapes
import app.mardsoul.hexbintrain.presentation.theme.AppTypography
import app.mardsoul.hexbintrain.presentation.theme.DarkColorScheme
import app.mardsoul.hexbintrain.presentation.theme.LightColorScheme
import app.mardsoul.hexbintrain.presentation.theme.Typography
import app.mardsoul.hexbintrain.presentation.theme.shapes

private val LocalDimensions = staticCompositionLocalOf { AppDimensions() }
private val LocalTypography = staticCompositionLocalOf { AppTypography() }
private val LocalShapes = staticCompositionLocalOf { AppShapes() }
private val LocalIsLandscape = compositionLocalOf { false }
private val LocalIsDarkTheme = compositionLocalOf { false }

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun PreviewTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val rememberAppDimensions = remember { AppDimensions() }
    val rememberAppTypography = remember { AppTypography() }
    val rememberAppShapes = remember { AppShapes() }

    val configuration = LocalConfiguration.current
    val isLandscapeConf = configuration.screenWidthDp > configuration.screenHeightDp

    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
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
