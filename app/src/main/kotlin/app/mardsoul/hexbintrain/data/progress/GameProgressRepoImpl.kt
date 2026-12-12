package app.mardsoul.hexbintrain.data.progress

import androidx.datastore.core.DataStore
import androidx.datastore.core.Serializer
import app.mardsoul.hexbintrain.DailyScoreEntryProto
import app.mardsoul.hexbintrain.DailyScoreProto
import app.mardsoul.hexbintrain.GameProgressProto
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.progress.DailyScore
import app.mardsoul.hexbintrain.domain.progress.GameProgress
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.progress.LevelDailyScore
import app.mardsoul.hexbintrain.domain.utils.getCurLocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate
import javax.inject.Inject

class GameProgressRepoImpl @Inject constructor(
    private val dataStore: DataStore<GameProgressProto>,
    private val serializer: Serializer<GameProgressProto>
) : GameProgressRepo {
    override val gameProgress: Flow<GameProgress> =
        dataStore.data
            .map {
                val totalScoreByLevel = it.totalScoreMap
                    .mapKeys { (key, _) -> key.toGameLevel() }
                GameProgress(
                    currentLevel = it.currentLevel.toGameLevel(),
                    totalScoreByLevel = totalScoreByLevel
                )
            }
    override val dailyScore: Flow<DailyScore> =
        dataStore.data
            .map {
                val dailyScoreProto = it.dailyScore
                val scoreByLevel = dailyScoreProto.scoreByLevelMap
                    .mapKeys { (key, _) -> key.toGameLevel() }
                    .mapValues { (_, value) ->
                        LevelDailyScore(
                            attempts = value.attempts,
                            score = value.score
                        )
                    }
                DailyScore(
                    date = LocalDate.fromEpochDays(dailyScoreProto.date),
                    scoreByLevel = scoreByLevel
                )
            }

    override suspend fun setLevel(level: GameLevel) {
        dataStore.updateData { curProto ->
            curProto.toBuilder()
                .setCurrentLevel(level.name)
                .build()
        }
    }

    override suspend fun addScore(score: Int) {
        dataStore.updateData { curProto ->
            val levelStr = curProto.currentLevel
            val totalScore = curProto.totalScoreMap[levelStr] ?: 0

            val dailyScoreEntryBuilder =
                curProto.dailyScore.scoreByLevelMap[levelStr]?.toBuilder()
                    ?: DailyScoreEntryProto.newBuilder()
                        .setScore(0)
                        .setAttempts(0)
            dailyScoreEntryBuilder
                .setScore(dailyScoreEntryBuilder.score + score)
                .setAttempts(dailyScoreEntryBuilder.attempts + 1)

            val dailyScoreBuilder = curProto.dailyScore.toBuilder()
            dailyScoreBuilder
                .putScoreByLevel(levelStr, dailyScoreEntryBuilder.build())

            curProto.toBuilder()
                .putTotalScore(levelStr, totalScore + score)
                .setDailyScore(dailyScoreBuilder)
                .build()
        }
    }

    override suspend fun clearDailyStat() {
        dataStore.updateData { curData ->
            curData.toBuilder()
                .setDailyScore(
                    DailyScoreProto.newBuilder()
                        .setDate(getCurLocalDate().toEpochDays())
                )
                .build()
        }
    }

    override suspend fun clearAll() {
        dataStore.updateData { serializer.defaultValue }
    }

    private fun String.toGameLevel(): GameLevel {
        return GameLevel.entries.find { it.name == this } ?: GameLevel.LEVEL_1
    }
}