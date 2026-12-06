package app.mardsoul.hexbintrain.data

import app.mardsoul.hexbintrain.data.statistic.StatDao
import app.mardsoul.hexbintrain.data.statistic.StatisticEntity
import app.mardsoul.hexbintrain.domain.GameLevel
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatisticRepository
import javax.inject.Inject

class StatisticRepositoryImpl @Inject constructor(
    private val statDao: StatDao
) : StatisticRepository {
    override suspend fun getStatByLevel(level: GameLevel): List<DailyStat> {
        //TODO: add realization
        return emptyList()
    }

    override suspend fun getAllStat(): Map<GameLevel, List<DailyStat>> {
        //TODO: add realization
        return emptyMap()
    }

    override suspend fun saveStat(statistics: Map<GameLevel, List<DailyStat>>) {
        val entitiesList = statistics.flatMap { mapEntry ->
            mapEntry.value.map {
                StatisticEntity(
                    level = mapEntry.key,
                    date = it.date.toEpochDay(),
                    totalTasks = it.totalTasks,
                    score = it.score
                )
            }
        }
        statDao.insertList(entitiesList)
    }

    override suspend fun clearStat() {
        statDao.deleteAll()
    }
}