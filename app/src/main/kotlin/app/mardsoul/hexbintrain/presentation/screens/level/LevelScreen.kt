package app.mardsoul.hexbintrain.presentation.screens.level

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.presentation.screens.level.components.LevelItem
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun LevelScreen(
    modifier: Modifier = Modifier,
    viewModel: LevelViewModel = hiltViewModel()
) {
    val levelUiState by viewModel.levelUiState.collectAsStateWithLifecycle()
    val onLevelSelected: (Int) -> Unit = viewModel::setLevel

    if (isLandscape) {
        FlowColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.SpaceAround,
            horizontalArrangement = Arrangement.Center,
            maxItemsInEachColumn = 1 //TODO: remove after UI testing
        ) {
            levelUiState.levelList.forEachIndexed { index, level ->
                LevelItem(
                    level = level,
                    onClickItem = { onLevelSelected(index) }
                )
            }
        }
    } else {
        Column(
            modifier = modifier
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
        ) {
            levelUiState.levelList.forEachIndexed { index, level ->
                LevelItem(
                    level = level,
                    onClickItem = { onLevelSelected(index) }
                )
            }
        }
    }
}