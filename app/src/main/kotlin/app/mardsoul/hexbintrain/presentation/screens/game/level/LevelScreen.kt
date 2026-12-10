package app.mardsoul.hexbintrain.presentation.screens.game.level

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.components.LandscapeKeyboard
import app.mardsoul.hexbintrain.presentation.screens.game.components.PortraitKeyboard
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun LevelScreen(
    modifier: Modifier = Modifier,
    viewModel: LevelViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.eventChannel.collect {
            when (it) {
                UiEvent.INCORRECT_ANSWER -> {
                    Toast.makeText(context, R.string.msg_incorrect_answer, Toast.LENGTH_SHORT)
                        .show()
                }

                UiEvent.CORRECT_ANSWER -> {
                    Toast.makeText(context, R.string.msg_correct_answer, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val taskUiState by viewModel.taskUiState
    val userInputUiState by viewModel.userInputUiState
    val progressUiState by viewModel.levelProgressUiState
    val remainingTime by viewModel.remainingTime.collectAsStateWithLifecycle()

    if (isLandscape) {
        Row(modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                //TODO: add score progress indicator
            }

            Column(
                modifier = Modifier
                    .weight(5f)
                    .fillMaxHeight()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(appDimensions.dp_52) //mock dimension
                ) {
                    //TODO: add timer
                }
                TaskLayout(
                    taskUiState = taskUiState,
                    userInputUiState = userInputUiState,
                    onClickField = { viewModel.onPositionSelected(it) },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            LandscapeKeyboard(
                keyboardType = taskUiState.keyboardType,
                pressKey = { viewModel.onCharEntered(it) },
                isSubmitEnabled = userInputUiState.isSubmitEnabled,
                submit = { viewModel.submitAnswer() },
                cancel = { viewModel.skipTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxHeight()
            )
        }
    } else {
        Column(modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                LinearProgressIndicator(
                    progress = { progressUiState.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(appDimensions.dp_8),
                    strokeCap = StrokeCap.Square,
                    gapSize = appDimensions.dp_0
                )
            }
            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .fillMaxWidth()
            ) {
                Text(remainingTime.toString())
            }
            TaskLayout(
                taskUiState = taskUiState,
                userInputUiState = userInputUiState,
                onClickField = { viewModel.onPositionSelected(it) },
                modifier = Modifier
                    .weight(3.5f)
                    .fillMaxWidth()
            )
            PortraitKeyboard(
                keyboardType = taskUiState.keyboardType,
                pressKey = { viewModel.onCharEntered(it) },
                isSubmitEnabled = userInputUiState.isSubmitEnabled,
                submit = { viewModel.submitAnswer() },
                cancel = { viewModel.skipTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxWidth()
            )
        }
    }
}