package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.GameLevel
import java.time.LocalDate

data class GameProgress(
    val currentLevel: GameLevel,
    val dailyScore: DailyScore,
    val totalScoreByLevel: Map<GameLevel, Int>
)

data class DailyScore(
    val date: LocalDate,
    val scoreByLevel: Map<GameLevel, Int>
)
