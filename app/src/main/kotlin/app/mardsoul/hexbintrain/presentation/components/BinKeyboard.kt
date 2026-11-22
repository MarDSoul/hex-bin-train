package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes

private val binArray = charArrayOf('0', '1')

@Composable
fun BinKeyboard(
    pressKey: (Char) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier
                .weight(2f),
            horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_4)
        ) {
            binArray.forEach {
                KeyButton(
                    text = it.toString(),
                    onClick = { pressKey(it) },
                    modifier = Modifier
                        .weight(1f),
                    keyShape = appShapes.binKey
                )
            }
        }
        Spacer(modifier = Modifier.weight(1f))
    }
}