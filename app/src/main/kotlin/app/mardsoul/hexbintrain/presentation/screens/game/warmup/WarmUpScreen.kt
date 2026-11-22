package app.mardsoul.hexbintrain.presentation.screens.game.warmup

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.components.InputField
import app.mardsoul.hexbintrain.presentation.components.Keyboard
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography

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

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(appDimensions.dp_8),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(taskUiState.description),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = appTypography.taskDescription
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Text(
                text = taskUiState.task,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = appTypography.taskExpression
            )
            //TODO("think about dynamic measuring and placing items")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_4)
            ) {
                Spacer(Modifier.weight(1f))
                userInputUiState.characters.forEachIndexed { index, ch ->
                    InputField(
                        text = ch.toString(),
                        isSelected = index == userInputUiState.currentPosition,
                        onClick = { viewModel.onPositionSelected(index) }
                    )
                }
                Spacer(Modifier.weight(1f))
            }
        }
        Keyboard(
            keyboardType = taskUiState.keyboardType,
            pressKey = { viewModel.onCharEntered(it) },
            isSubmitEnabled = userInputUiState.isSubmitEnabled,
            submit = { viewModel.submitAnswer() },
            cancel = { viewModel.newTask() },
            modifier = Modifier
                .weight(1f)
        )
    }
}