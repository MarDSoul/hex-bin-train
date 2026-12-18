package app.mardsoul.hexbintrain.data.statistic

import androidx.room3.Entity
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import kotlinx.datetime.LocalDate

@Entity(
    tableName = "statistic",
    primaryKeys = ["date", "level"]
)
data class StatEntity(
    val level: GameLevel,
    val date: Long,
    val attempts: Int,
    val score: Int
) {
    fun toDailyStat(): DailyStat {
        return DailyStat(
            date = LocalDate.fromEpochDays(date),
            attempts = attempts,
            score = score
        )
    }
}