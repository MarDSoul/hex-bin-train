package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.utils.getNameRes
import kotlinx.datetime.LocalDate

@Stable
data class EntireUiState(
    @StringRes val levelName: Int = GameLevel.LEVEL_1.getNameRes(),
    val curScore: Int = 0,
    val scoreNextLevel: Int = 1000,
    val stat: List<Pair<LocalDate, Float>> = emptyList(),
    val secondsOnTask: Int = 10
)