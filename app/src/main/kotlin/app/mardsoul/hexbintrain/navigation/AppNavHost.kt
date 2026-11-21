package app.mardsoul.hexbintrain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import app.mardsoul.hexbintrain.presentation.screens.about.AboutScreen
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireScreen
import app.mardsoul.hexbintrain.presentation.screens.game.level.LevelScreen
import app.mardsoul.hexbintrain.presentation.screens.game.warmup.WarmUpScreen
import app.mardsoul.hexbintrain.presentation.screens.stat.StatisticScreen

@Composable
fun AppNavHost(
    closeApp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(EntireRoute)
    val navigator = remember(backStack) { Navigator(backStack) }

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<EntireRoute> { EntireScreen(navigator = navigator, closeApp = closeApp) }
            entry<WarmUpRoute> { WarmUpScreen() }
            entry<LevelRoute> { LevelScreen() }
            entry<StatisticRoute> { StatisticScreen() }
            entry<AboutRoute> { AboutScreen() }
        },
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier
    )
}