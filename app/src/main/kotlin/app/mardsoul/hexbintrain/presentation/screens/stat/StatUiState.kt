package app.mardsoul.hexbintrain.presentation.screens.stat

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import kotlinx.datetime.LocalDate

@Stable
data class StatUiState(
    val portraitStat: Map<Level, List<Daily>> = emptyMap(),
    val landscapeStat: Map<Level, List<Daily>> = emptyMap()
) {
    @Stable
    data class Level(
        @StringRes val levelName: Int,
        val secondsOnTask: Int
    )

    @Stable
    data class Daily(
        val date: LocalDate,
        val avgAnswerTime: Float
    )
}
