package app.mardsoul.hexbintrain.presentation.screens.stat

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun StatScreen(
    modifier: Modifier = Modifier,
    viewModel: StatViewModel = hiltViewModel()
) {
    val statUiState by viewModel.statUiState.collectAsStateWithLifecycle()

    val stat = if (isLandscape) statUiState.landscapeStat else statUiState.portraitStat

    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(
            items = stat.entries.toList(),
            key = { it.key.levelName }
        ) { (level, daily) ->
            Text(stringResource(level.levelName))
        }
    }
}