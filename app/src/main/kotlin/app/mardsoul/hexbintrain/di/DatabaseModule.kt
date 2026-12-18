package app.mardsoul.hexbintrain.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import app.mardsoul.hexbintrain.data.statistic.StatDao
import app.mardsoul.hexbintrain.data.statistic.StatDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    private const val STAT_DATABASE = "stat-database"

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): StatDatabase {
        return Room.databaseBuilder<StatDatabase>(context, STAT_DATABASE)
            .setDriver(AndroidSQLiteDriver())
            .build()
    }

    @Provides
    @Singleton
    fun provideStatDao(database: StatDatabase): StatDao = database.statDao()
}