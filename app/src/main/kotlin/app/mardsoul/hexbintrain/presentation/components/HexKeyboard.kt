package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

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
        modifier = modifier
    ) {
        hexKeys.asList().chunked(4).forEach { row ->
            Row {
                row.forEach {
                    Button(
                        onClick = { pressKey(it) }
                    ) {
                        Text(it.toString())
                    }
                }
            }
        }
    }
}