package app.mardsoul.hexbintrain.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import app.mardsoul.hexbintrain.domain.settings.ThemeRepository
import app.mardsoul.hexbintrain.presentation.screens.about.AboutScreen
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireScreen
import app.mardsoul.hexbintrain.presentation.screens.game.level.LevelScreen
import app.mardsoul.hexbintrain.presentation.screens.game.warmup.WarmUpScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    themeRepository: ThemeRepository //TODO: remove after add ViewModel to EntireScreen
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
            entry<EntireRoute> { EntireScreen(navigator, themeRepository) }
            entry<WarmUpRoute> { WarmUpScreen() }
            entry<LevelRoute> { LevelScreen() }
            entry<AboutRoute> { AboutScreen() }
        },
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier
    )
}