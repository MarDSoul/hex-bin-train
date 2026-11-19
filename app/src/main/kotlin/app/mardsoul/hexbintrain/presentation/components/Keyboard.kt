package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.ValueType

@Composable
fun Keyboard(
    keyboardType: ValueType,
    pressKey: (Char) -> Unit,
    submit: () -> Unit,
    cancel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
    ) {
        when (keyboardType) {
            ValueType.BIN -> BinKeyboard(pressKey)
            ValueType.HEX -> HexKeyboard(pressKey)
        }
        Column {
            Button(
                onClick = submit
            ) { Text(stringResource(R.string.btn_submit)) }
            Button(
                onClick = cancel
            ) { Text(stringResource(R.string.btn_cancel)) }
        }
    }
}