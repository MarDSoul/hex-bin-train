package app.mardsoul.hexbintrain.presentation.screens.game.level

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.GameLevel
import app.mardsoul.hexbintrain.domain.GameUseCase
import app.mardsoul.hexbintrain.domain.TaskType
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.presentation.screens.game.LevelProgressUiState
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import app.mardsoul.hexbintrain.presentation.screens.game.getDescRes
import app.mardsoul.hexbintrain.presentation.screens.game.getNameRes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LevelViewModel @Inject constructor(
    private val gameUseCase: GameUseCase
) : ViewModel() {
    //TODO: consider extracting common logic from
    // WarmUpViewModel and LevelViewModel
    // after implementing subscription to global Level state

    private val _eventChannel = Channel<UiEvent>()
    val eventChannel = _eventChannel.receiveAsFlow()
    private fun sendEvent(uiEvent: UiEvent) {
        _eventChannel.trySend(uiEvent)
    }

    val remainingTime = gameUseCase.remainingTime
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = 0
        )

    val taskUiState: State<TaskUiState>
        field = mutableStateOf(
            TaskUiState(
                description = TaskType.BIN_TO_HEX.getDescRes(),
                task = "0000 0000",
                keyboardType = ValueType.HEX
            )
        )

    val userInputUiState: State<UserInputUiState>
        field = mutableStateOf(UserInputUiState())
    val levelProgressUiState: State<LevelProgressUiState>
        field = mutableStateOf(
            LevelProgressUiState(
                levelName = GameLevel.LEVEL_1.getNameRes(),
                curScore = 0,
                scoreNextLevel = 10
            )
        )

    init {
        viewModelScope.launch {
            gameUseCase.levelProgress
                .collect {
                    levelProgressUiState.value =
                        LevelProgressUiState(
                            levelName = it.curLevel.getNameRes(),
                            curScore = it.curScore,
                            scoreNextLevel = it.curLevel.scoreNextLevel
                        )
                }
        }
        viewModelScope.launch {
            gameUseCase.curTask
                .filterNotNull()
                .collect { task ->
                    taskUiState.value =
                        TaskUiState(
                            description = task.taskType.getDescRes(),
                            task = task.expression,
                            keyboardType = task.answerType
                        )
                    userInputUiState.value =
                        UserInputUiState(
                            characters = CharArray(task.answer.length),
                        )
                }
        }
    }

    fun onCharEntered(char: Char) {
        val state = userInputUiState.value
        val curPosition = state.currentPosition
        val characters = state.characters.copyOf()
        characters[state.currentPosition] = char
        val newPosition = if (curPosition < characters.lastIndex) curPosition + 1 else 0
        userInputUiState.value = state.copy(
            characters = characters,
            currentPosition = newPosition
        )
    }

    fun onPositionSelected(position: Int) {
        val state = userInputUiState.value
        userInputUiState.value = state.copy(currentPosition = position)
    }

    fun submitAnswer() {
        viewModelScope.launch {
            val isCorrect = gameUseCase.submitAnswer(userInputUiState.value.characters)
            sendEvent(if (isCorrect) UiEvent.CORRECT_ANSWER else UiEvent.INCORRECT_ANSWER)
        }
    }

    fun skipTask() {
        viewModelScope.launch {
            gameUseCase.skipTask()
        }
    }

    @SuppressLint("EmptySuperCall")
    override fun onCleared() {
        Log.d("LevelViewModel", "onCleared")
        super.onCleared()
    }
}