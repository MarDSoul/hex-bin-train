package app.mardsoul.hexbintrain.domain.generator

import app.mardsoul.hexbintrain.domain.GameLevel
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class TaskGeneratorFactory @Inject constructor() {
    fun create(level: GameLevel): TaskGenerator {
        return when (level) {
            GameLevel.LEVEL_1 -> Level1TaskGenerator()
        }
    }
}