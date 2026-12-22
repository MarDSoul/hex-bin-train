package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.EntireUseCase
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

    init {
        viewModelScope.launch { entireUseCase.rolloverStat() }
    }

    val entireUiState = combine(
        entireUseCase.levelProgress,
        entireUseCase.stat
    ) { levelProgress, stat ->
        EntireUiState(
            gameCard = EntireUiState.GameCard(
                levelName = levelProgress.curLevel.getNameRes(),
                curScore = levelProgress.curScore,
                scoreNextLevel = levelProgress.curLevel.gamePace.scoreNextLevel,
                secondsOnTask = levelProgress.curLevel.gamePace.secondsOnTask
            ),
            statCard = EntireUiState.StatCard(
                stat = stat,
                secondsOnTask = levelProgress.curLevel.gamePace.secondsOnTask
            ),
        )
    }
        .stateIn(
            scope = viewModelScope,
            //TODO: profile Room upstream re-subscription cost
            // consider increasing stopTimeoutMills to 5 min or maybe Eagerly
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EntireUiState()
        )

    fun switchTheme() {
        viewModelScope.launch { entireUseCase.switchTheme() }
    }

    fun clearData() {
        viewModelScope.launch { entireUseCase.clearData() }
    }
}