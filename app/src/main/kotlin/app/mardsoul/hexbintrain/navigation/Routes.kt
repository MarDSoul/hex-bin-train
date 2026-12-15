package app.mardsoul.hexbintrain.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object EntireRoute : NavKey

@Serializable
data object WarmUpRoute : NavKey

@Serializable
data object LevelRoute : NavKey

@Serializable
data object StatRoute : NavKey

@Serializable
data object AboutRoute : NavKey