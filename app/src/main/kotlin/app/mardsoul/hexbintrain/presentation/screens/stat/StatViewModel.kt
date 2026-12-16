package app.mardsoul.hexbintrain.presentation.screens.stat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.StatUseCase
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.presentation.utils.getNameRes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatViewModel @Inject constructor(
    statUseCase: StatUseCase,
) : ViewModel() {

    val statUiState: StateFlow<StatUiState>
        field = MutableStateFlow(StatUiState())

    init {
        viewModelScope.launch {
            val stat = statUseCase.getStatData()
            Log.d("StatViewModel:init", "stat compact from UseCase: ${stat.compact.toString()}")
            val portraitStat = stat.compact
                .mapKeys { (key, _) -> key.toLevel() }
                .mapValues { (key, value) -> value.mapToDailyList(key.secondsOnTask) }
            val landscapeStat = stat.expanded
                .mapKeys { (key, _) -> key.toLevel() }
                .mapValues { (key, value) -> value.mapToDailyList(key.secondsOnTask) }
            Log.d("StatViewModel:init", "stat portrait after mapping: $portraitStat")

            statUiState.value = StatUiState(
                portraitStat = portraitStat,
                landscapeStat = landscapeStat
            )
        }
    }

    private fun GameLevel.toLevel(): StatUiState.Level {
        return StatUiState.Level(
            levelName = getNameRes(),
            secondsOnTask = secondsOnTask.toInt()
        )
    }

    private fun List<DailyStat>.mapToDailyList(secondsOnTask: Int): List<StatUiState.Daily> {
        return map {
            StatUiState.Daily(
                date = it.date,
                avgAnswerTime = secondsOnTask - it.score / it.attempts.toFloat()
            )
        }
    }
}