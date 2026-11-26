package app.mardsoul.hexbintrain.domain.generator

import app.mardsoul.hexbintrain.domain.TrainLevel
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class TaskGeneratorFactory @Inject constructor() {
    fun create(level: TrainLevel): TaskGenerator {
        return when (level) {
            TrainLevel.LEVEL_1 -> Level1TaskGenerator()
        }
    }
}