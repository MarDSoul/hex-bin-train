package app.mardsoul.hexbintrain.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ScopeModule {
    @AppMainScope
    @Provides
    @Singleton
    fun provideAppMainScope(@MainDispatcher dispatcher: CoroutineDispatcher): CoroutineScope {
        return CoroutineScope(SupervisorJob() + dispatcher)
    }

    @AppIoScope
    @Provides
    @Singleton
    fun provideAppIoScope(@IoDispatcher dispatcher: CoroutineDispatcher): CoroutineScope {
        return CoroutineScope(SupervisorJob() + dispatcher)
    }

    @AppDefaultScope
    @Provides
    @Singleton
    fun provideAppDefaultScope(@DefaultDispatcher dispatcher: CoroutineDispatcher): CoroutineScope {
        return CoroutineScope(SupervisorJob() + dispatcher)
    }
}

@Retention(AnnotationRetention.RUNTIME)
@Qualifier
annotation class AppMainScope

@Retention(AnnotationRetention.RUNTIME)
@Qualifier
annotation class AppIoScope

@Retention(AnnotationRetention.RUNTIME)
@Qualifier
annotation class AppDefaultScope