package app.mardsoul.hexbintrain.presentation.screens.level

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LevelScreen(
    modifier: Modifier = Modifier,
    viewModel: LevelViewModel = hiltViewModel()
) {
    val uiState by viewModel.levelUiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier
    ) {
        Text(text = uiState.taskNumber)
    }
}