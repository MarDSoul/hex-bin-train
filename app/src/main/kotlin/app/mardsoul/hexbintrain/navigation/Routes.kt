package app.mardsoul.hexbintrain.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object EntireRoute : NavKey

@Serializable
data object WarmUpRoute : NavKey

@Serializable
data object LevelRoute : NavKey

@Suppress("Unused") //TODO: remove after screen realisation
@Serializable
data object StatisticRoute : NavKey

@Serializable
data object AboutRoute : NavKey