package app.mardsoul.hexbintrain.data.statistic

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(entities = [StatisticEntity::class], version = 1)
abstract class StatDatabase : RoomDatabase() {
    abstract fun statDao(): StatDao
}