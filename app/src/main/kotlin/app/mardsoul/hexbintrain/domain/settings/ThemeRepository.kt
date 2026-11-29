package app.mardsoul.hexbintrain.domain.settings

import kotlinx.coroutines.flow.Flow

interface ThemeRepository {
    val isDarkTheme: Flow<Boolean>
    suspend fun switchTheme()
}