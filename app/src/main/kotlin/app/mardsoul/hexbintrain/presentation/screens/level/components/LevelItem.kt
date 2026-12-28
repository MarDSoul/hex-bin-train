package app.mardsoul.hexbintrain.presentation.screens.level.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.imeNestedScroll
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.mardsoul.hexbintrain.presentation.components.ProgressIndicatorWithText
import app.mardsoul.hexbintrain.presentation.screens.level.LevelUiState
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun LevelItem(
    level: LevelUiState.Level,
    onClickItem: () -> Unit,
    modifier: Modifier = Modifier
) {
    val textAlpha = if (level.isAvailable) 1f else 0.33f
    val textColor = MaterialTheme.colorScheme.onBackground.copy(textAlpha)

    Row(
        modifier = modifier
            .run {
                if (level.isAvailable) this.clickable(onClick = onClickItem) else this
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = level.isSelected,
            onClick = onClickItem,
            enabled = level.isAvailable
        )
        Column(
        ) {
            Text(
                text = stringResource(level.name),
                color = textColor,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(level.desc),
                color = textColor,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        if (level.isAvailable) {
            Spacer(Modifier.weight(1f))
            ProgressIndicatorWithText(
                text = level.progressText,
                progress = level.progress
            )
        }
    }
}