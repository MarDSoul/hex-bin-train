package app.mardsoul.hexbintrain.domain.statistic

import java.time.LocalDate

data class DailyStat( //TODO: think about model
    val date: LocalDate,
    val totalTasks: Int,
    val score: Int
)
