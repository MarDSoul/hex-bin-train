package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.utils.getNameRes
import kotlinx.datetime.LocalDate
import kotlin.math.roundToInt

@Stable
data class EntireUiState(
    val gameCard: GameCard = GameCard(),
    val statCard: StatCard = StatCard(),
) {
    @Stable
    data class GameCard(
        @StringRes val levelName: Int = GameLevel.LEVEL_1.getNameRes(),
        val curScore: Int = 0,
        val scoreNextLevel: Int = 1000,
        val secondsOnTask: Int = 10
    ) {
        val progress: Float
            get() = curScore / scoreNextLevel.toFloat()

        val progressText: String
            get() = "${(100 * progress).roundToInt()}%"
    }

    @Stable
    data class StatCard(
        val stat: List<Pair<LocalDate, Float>> = emptyList(),
        val secondsOnTask: Int = 10
    )
}