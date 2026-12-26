package app.mardsoul.hexbintrain.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

class Navigator(
    private val backStack: NavBackStack<NavKey>
) {
    fun navigateToGame() {
        navigateToRoute(GameRoute)
    }

    fun navigateToAbout() {
        navigateToRoute(AboutRoute)
    }

    fun navigateToStat() {
        navigateToRoute(StatRoute)
    }

    fun navigateToLevel() {
        navigateToRoute(LevelRoute)
    }


    private fun navigateToRoute(navKey: NavKey) {
        if (backStack.last() != navKey) backStack.add(navKey)
    }
}