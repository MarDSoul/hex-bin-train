package app.mardsoul.hexbintrain.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
) {
    val backStack = rememberNavBackStack(EntireRoute)
    val navigator = remember(backStack) { Navigator(backStack) }

    val paddingValues = PaddingValues(
        start = appDimensions.dp_12,
        end = appDimensions.dp_12,
        bottom = appDimensions.dp_12
    )

    val screenModifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)

    NavDisplay(
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        backStack = backStack,
        entryProvider = entryProvider {
            entry<EntireRoute> { EntireScreen(navigator, screenModifier) }
            entry<WarmUpRoute> { WarmUpScreen() }
            entry<LevelRoute> { LevelScreen() }
            entry<AboutRoute> { AboutScreen(screenModifier) }
            entry<StatRoute> { StatScreen(screenModifier) }
        },
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier
    )
}