package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.GameUseCase
import app.mardsoul.hexbintrain.domain.TaskType
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.presentation.screens.game.LevelProgressUiState
import app.mardsoul.hexbintrain.presentation.screens.game.TaskDescIdProvider
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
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
    private val taskDescIdProvider: TaskDescIdProvider,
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
                description = taskDescIdProvider.getTaskDescription(TaskType.BIN_TO_HEX),
                task = "0000 0000",
                keyboardType = ValueType.HEX
            )
        )

    val userInputUiState: State<UserInputUiState>
        field = mutableStateOf(UserInputUiState())
    val levelProgressUiState: State<LevelProgressUiState>
        field = mutableStateOf(LevelProgressUiState())

    init {
        viewModelScope.launch {
            gameUseCase.levelProgress
                .collect {
                    levelProgressUiState.value =
                        LevelProgressUiState(
                            progress = (it.curScore.toFloat() / it.curLevel.scoreNextLevel)
                                .coerceIn(0f..1f),
                            isLevelAvailable = it.curScore >= it.curLevel.scoreNextLevel
                        )
                }
        }
        viewModelScope.launch {
            gameUseCase.curTask
                .filterNotNull()
                .collect { task ->
                    taskUiState.value =
                        TaskUiState(
                            description = taskDescIdProvider.getTaskDescription(task.taskType),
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
}