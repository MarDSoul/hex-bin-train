package app.mardsoul.hexbintrain.presentation.screens.level

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import kotlin.math.roundToInt

@Stable
data class LevelUiState(
    val levelList: List<Level> = emptyList()
) {
    data class Level(
        @StringRes val name: Int,
        @StringRes val desc: Int,
        val isSelected: Boolean = false,
        val isAvailable: Boolean = false,
        val curScore: Int = 0,
        val scoreNextLevel: Int = 1024,
    ) {
        // Same logic as in EntireUiState.GameCard.
        // Kept separate because these are different entities representing different UI scenarios.
        val progress: Float
            get() = curScore / scoreNextLevel.toFloat()

        val progressText: String
            get() = "${(100 * progress).roundToInt()}%"
    }
}