package app.mardsoul.hexbintrain.data.statistic

import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StatRepoImpl @Inject constructor(
    private val statDao: StatDao
) : StatRepo {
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
            StatEntity(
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