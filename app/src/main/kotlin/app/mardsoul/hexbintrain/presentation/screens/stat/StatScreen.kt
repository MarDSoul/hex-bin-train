package app.mardsoul.hexbintrain.presentation.screens.stat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.stat.components.StatGraph
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun StatScreen(
    modifier: Modifier = Modifier,
    viewModel: StatViewModel = hiltViewModel()
) {
    val statUiState by viewModel.statUiState.collectAsStateWithLifecycle()

    val stat = if (isLandscape) statUiState.landscapeStat else statUiState.portraitStat
    val entries = remember(stat) { stat.entries.toList() }

    if (stat.isEmpty()) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.txt_no_data),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.labelLarge
            )
        }

    } else {
        if (isLandscape) {
            val pagerState = rememberPagerState(pageCount = { entries.size })
            VerticalPager(
                state = pagerState,
                modifier = modifier,
                beyondViewportPageCount = 0,
                pageSpacing = appDimensions.dp_0
            ) { page ->
                val (level, daily) = entries[page]

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(level.levelName),
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleLarge
                    )
                    StatGraph(
                        stat = daily,
                        secondsOnTask = level.secondsOnTask,
                        isLandscape = isLandscape,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = modifier
            ) {
                items(
                    items = entries,
                    key = { it.key.levelName }
                ) { (level, daily) ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(appDimensions.dp_320),
                        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(level.levelName),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.titleLarge
                        )
                        StatGraph(
                            stat = daily,
                            secondsOnTask = level.secondsOnTask,
                            isLandscape = isLandscape,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}