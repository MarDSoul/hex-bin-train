package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class LevelUseCase @Inject constructor(
    private val gameProgressRepo: GameProgressRepo
) {
    val gameProgress = gameProgressRepo.gameProgress

    suspend fun setLevel(level: GameLevel) {
        gameProgressRepo.setLevel(level)
    }
}