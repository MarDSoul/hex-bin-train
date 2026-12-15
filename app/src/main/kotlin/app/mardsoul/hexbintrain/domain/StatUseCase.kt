package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.di.DefaultDispatcher
import app.mardsoul.hexbintrain.di.IoDispatcher
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatData
import app.mardsoul.hexbintrain.domain.statistic.StatRepo
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import javax.inject.Inject

@ViewModelScoped
class StatUseCase @Inject constructor(
    private val gameProgressRepo: GameProgressRepo,
    private val statRepo: StatRepo,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    @DefaultDispatcher private val defaultDispatcher: CoroutineDispatcher
) {
    private suspend fun getRawData(): Map<GameLevel, List<DailyStat>> {
        return withContext(ioDispatcher) {
            val dailyScore = gameProgressRepo.dailyScore.first()
            val curDayStat = dailyScore.scoreByLevel
                .mapValues { (_, value) ->
                    DailyStat(
                        date = dailyScore.date,
                        attempts = value.attempts,
                        score = value.score
                    )
                }

            val stat = statRepo.getAllStat().toMutableMap()

            curDayStat.forEach { (level, dailyStat) ->
                stat[level] = stat[level].orEmpty() + dailyStat
            }

            stat
        }
    }

    /**
     * Return object with sorted maps by levels and inner data by dates
     */
    suspend fun getStatData(): StatData {
        val rawData = getRawData()
        return withContext(defaultDispatcher) {
            // TODO: think about moving sorting to data layer via SQL query
            val sortedRawData = rawData
                .toSortedMap()
                .mapValues { (_, value) -> value.sortedBy { it.date } }

            val compact = sortedRawData
                .mapValues { (_, value) ->
                    value.aggregate(COMPACT_POINTS)
                }

            val expanded = sortedRawData
                .mapValues { (_, value) ->
                    value.aggregate(EXPANDED_POINTS)
                }

            StatData(compact, expanded)
        }
    }

    private fun List<DailyStat>.aggregate(maxPoints: Int): List<DailyStat> {
        if (size <= maxPoints) return this

        val baseSize = size / maxPoints
        val reminder = size % maxPoints

        val aggregatedList = mutableListOf<DailyStat>()

        var numBaseSizeGroups = maxPoints - reminder
        var startIndex = 0

        repeat(maxPoints) {
            val chunk = if (numBaseSizeGroups > 0) baseSize else baseSize + 1
            val endIndex = startIndex + chunk

            val sub = subList(startIndex, endIndex)
            aggregatedList.add(
                DailyStat(
                    date = sub.last().date,
                    attempts = sub.sumOf { it.attempts },
                    score = sub.sumOf { it.score }
                )
            )
            startIndex = endIndex
            if (numBaseSizeGroups > 0) numBaseSizeGroups--
        }

        return aggregatedList
    }

    companion object {
        private const val COMPACT_POINTS = 30
        private const val EXPANDED_POINTS = 60
    }
}