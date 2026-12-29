package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.model.GameLevel
import javax.inject.Inject

class TaskGeneratorFactory @Inject constructor() {
    fun create(level: GameLevel): TaskGenerator {
        return when (level) {
            GameLevel.LEVEL_1 -> Level1TaskGenerator()
            GameLevel.LEVEL_2 -> Level2TaskGenerator()
            GameLevel.LEVEL_3 -> Level3TaskGenerator()
            GameLevel.LEVEL_4 -> Level4TaskGenerator()
        }
    }
}