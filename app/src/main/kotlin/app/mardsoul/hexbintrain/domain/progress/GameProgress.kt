package app.mardsoul.hexbintrain.domain.progress

import app.mardsoul.hexbintrain.domain.model.GameLevel

data class GameProgress(
    val currentLevel: GameLevel,
    val totalScoreByLevel: Map<GameLevel, Int>
)