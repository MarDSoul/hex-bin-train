package app.mardsoul.hexbintrain.presentation.screens.level

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.LevelUseCase
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.utils.getDescRes
import app.mardsoul.hexbintrain.presentation.utils.getNameRes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LevelViewModel @Inject constructor(
    private val levelUseCase: LevelUseCase
) : ViewModel() {
    val levelUiState = levelUseCase.gameProgress
        .map { progress ->
            val levelList = GameLevel.entries.mapIndexed { index, level ->
                val isAvailable = index == 0 || run {
                    val prevLevel = GameLevel.entries[index - 1]
                    val prevScore = progress.totalScoreByLevel.getOrDefault(prevLevel, 0)
                    prevScore >= prevLevel.gamePace.scoreNextLevel
                }

                val curScore = progress.totalScoreByLevel.getOrDefault(level, 0)

                LevelUiState.Level(
                    name = level.getNameRes(),
                    desc = level.getDescRes(),
                    isSelected = level == progress.currentLevel,
                    isAvailable = isAvailable,
                    curScore = curScore,
                    scoreNextLevel = level.gamePace.scoreNextLevel
                )
            }

            LevelUiState(levelList)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = LevelUiState()
        )

    fun setLevel(index: Int) {
        viewModelScope.launch {
            val level = GameLevel.entries[index]
            levelUseCase.setLevel(level)
        }
    }
}