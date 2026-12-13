package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.EntireUseCase
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.utils.getNameRes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EntireViewModel @Inject constructor(
    private val entireUseCase: EntireUseCase
) : ViewModel() {

    val entireUiState = combine(
        entireUseCase.levelProgress,
        entireUseCase.stat
    ) { levelProgress, stat ->
        EntireUiState(
            levelName = levelProgress.curLevel.getNameRes(),
            curScore = levelProgress.curScore,
            scoreNextLevel = levelProgress.curLevel.scoreNextLevel,
            stat = stat,
            secondsOnTask = levelProgress.curLevel.secondsOnTask.toInt()
        )
    }
        .stateIn(
            scope = viewModelScope,
            //TODO: profile Room upstream re-subscription cost
            // consider increasing stopTimeoutMills to 5 min or maybe Eagerly
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EntireUiState( //TODO: move to default constructor
                levelName = GameLevel.LEVEL_1.getNameRes(),
                curScore = 0,
                scoreNextLevel = 0,
                stat = emptyMap(),
                secondsOnTask = 0
            )
        )

    fun switchTheme() {
        viewModelScope.launch {
            entireUseCase.switchTheme()
        }
    }
}