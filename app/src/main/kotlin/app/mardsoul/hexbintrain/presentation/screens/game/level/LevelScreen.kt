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
import app.mardsoul.hexbintrain.presentation.screens.game.components.InputField
import app.mardsoul.hexbintrain.presentation.screens.game.components.Keyboard
import app.mardsoul.hexbintrain.presentation.screens.game.components.LayoutSpec
import app.mardsoul.hexbintrain.presentation.screens.game.components.UserInputLayout
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography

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

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.5f)
        ) {
            //TODO("mock space for level progress and timer")
        }
        Box(
            modifier = Modifier
                .weight(1f)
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
        Column(
            modifier = Modifier
                .weight(3.5f)
                .fillMaxWidth()
                .padding(vertical = appDimensions.dp_12),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = taskUiState.task,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground,
                style = appTypography.taskExpression
            )
            val dimensions = appDimensions
            val layoutSpec = remember(userInputUiState.characters.size) {
                LayoutSpec.getLayoutSpec(userInputUiState.characters.size, dimensions)
            }
            UserInputLayout(
                answerType = taskUiState.keyboardType,
                layoutSpec = layoutSpec,
                modifier = Modifier.fillMaxWidth(),
            ) {
                userInputUiState.characters.forEachIndexed { index, ch ->
                    InputField(
                        text = ch.toString(),
                        isSelected = index == userInputUiState.currentPosition,
                        onClick = { viewModel.onPositionSelected(index) },
                        width = layoutSpec.widthItem,
                        height = layoutSpec.heightItem
                    )
                }
            }
        }
        Keyboard(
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