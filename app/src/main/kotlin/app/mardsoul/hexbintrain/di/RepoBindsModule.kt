package app.mardsoul.hexbintrain.di

import app.mardsoul.hexbintrain.data.GameProgressRepositoryImpl
import app.mardsoul.hexbintrain.data.StatisticRepositoryImpl
import app.mardsoul.hexbintrain.data.settings.ThemeRepositoryImpl
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepository
import app.mardsoul.hexbintrain.domain.settings.ThemeRepository
import app.mardsoul.hexbintrain.domain.statistic.StatisticRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Suppress("Unused")
@Module
@InstallIn(SingletonComponent::class)
abstract class RepoBindsModule {
    @Binds
    @Singleton
    abstract fun bindThemeRepository(impl: ThemeRepositoryImpl): ThemeRepository

    @Binds
    @Singleton
    abstract fun bindGameProgressRepository(impl: GameProgressRepositoryImpl): GameProgressRepository

    @Binds
    @Singleton
    abstract fun bindStatisticRepository(impl: StatisticRepositoryImpl): StatisticRepository
}