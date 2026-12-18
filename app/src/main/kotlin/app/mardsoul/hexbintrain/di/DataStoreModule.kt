package app.mardsoul.hexbintrain.di

import android.content.Context
import androidx.datastore.core.CorruptionException
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.Serializer
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import app.mardsoul.hexbintrain.DailyScoreProto
import app.mardsoul.hexbintrain.GameProgressProto
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.utils.getCurLocalDate
import com.google.protobuf.InvalidProtocolBufferException
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import java.io.InputStream
import java.io.OutputStream
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    private const val APP_DATA_STORE = "app.preferences_pb"
    private const val GAME_PROGRESS_DATA_STORE = "game-progress.pb"

    @Provides
    @Singleton
    fun providePrefDataStore(
        @ApplicationContext context: Context,
        @AppIoScope scope: CoroutineScope
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
            migrations = listOf(),
            scope = scope,
            produceFile = { context.dataStoreFile(APP_DATA_STORE) }
        )
    }

    @Provides
    fun provideSerializer(): Serializer<GameProgressProto> {
        return object : Serializer<GameProgressProto> {
            override val defaultValue: GameProgressProto =
                GameProgressProto.newBuilder()
                    .setCurrentLevel(GameLevel.LEVEL_1.name)
                    .setDailyScore(
                        DailyScoreProto.newBuilder()
                            .setDate(getCurLocalDate().toEpochDays())
                            .build()
                    )
                    .build()

            override suspend fun readFrom(input: InputStream): GameProgressProto {
                try {
                    return GameProgressProto.parseFrom(input)
                } catch (exception: InvalidProtocolBufferException) {
                    throw CorruptionException("Cannot read proto", exception)
                }
            }

            override suspend fun writeTo(t: GameProgressProto, output: OutputStream) {
                t.writeTo(output)
            }
        }
    }

    @Provides
    @Singleton
    fun provideGameProgressDataStore(
        serializer: Serializer<GameProgressProto>,
        @ApplicationContext context: Context,
        @AppIoScope scope: CoroutineScope
    ): DataStore<GameProgressProto> {
        return DataStoreFactory.create(
            serializer = serializer,
            corruptionHandler = ReplaceFileCorruptionHandler { serializer.defaultValue },
            scope = scope,
            produceFile = { context.dataStoreFile(GAME_PROGRESS_DATA_STORE) }
        )
    }
}