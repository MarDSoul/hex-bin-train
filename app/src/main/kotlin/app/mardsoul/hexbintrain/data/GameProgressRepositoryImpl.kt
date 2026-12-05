package app.mardsoul.hexbintrain.data

import app.mardsoul.hexbintrain.domain.GameLevel
import app.mardsoul.hexbintrain.domain.progress.DailyScore
import app.mardsoul.hexbintrain.domain.progress.GameProgress
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.time.LocalDate
import javax.inject.Inject

class GameProgressRepositoryImpl @Inject constructor() : GameProgressRepository {
    override val gameProgress: Flow<GameProgress>
        get() = flow { //TODO: change receiving data from DataStore
            val value = GameProgress(
                currentLevel = GameLevel.LEVEL_1,
                dailyScore = DailyScore(
                    date = LocalDate.now(),
                    scoreByLevel = emptyMap()
                ),
                totalScoreByLevel = mapOf(GameLevel.LEVEL_1 to 300)
            )
            emit(value)
        }
}