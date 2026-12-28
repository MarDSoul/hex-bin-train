package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.components.ProgressIndicatorWithText
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireUiState
import app.mardsoul.hexbintrain.presentation.theme.AppShapes
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes

@Composable
fun GameEntireCard(
    gameCard: EntireUiState.GameCard,
    navigateToGame: () -> Unit,
    navigateToLevel: () -> Unit,
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_game,
        titleStyle = MaterialTheme.typography.titleLarge,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = stringResource(gameCard.levelName),
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.txt_score, gameCard.curScore),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = stringResource(
                                R.string.txt_score_next,
                                gameCard.scoreNextLevel
                            ),
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    ProgressIndicatorWithText(
                        text = gameCard.progressText,
                        progress = gameCard.progress
                    )
                }
                Text(
                    text = stringResource(R.string.txt_seconds_on_task, gameCard.secondsOnTask),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
            ) {
                OutlinedButton(
                    onClick = navigateToLevel,
                    modifier = Modifier.weight(1f),
                    shape = appShapes.btnLevel
                ) { Text(stringResource(R.string.btn_level)) }

                Button(
                    onClick = navigateToGame,
                    modifier = Modifier.weight(1f),
                    shape = appShapes.btnStart
                ) { Text(stringResource(R.string.btn_start)) }
            }
        }
    }
}