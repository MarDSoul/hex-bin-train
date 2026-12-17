package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator
import app.mardsoul.hexbintrain.presentation.screens.entire.components.ClearDataDialog
import app.mardsoul.hexbintrain.presentation.screens.entire.components.GameEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.InfoDialog
import app.mardsoul.hexbintrain.presentation.screens.entire.components.LevelEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.StatEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.UnscoredEntireCard
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isDarkTheme
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun EntireScreen(
    navigator: Navigator,
    modifier: Modifier = Modifier,
    viewModel: EntireViewModel = hiltViewModel(),
) {
    val entireUiState by viewModel.entireUiState.collectAsStateWithLifecycle()
    var isShowInfo by remember { mutableStateOf(false) }
    var isShowClearData by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge
            )
            SettingsMenu(
                navigateToAbout = { navigator.navigateToAbout() },
                openInfoDialog = { isShowInfo = true },
                openClearDialog = { isShowClearData = true },
                isDarkTheme = isDarkTheme,
                switchTheme = { viewModel.switchTheme() }
            )
        }

        if (isShowInfo) InfoDialog(onDismiss = { isShowInfo = false })
        if (isShowClearData) {
            ClearDataDialog(
                onDismiss = { isShowClearData = false },
                onConfirm = { viewModel.clearData() }
            )
        }

        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
            ) {
                GameEntireCard(
                    levelName = entireUiState.levelName,
                    navigateToLevel = { navigator.navigateToLevel() },
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight()
                )

                Column(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
                ) {
                    LevelEntireCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                    UnscoredEntireCard(
                        navigator = navigator,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                }

                StatEntireCard(
                    stat = entireUiState.stat,
                    secondsOnTask = entireUiState.secondsOnTask,
                    navigateToStat = { navigator.navigateToStat() },
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight()
                )
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
            ) {
                GameEntireCard(
                    levelName = entireUiState.levelName,
                    navigateToLevel = { navigator.navigateToLevel() },
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth()
                )

                Row(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
                ) {
                    LevelEntireCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                    UnscoredEntireCard(
                        navigator = navigator,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }

                StatEntireCard(
                    stat = entireUiState.stat,
                    secondsOnTask = entireUiState.secondsOnTask,
                    navigateToStat = { navigator.navigateToStat() },
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth()
                )
            }
        }
    }
}