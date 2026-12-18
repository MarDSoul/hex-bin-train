package app.mardsoul.hexbintrain.domain.statistic

import kotlinx.datetime.LocalDate

data class DailyStat(
    val date: LocalDate,
    val attempts: Int,
    val score: Int
)
