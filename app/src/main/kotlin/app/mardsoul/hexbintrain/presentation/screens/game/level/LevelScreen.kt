package app.mardsoul.hexbintrain.presentation.screens.game.level

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.components.*
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography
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

    if (isLandscape) {
        Row(
            modifier = modifier
                .fillMaxSize(),
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ){
                //TODO("mock space for level progress (vertical)")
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
                    //TODO("mock space for timer")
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
                cancel = { viewModel.newTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxHeight()
            )
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize(),
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                //TODO("mock space for level progress (horizontal)")
            }
            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .fillMaxWidth()
            ) {
                //TODO("mock space for timer")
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
                cancel = { viewModel.newTask() },
                modifier = Modifier
                    .weight(4f)
                    .fillMaxWidth()
            )
        }
    }
}