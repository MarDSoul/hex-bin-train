package app.mardsoul.hexbintrain

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import app.mardsoul.hexbintrain.presentation.screens.game.components.BinKeyboard
import app.mardsoul.hexbintrain.presentation.screens.game.components.HexKeyboard
import app.mardsoul.hexbintrain.presentation.theme.AppTheme

@Preview
@Composable
fun BinKeyboardPreview() {
    AppTheme {
        BinKeyboard(
            pressKey = {},
        )
    }
}

@Preview
@Composable
fun HexKeyboardPreview() {
    AppTheme {
        HexKeyboard(
            pressKey = {},
        )
    }
}
