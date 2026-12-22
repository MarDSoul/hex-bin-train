package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.progress.LevelProgress
import app.mardsoul.hexbintrain.domain.progress.LevelProgressProvider
import app.mardsoul.hexbintrain.domain.settings.ThemeRepo
import app.mardsoul.hexbintrain.domain.statistic.DailyStatManager
import app.mardsoul.hexbintrain.domain.statistic.StatRepo
import app.mardsoul.hexbintrain.domain.utils.getCurLocalDate
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate
import javax.inject.Inject
import javax.inject.Provider

@ViewModelScoped
class EntireUseCase @Inject constructor(
    levelProgressProvider: LevelProgressProvider,
    private val gameProgressRepo: GameProgressRepo,
    private val statRepo: StatRepo,
    private val themeRepo: ThemeRepo,
    private val dailyStatManager: Provider<DailyStatManager>
) {
    val levelProgress: StateFlow<LevelProgress> = levelProgressProvider.progress

    suspend fun rolloverStat() {
        dailyStatManager.get().rolloverIfNeeded()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private val statRoomFlow = levelProgress
        .distinctUntilChangedBy { it.curLevel }
        .flatMapLatest { levelProgress ->
            val curLevel = levelProgress.curLevel
            statRepo.statByLevel(curLevel).map { dailyStats ->
                dailyStats.associate {
                    it.date to curLevel.gamePace.secondsOnTask - it.score / it.attempts.toFloat()
                }
            }
        }

    val stat: Flow<List<Pair<LocalDate, Float>>> = combine(
        gameProgressRepo.dailyScore,
        statRoomFlow
    ) { dailyScore, stat ->
        stat
            .toMutableMap()
            .apply {
                val curLevel = levelProgress.value.curLevel
                dailyScore.scoreByLevel[curLevel]?.let {
                    put(
                        getCurLocalDate(),
                        curLevel.gamePace.secondsOnTask - it.score / it.attempts.toFloat()
                    )
                }
            }
            .toSortedMap()
            .toList()
            .takeLast(MAX_STAT_VALUES)
    }

    suspend fun switchTheme() {
        themeRepo.switchTheme()
    }

    suspend fun clearData() {
        gameProgressRepo.clearAll()
        statRepo.clearStat()
    }

    companion object {
        private const val MAX_STAT_VALUES = 30
    }
}