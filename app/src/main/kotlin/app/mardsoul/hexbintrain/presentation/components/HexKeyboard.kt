package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes

private val hexKeys =
    charArrayOf(
        '0', '1', '2', '3',
        '4', '5', '6', '7',
        '8', '9', 'A', 'B',
        'C', 'D', 'E', 'F'
    )

@Composable
fun HexKeyboard(
    pressKey: (Char) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_2)
    ) {
        hexKeys.asList().chunked(4).forEach { row ->
            Row(
                modifier = Modifier
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_2),
            ) {
                row.forEach {
                    KeyButton(
                        onClick = { pressKey(it) },
                        text = it.toString(),
                        modifier = Modifier
                            .weight(1f),
                        keyShape = MaterialTheme.shapes.medium
                    )
                }
            }
        }
    }
}