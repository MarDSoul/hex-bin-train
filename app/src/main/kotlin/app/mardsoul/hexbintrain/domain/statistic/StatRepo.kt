package app.mardsoul.hexbintrain.domain.statistic

import app.mardsoul.hexbintrain.domain.model.GameLevel
import kotlinx.coroutines.flow.Flow

interface StatRepo {
    fun statByLevel(level: GameLevel): Flow<List<DailyStat>>
    suspend fun getAllStat(): Map<GameLevel, List<DailyStat>>

    /**
     * Idempotent operation
     */
    suspend fun saveStat(statistics: Map<GameLevel, DailyStat>)
    suspend fun clearStat()
}