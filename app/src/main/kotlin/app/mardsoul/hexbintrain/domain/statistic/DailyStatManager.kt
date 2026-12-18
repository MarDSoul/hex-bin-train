package app.mardsoul.hexbintrain.domain.statistic

import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.utils.getCurLocalDate
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class DailyStatManager @Inject constructor(
    private val gameProgressRepo: GameProgressRepo,
    private val statRepo: StatRepo,
) {
    suspend fun rolloverIfNeeded() {
        val dailyScore = gameProgressRepo.dailyScore.first()

        if (getCurLocalDate() == dailyScore.date) return

        val dailyStat = dailyScore.scoreByLevel
            .mapValues { (_, value) ->
                DailyStat(
                    date = dailyScore.date,
                    attempts = value.attempts,
                    score = value.score
                )
            }

        statRepo.saveStat(dailyStat)
        gameProgressRepo.clearDailyStat()
    }
}