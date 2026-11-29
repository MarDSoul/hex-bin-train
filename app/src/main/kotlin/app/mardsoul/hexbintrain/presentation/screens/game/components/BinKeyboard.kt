package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

private val binArray = charArrayOf('0', '1')

@Composable
fun BinKeyboard(
    pressKey: (Char) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_4)
    ) {
        binArray.forEach {
            KeyButton(
                text = it.toString(),
                onClick = { pressKey(it) },
                modifier = Modifier
                    .weight(1f),
                keyShape = MaterialTheme.shapes.large
            )
        }
    }
}