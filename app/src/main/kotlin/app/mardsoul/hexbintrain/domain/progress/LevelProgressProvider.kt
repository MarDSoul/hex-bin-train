package app.mardsoul.hexbintrain.domain.progress

import android.util.Log
import app.mardsoul.hexbintrain.di.AppMainScope
import app.mardsoul.hexbintrain.domain.GameLevel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LevelProgressProvider @Inject constructor(
    gameProgressRepository: GameProgressRepository,
    @AppMainScope scope: CoroutineScope
) {
    val progress: StateFlow<LevelProgress> =
        gameProgressRepository.gameProgress
            .map {
                val curLevel = it.currentLevel
                LevelProgress(
                    curLevel = curLevel,
                    curScore = it.totalScoreByLevel[curLevel] ?: 0
                ).apply {
                    Log.d("LevelProgressRepository", this.toString())
                }
            }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = LevelProgress(GameLevel.LEVEL_1, 0)
            )
}