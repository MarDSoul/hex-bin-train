package app.mardsoul.hexbintrain.di

import app.mardsoul.hexbintrain.data.progress.GameProgressRepoImpl
import app.mardsoul.hexbintrain.data.settings.ThemeRepoImpl
import app.mardsoul.hexbintrain.data.statistic.StatRepoImpl
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.settings.ThemeRepo
import app.mardsoul.hexbintrain.domain.statistic.StatRepo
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
    abstract fun bindThemeRepo(impl: ThemeRepoImpl): ThemeRepo

    @Binds
    @Singleton
    abstract fun bindGameProgressRepo(impl: GameProgressRepoImpl): GameProgressRepo

    @Binds
    @Singleton
    abstract fun bindStatisticRepo(impl: StatRepoImpl): StatRepo
}