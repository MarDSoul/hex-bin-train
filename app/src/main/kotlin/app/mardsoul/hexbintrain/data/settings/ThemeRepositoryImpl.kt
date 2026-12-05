package app.mardsoul.hexbintrain.data.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import app.mardsoul.hexbintrain.domain.settings.ThemeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ThemeRepositoryImpl @Inject constructor(
    val dataStore: DataStore<Preferences>
) : ThemeRepository {
    @Suppress("PrivatePropertyName")
    private val THEME_BOOL_KEY = booleanPreferencesKey("isDarkTheme")

    override val isDarkTheme: Flow<Boolean> =
        dataStore.data.map { preferences -> preferences[THEME_BOOL_KEY] ?: false }

    override suspend fun switchTheme() {
        dataStore.edit { preferences ->
            preferences[THEME_BOOL_KEY] = !(preferences[THEME_BOOL_KEY] ?: false)
        }
    }
}