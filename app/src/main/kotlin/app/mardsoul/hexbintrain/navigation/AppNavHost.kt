package app.mardsoul.hexbintrain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import app.mardsoul.hexbintrain.presentation.screens.about.AboutScreen
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireScreen
import app.mardsoul.hexbintrain.presentation.screens.game.level.LevelScreen
import app.mardsoul.hexbintrain.presentation.screens.game.warmup.WarmUpScreen
import app.mardsoul.hexbintrain.presentation.screens.stat.StatScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
) {
    val backStack = rememberNavBackStack(EntireRoute)
    val navigator = remember(backStack) { Navigator(backStack) }

    NavDisplay(
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        backStack = backStack,
        entryProvider = entryProvider {
            entry<EntireRoute> { EntireScreen(navigator) }
            entry<WarmUpRoute> { WarmUpScreen() }
            entry<LevelRoute> { LevelScreen() }
            entry<AboutRoute> { AboutScreen() }
            entry<StatRoute> { StatScreen() }
        },
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier
    )
}