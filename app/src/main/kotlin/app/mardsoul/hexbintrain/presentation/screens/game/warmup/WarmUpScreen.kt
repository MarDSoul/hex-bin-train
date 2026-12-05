package app.mardsoul.hexbintrain.presentation.screens.game.warmup

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import app.mardsoul.hexbintrain.presentation.screens.game.components.InputField
import app.mardsoul.hexbintrain.presentation.screens.game.components.LandscapeKeyboard
import app.mardsoul.hexbintrain.presentation.screens.game.components.PortraitKeyboard
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun WarmUpScreen(
    modifier: Modifier = Modifier,
    viewModel: WarmUpViewModel = hiltViewModel()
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

    if (isLandscape) {
        Row(modifier.fillMaxSize()) {
            TaskContent(
                taskUiState = taskUiState,
                userInputUiState = userInputUiState,
                onClickField = { viewModel.onPositionSelected(it) },
                modifier = Modifier
                    .weight(6f)
                    .fillMaxHeight()
            )

            LandscapeKeyboard(
                keyboardType = taskUiState.keyboardType,
                pressKey = { viewModel.onCharEntered(it) },
                isSubmitEnabled = userInputUiState.isSubmitEnabled,
                submit = { viewModel.submitAnswer() },
                cancel = { viewModel.newTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxHeight()
            )
        }
    } else {
        Column(modifier.fillMaxSize()) {
            TaskContent(
                taskUiState = taskUiState,
                userInputUiState = userInputUiState,
                onClickField = { viewModel.onPositionSelected(it) },
                modifier = Modifier
                    .weight(6f)
                    .fillMaxWidth()
            )

            PortraitKeyboard(
                keyboardType = taskUiState.keyboardType,
                pressKey = { viewModel.onCharEntered(it) },
                isSubmitEnabled = userInputUiState.isSubmitEnabled,
                submit = { viewModel.submitAnswer() },
                cancel = { viewModel.newTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxWidth()
            )
        }
    }
}

@Composable
private fun TaskContent(
    taskUiState: TaskUiState,
    userInputUiState: UserInputUiState,
    onClickField: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = appDimensions.dp_12),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(taskUiState.description),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground,
                style = appTypography.taskDescription
            )
        }

        Text(
            text = taskUiState.task,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground,
            style = appTypography.taskExpression
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(
                appDimensions.dp_4,
                Alignment.CenterHorizontally
            )
        ) {
            userInputUiState.characters.forEachIndexed { index, ch ->
                InputField(
                    text = ch.toString(),
                    isSelected = index == userInputUiState.currentPosition,
                    onClick = { onClickField(index) }
                )
            }
        }
    }
}