package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import kotlinx.datetime.LocalDate

@Stable
data class EntireUiState(
    @StringRes val levelName: Int,
    val curScore: Int,
    val scoreNextLevel: Int,
    val stat: Map<LocalDate, Float>,
    val secondsOnTask: Int
)