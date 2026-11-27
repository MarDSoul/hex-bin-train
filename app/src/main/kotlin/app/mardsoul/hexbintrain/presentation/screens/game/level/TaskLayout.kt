package app.mardsoul.hexbintrain.presentation.screens.game.level

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.presentation.screens.game.TaskUiState
import app.mardsoul.hexbintrain.presentation.screens.game.UserInputUiState
import app.mardsoul.hexbintrain.presentation.screens.game.components.InputField
import app.mardsoul.hexbintrain.presentation.screens.game.components.LayoutSpec
import app.mardsoul.hexbintrain.presentation.screens.game.components.UserInputLayout
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography

@Composable
fun TaskLayout(
    taskUiState: TaskUiState,
    userInputUiState: UserInputUiState,
    onClickField: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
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
                        onClick = { onClickField(index) },
                        width = layoutSpec.widthItem,
                        height = layoutSpec.heightItem
                    )
                }
            }
        }
    }
}