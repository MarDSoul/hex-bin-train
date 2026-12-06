package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.GameLevel
import java.time.LocalDate

data class GameProgress( //TODO: think about model
    val currentLevel: GameLevel,
    val dailyScore: DailyScore,
    val totalScoreByLevel: Map<GameLevel, Int>
)

data class DailyScore(
    val date: LocalDate, //TODO: change to kotlinx-datetime entity
    val scoreByLevel: Map<GameLevel, Int>
)
