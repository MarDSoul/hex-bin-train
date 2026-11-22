package app.mardsoul.hexbintrain.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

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
        LocalShapes provides rememberAppShapes
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = shapes,
            content = content
        )
    }
}