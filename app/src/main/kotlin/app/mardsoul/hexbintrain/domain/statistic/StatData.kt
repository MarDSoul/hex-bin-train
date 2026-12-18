package app.mardsoul.hexbintrain.domain.statistic

import app.mardsoul.hexbintrain.domain.model.GameLevel

data class StatData(
    val compact: Map<GameLevel, List<DailyStat>>,
    val expanded: Map<GameLevel, List<DailyStat>>
)
