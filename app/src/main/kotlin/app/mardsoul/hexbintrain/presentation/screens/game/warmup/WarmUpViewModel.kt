package app.mardsoul.hexbintrain.presentation.screens.game.warmup

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.AnswerChecker
import app.mardsoul.hexbintrain.domain.Task
import app.mardsoul.hexbintrain.domain.WarmUpTaskGenerator
import app.mardsoul.hexbintrain.presentation.screens.game.TaskDescIdProvider
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WarmUpViewModel @Inject constructor(
    val answerChecker: AnswerChecker,
    val taskGenerator: WarmUpTaskGenerator,
    val taskDescIdProvider: TaskDescIdProvider
) : ViewModel() {
    //TODO("consider extracting common logic from
    // WarmUpViewModel and LevelViewModel
    // after implementing subscription to global Level state")

    private val _eventChannel = Channel<UiEvent>()
    val eventChannel = _eventChannel.receiveAsFlow()
    private fun sendEvent(uiEvent: UiEvent) {
        viewModelScope.launch {
            _eventChannel.send(uiEvent)
        }
    }

    private var task: Task = taskGenerator.generateTask()

    private val _taskUiState =
        mutableStateOf(
            TaskUiState(
                description = taskDescIdProvider.getTaskDescription(task.taskType),
                task = task.expression,
                task.answerType
            )
        )
    val taskUiState: State<TaskUiState> = _taskUiState

    private val _userInputUiState =
        mutableStateOf(
            UserInputUiState(
                characters = CharArray(task.answer.length),
            )
        )
    val userInputUiState: State<UserInputUiState> = _userInputUiState

    fun onCharEntered(char: Char) {
        val state = userInputUiState.value
        val curPosition = state.currentPosition
        val characters = state.characters.copyOf()
        characters[state.currentPosition] = char
        val newPosition = if (curPosition < characters.lastIndex) curPosition + 1 else 0
        _userInputUiState.value = state.copy(
            characters = characters,
            currentPosition = newPosition
        )
    }

    fun onPositionSelected(position: Int) {
        val state = userInputUiState.value
        _userInputUiState.value = state.copy(
            currentPosition = position
        )
    }

    fun submitAnswer() {
        val isAnswerCorrect = answerChecker.checkAnswer(task, userInputUiState.value.characters)
        if (isAnswerCorrect) {
            sendEvent(UiEvent.CORRECT_ANSWER)
            newTask()
        } else {
            sendEvent(UiEvent.INCORRECT_ANSWER)
        }
    }

    fun newTask() {
        task = taskGenerator.generateTask()
        _taskUiState.value = taskUiState.value.copy(
            description = taskDescIdProvider.getTaskDescription(task.taskType),
            task = task.expression,
            keyboardType = task.answerType
        )
        _userInputUiState.value = UserInputUiState(
            characters = CharArray(task.answer.length)
        )
    }
}