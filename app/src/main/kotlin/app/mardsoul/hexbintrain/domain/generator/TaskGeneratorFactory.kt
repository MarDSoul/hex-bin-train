package app.mardsoul.hexbintrain.domain.generator

import app.mardsoul.hexbintrain.domain.GameLevel
import javax.inject.Inject

class TaskGeneratorFactory @Inject constructor() {
    fun create(level: GameLevel): TaskGenerator {
        return when (level) {
            GameLevel.LEVEL_1 -> Level1TaskGenerator()
        }
    }
}