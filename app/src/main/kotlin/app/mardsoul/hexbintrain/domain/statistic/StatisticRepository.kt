package app.mardsoul.hexbintrain.domain.statistic

import app.mardsoul.hexbintrain.domain.GameLevel

interface StatisticRepository {
    suspend fun getStatByLevel(level: GameLevel): List<DailyStat> //TODO: think about using flow
    suspend fun getAllStat(): Map<GameLevel, List<DailyStat>>
    suspend fun saveStat(statistics: Map<GameLevel, List<DailyStat>>)
    suspend fun clearStat()
}