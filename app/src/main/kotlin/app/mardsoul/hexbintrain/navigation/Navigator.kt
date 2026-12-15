package app.mardsoul.hexbintrain.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

class Navigator(
    private val backStack: NavBackStack<NavKey>
) {
    fun navigateToWarmUp() {
        navigateToRoute(WarmUpRoute)
    }

    fun navigateToLevel() {
        navigateToRoute(LevelRoute)
    }

    fun navigateToAbout() {
        navigateToRoute(AboutRoute)
    }

    fun navigateToStat() {
        navigateToRoute(StatRoute)
    }

    private fun navigateToRoute(navKey: NavKey) {
        if (backStack.last() != navKey) backStack.add(navKey)
    }
}