package app.mardsoul.hexbintrain

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import app.mardsoul.hexbintrain.domain.ValueType
import app.mardsoul.hexbintrain.presentation.components.Keyboard
import app.mardsoul.hexbintrain.presentation.theme.AppTheme

@Preview
@Composable
fun BinKeyboardPreview() {
    AppTheme {
        Keyboard(
            keyboardType = ValueType.BIN,
            pressKey = {},
            submit = {},
            cancel = {}
        )
    }
}

@Preview
@Composable
fun HexKeyboardPreview() {
    AppTheme {
        Keyboard(
            keyboardType = ValueType.HEX,
            pressKey = {},
            submit = {},
            cancel = {}
        )
    }
}
