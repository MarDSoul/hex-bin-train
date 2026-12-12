package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.model.GameLevel
import kotlinx.datetime.LocalDate

data class DailyScore(
    val date: LocalDate,
    val scoreByLevel: Map<GameLevel, LevelDailyScore>
)

data class LevelDailyScore(
    val attempts: Int,
    val score: Int
)