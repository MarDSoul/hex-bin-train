package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.Task
import app.mardsoul.hexbintrain.domain.TrainLevel
import app.mardsoul.hexbintrain.domain.checker.AnswerChecker
import app.mardsoul.hexbintrain.domain.generator.TaskGenerator
import app.mardsoul.hexbintrain.domain.generator.TaskGeneratorFactory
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
class LevelViewModel @Inject constructor(
    val answerChecker: AnswerChecker,
    taskGeneratorFactory: TaskGeneratorFactory,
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

    private var taskGenerator: TaskGenerator = taskGeneratorFactory.create(TrainLevel.LEVEL_1)
    private var task: Task = taskGenerator.generateTask()

    val taskUiState: State<TaskUiState>
        field = mutableStateOf(
            TaskUiState(
                description = taskDescIdProvider.getTaskDescription(task.taskType),
                task = task.expression,
                task.answerType
            )
        )

    val userInputUiState: State<UserInputUiState>
        field = mutableStateOf(
            UserInputUiState(
                characters = CharArray(task.answer.length),
            )
        )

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
        userInputUiState.value = state.copy(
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
        taskUiState.value = taskUiState.value.copy(
            description = taskDescIdProvider.getTaskDescription(task.taskType),
            task = task.expression,
            keyboardType = task.answerType
        )
        userInputUiState.value = UserInputUiState(
            characters = CharArray(task.answer.length)
        )
    }
}