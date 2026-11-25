package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.zIndex
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes

@Composable
fun Keyboard(
    keyboardType: ValueType,
    pressKey: (Char) -> Unit,
    isSubmitEnabled: Boolean,
    submit: () -> Unit,
    cancel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .dropShadow(
                shape = appShapes.keyboardShape,
                shadow = Shadow(
                    radius = appDimensions.dp_8,
                    color = MaterialTheme.colorScheme.primary,
                    offset = DpOffset(appDimensions.dp_0, -appDimensions.dp_2),
                    alpha = 0.2f
                )
            )
            .background(
                MaterialTheme.colorScheme.surfaceContainer,
                shape = appShapes.keyboardShape
            )
            .padding(horizontal = appDimensions.dp_8, vertical = appDimensions.dp_12),
        horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
    ) {
        val keyboardModifier = Modifier
            .weight(1f)
        when (keyboardType) {
            ValueType.BIN -> BinKeyboard(pressKey, keyboardModifier)
            ValueType.HEX -> HexKeyboard(pressKey, keyboardModifier)
        }
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(appDimensions.dp_10)
        ) {
            Button(
                onClick = submit,
                modifier = Modifier.weight(2f),
                enabled = isSubmitEnabled,
                shape = MaterialTheme.shapes.small
            ) {
                Column {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_ok_24),
                        contentDescription = null
                    )
                    Text(stringResource(R.string.btn_ok))
                }
            }
            OutlinedButton(
                onClick = cancel,
                modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.small
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_cancel_24),
                    contentDescription = null
                )
            }
        }
    }
}