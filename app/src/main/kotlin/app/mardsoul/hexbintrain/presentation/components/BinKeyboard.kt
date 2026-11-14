package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

private val binArray = charArrayOf('0', '1')

@Composable
fun BinKeyboard(
    pressKey: (Char) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
    ) {
        binArray.forEach {
            Button(
                onClick = { pressKey(it) }
            ) { Text(it.toString()) }
        }
    }
}