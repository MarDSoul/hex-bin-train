package app.mardsoul.hexbintrain.domain.progress

import kotlinx.coroutines.flow.Flow

interface GameProgressRepository {
    val gameProgress: Flow<GameProgress>
    suspend fun addScore(score: Int)
    suspend fun clearDailyStat()
}