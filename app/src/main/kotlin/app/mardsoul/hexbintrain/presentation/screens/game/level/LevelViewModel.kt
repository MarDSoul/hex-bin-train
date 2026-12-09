package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.mardsoul.hexbintrain.domain.GameUseCase
import app.mardsoul.hexbintrain.domain.Task
import app.mardsoul.hexbintrain.domain.TaskType
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.domain.checker.AnswerChecker
import app.mardsoul.hexbintrain.domain.generator.TaskGenerator
import app.mardsoul.hexbintrain.domain.generator.TaskGeneratorFactory
import app.mardsoul.hexbintrain.domain.progress.LevelProgressProvider
import app.mardsoul.hexbintrain.presentation.screens.game.LevelProgressUiState
import app.mardsoul.hexbintrain.presentation.screens.game.TaskDescIdProvider
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.TimerUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LevelViewModel @Inject constructor(
    private val answerChecker: AnswerChecker,
    taskGeneratorFactory: TaskGeneratorFactory,
    private val taskDescIdProvider: TaskDescIdProvider,
    levelProgressProvider: LevelProgressProvider,
    gameUseCase: GameUseCase
) : ViewModel() {
    //TODO: consider extracting common logic from
    // WarmUpViewModel and LevelViewModel
    // after implementing subscription to global Level state

    private val _eventChannel = Channel<UiEvent>()
    val eventChannel = _eventChannel.receiveAsFlow()
    private fun sendEvent(uiEvent: UiEvent) {
        _eventChannel.trySend(uiEvent)
    }

    private lateinit var taskGenerator: TaskGenerator
    private lateinit var task: Task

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
    val timerUiState: State<TimerUiState>
        field = mutableStateOf(TimerUiState())
    val levelProgressUiState: State<LevelProgressUiState>
        field = mutableStateOf(LevelProgressUiState())

    init {
        viewModelScope.launch {
            levelProgressProvider.progress
                .onEach {
                    levelProgressUiState.value =
                        LevelProgressUiState(
                            progress = (it.curScore.toFloat() / it.curLevel.scoreNextLevel).coerceIn(
                                0f..1f
                            ),
                            isLevelAvailable = it.curScore >= it.curLevel.scoreNextLevel
                        )
                }
                .distinctUntilChangedBy { it.curLevel }
                .collect {
                    taskGenerator = taskGeneratorFactory.create(it.curLevel)
                    task = taskGenerator.generateTask()

                    taskUiState.value =
                        TaskUiState(
                            description = taskDescIdProvider.getTaskDescription(task.taskType),
                            task = task.expression,
                            task.answerType
                        )
                    userInputUiState.value =
                        UserInputUiState(
                            characters = CharArray(task.answer.length),
                        )
                    timerUiState.value =
                        TimerUiState(it.curLevel.secondsOnTask)
                    countdownTimer()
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

    private fun countdownTimer() {
        //TODO: add timer logic
    }
}