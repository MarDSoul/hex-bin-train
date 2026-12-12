package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.model.GameLevel
import kotlinx.coroutines.flow.Flow

interface GameProgressRepo {
    val gameProgress: Flow<GameProgress>
    val dailyScore: Flow<DailyScore>
    suspend fun setLevel(level: GameLevel)

    /**
     * Atomically updates total and daily scores
     */
    suspend fun addScore(score: Int)
    suspend fun clearDailyStat()
    suspend fun clearAll()
}