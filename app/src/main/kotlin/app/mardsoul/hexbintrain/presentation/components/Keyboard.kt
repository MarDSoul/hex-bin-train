package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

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
            .fillMaxWidth(),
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
                enabled = isSubmitEnabled
            ) { Text(stringResource(R.string.btn_submit)) }
            OutlinedButton(
                onClick = cancel,
                modifier = Modifier.weight(1f)
            ) { Text(stringResource(R.string.btn_cancel)) }
        }
    }
}