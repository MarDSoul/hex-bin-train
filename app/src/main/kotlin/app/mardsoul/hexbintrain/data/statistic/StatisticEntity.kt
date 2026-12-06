package app.mardsoul.hexbintrain.data.statistic

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import app.mardsoul.hexbintrain.domain.GameLevel

@Entity(
    tableName = "statistic",
    primaryKeys = ["date", "level"]
)
data class StatisticEntity(
    val level: GameLevel,
    val date: Long,
    @ColumnInfo(name = "total_tasks") val totalTasks: Int,
    val score: Int
)