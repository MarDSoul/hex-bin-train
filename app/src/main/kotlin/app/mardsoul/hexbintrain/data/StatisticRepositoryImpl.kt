package app.mardsoul.hexbintrain.data

import app.mardsoul.hexbintrain.data.statistic.StatDao
import app.mardsoul.hexbintrain.data.statistic.StatisticEntity
import app.mardsoul.hexbintrain.domain.GameLevel
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatisticRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StatisticRepositoryImpl @Inject constructor(
    private val statDao: StatDao
) : StatisticRepository {
    override fun statByLevel(level: GameLevel): Flow<List<DailyStat>> {
        return statDao.loadByLevel(level)
            .map { list -> list.map { it.toDailyStat() } }
    }

    override suspend fun getAllStat(): Map<GameLevel, List<DailyStat>> {
        return statDao.loadAll()
            .groupBy { it.level }
            .mapValues { (_, value) -> value.map { it.toDailyStat() } }
    }

    override suspend fun saveStat(statistics: Map<GameLevel, DailyStat>) {
        val statEntityList = statistics.map { (key, value) ->
            StatisticEntity(
                level = key,
                date = value.date.toEpochDays(),
                attempts = value.attempts,
                score = value.score
            )
        }
        statDao.insertList(statEntityList)
    }

    override suspend fun clearStat() {
        statDao.deleteAll()
    }
}