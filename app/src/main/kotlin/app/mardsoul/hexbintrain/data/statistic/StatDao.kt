package app.mardsoul.hexbintrain.data.statistic

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import app.mardsoul.hexbintrain.domain.GameLevel
import kotlinx.coroutines.flow.Flow

@Dao
interface StatDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertList(statistics: List<StatisticEntity>)

    @Query("SELECT * FROM statistic")
    suspend fun loadAll(): List<StatisticEntity>

    @Query("SELECT * FROM statistic WHERE level = :level")
    fun loadByLevel(level: GameLevel): Flow<List<StatisticEntity>>

    @Query("DELETE FROM statistic")
    suspend fun deleteAll()
}