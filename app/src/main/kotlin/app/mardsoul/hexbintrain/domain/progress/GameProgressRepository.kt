package app.mardsoul.hexbintrain.domain.progress

import kotlinx.coroutines.flow.Flow

interface GameProgressRepository {
    val gameProgress: Flow<GameProgress>
}