package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.model.GameLevel

data class LevelProgress(
    val curLevel: GameLevel,
    val curScore: Int
)