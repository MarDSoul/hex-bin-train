package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import app.mardsoul.hexbintrain.presentation.components.Keyboard

@Composable
fun LevelScreen(
    modifier: Modifier = Modifier,
    viewModel: LevelViewModel = hiltViewModel()
) {
    val taskUiState by viewModel.taskUiState
    val userInputUiState by viewModel.userInputUiState

    Column(
        modifier = modifier
    ) {
        Text(text = stringResource(taskUiState.description))
        Text(text = taskUiState.task)
        Keyboard(
            keyboardType = taskUiState.keyboardType,
            pressKey = { viewModel.onCharEntered(it) },
            submit = { viewModel.newTaskTestFun() },
            cancel = {}
        )
    }
}