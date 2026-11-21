package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import app.mardsoul.hexbintrain.domain.*
import app.mardsoul.hexbintrain.presentation.screens.game.TaskDescIdProvider
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LevelViewModel @Inject constructor(
    answerChecker: AnswerChecker,
    taskGeneratorFactory: TaskGeneratorFactory,
    val taskDescIdProvider: TaskDescIdProvider
) : ViewModel() {
    //TODO("consider extracting common logic from
    // WarmUpViewModel and LevelViewModel
    // after implementing subscription to global Level state")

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

    fun newTaskTestFun() {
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