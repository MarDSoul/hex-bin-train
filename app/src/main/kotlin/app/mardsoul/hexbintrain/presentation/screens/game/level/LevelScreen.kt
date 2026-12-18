package app.mardsoul.hexbintrain.presentation.screens.game.level

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.game.UiEvent
import app.mardsoul.hexbintrain.presentation.screens.game.components.LandscapeKeyboard
import app.mardsoul.hexbintrain.presentation.screens.game.components.LinearProgressIndicator
import app.mardsoul.hexbintrain.presentation.screens.game.components.NextLevelButton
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
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(appDimensions.dp_48)
                    .padding(bottom = appDimensions.dp_4),
                verticalArrangement = Arrangement.spacedBy(appDimensions.dp_4),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NextLevelButton(
                    onClick = {
                        //TODO: change in 0.3.0 with other levels
                        Toast.makeText(
                            context,
                            "Not realized yet\nPlanned in 0.3.0",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    isEnabled = progressUiState.isLevelAvailable
                )

                Text(
                    text = progressUiState.scoreNextLevel.toString(),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.labelLarge
                )

                LinearProgressIndicator(
                    progress = { progressUiState.progress },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .width(appDimensions.dp_12),
                    strokeCap = StrokeCap.Square,
                    gapSize = appDimensions.dp_0,
                    isVertical = true
                )

                Text(
                    text = progressUiState.curScore.toString(),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = stringResource(R.string.txt_score_timer, remainingTime),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleMedium
                )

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
                    .fillMaxWidth(0.4f)
                    .fillMaxHeight()
            )
        }
    } else {
        Column(modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(appDimensions.dp_48)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(
                            start = appDimensions.dp_4,
                            top = appDimensions.dp_4,
                            bottom = appDimensions.dp_4
                        ),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(progressUiState.levelName),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.labelLarge
                        )

                        Text(
                            text = stringResource(
                                R.string.txt_slash,
                                progressUiState.curScore,
                                progressUiState.scoreNextLevel
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progressUiState.progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(appDimensions.dp_12),
                        strokeCap = StrokeCap.Square,
                        gapSize = appDimensions.dp_0
                    )
                }

                NextLevelButton(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Not realized yet\nPlanned in 0.3.0",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    isEnabled = progressUiState.isLevelAvailable
                )
            }

            Text(
                text = stringResource(R.string.txt_score_timer, remainingTime),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )

            TaskLayout(
                taskUiState = taskUiState,
                userInputUiState = userInputUiState,
                onClickField = { viewModel.onPositionSelected(it) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            )

            PortraitKeyboard(
                keyboardType = taskUiState.keyboardType,
                pressKey = { viewModel.onCharEntered(it) },
                isSubmitEnabled = userInputUiState.isSubmitEnabled,
                submit = { viewModel.submitAnswer() },
                cancel = { viewModel.skipTask() },
                modifier = Modifier
                    .fillMaxHeight(0.4f)
                    .fillMaxWidth()
            )
        }
    }
}