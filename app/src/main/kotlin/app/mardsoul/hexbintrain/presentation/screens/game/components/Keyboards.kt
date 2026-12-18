package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import app.mardsoul.hexbintrain.domain.game.ValueType
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun LandscapeKeyboard(
    keyboardType: ValueType,
    pressKey: (Char) -> Unit,
    isSubmitEnabled: Boolean,
    submit: () -> Unit,
    cancel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.keyboardContainerModifier(),
        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
    ) {

        KeyboardKeys(
            keyboardType = keyboardType,
            pressKey = pressKey,
            modifier = Modifier.weight(1f)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_10)
        ) {
            ButtonCancel(
                cancel = cancel,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
            ButtonOk(
                submit = submit,
                isSubmitEnabled = isSubmitEnabled,
                modifier = Modifier
                    .weight(2f)
                    .fillMaxHeight()
            )
        }
    }
}

@Composable
fun PortraitKeyboard(
    keyboardType: ValueType,
    pressKey: (Char) -> Unit,
    isSubmitEnabled: Boolean,
    submit: () -> Unit,
    cancel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.keyboardContainerModifier(),
        horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
    ) {
        KeyboardKeys(
            keyboardType = keyboardType,
            pressKey = pressKey,
            modifier = Modifier.weight(1f)
        )

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .width(IntrinsicSize.Max),
            verticalArrangement = Arrangement.spacedBy(appDimensions.dp_10)
        ) {
            ButtonCancel(
                cancel = cancel,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )

            ButtonOk(
                submit = submit,
                isSubmitEnabled = isSubmitEnabled,
                modifier = Modifier
                    .weight(2f)
                    .fillMaxWidth()
            )
        }
    }
}

@Composable
private fun KeyboardKeys(
    keyboardType: ValueType,
    pressKey: (Char) -> Unit,
    modifier: Modifier = Modifier
) {
    when (keyboardType) {
        ValueType.BIN -> BinKeyboard(pressKey, modifier)
        ValueType.HEX -> HexKeyboard(pressKey, modifier)
    }
}

@Composable
private fun Modifier.keyboardContainerModifier(): Modifier {
    val (shadowOffset, paddingValues, keyboardShape) = if (isLandscape) {
        Triple(
            DpOffset(-appDimensions.dp_2, appDimensions.dp_0),
            PaddingValues(horizontal = appDimensions.dp_12, vertical = appDimensions.dp_8),
            appShapes.keyboardShapeLandscape
        )
    } else {
        Triple(
            DpOffset(appDimensions.dp_0, -appDimensions.dp_2),
            PaddingValues(horizontal = appDimensions.dp_8, vertical = appDimensions.dp_12),
            appShapes.keyboardShapePortrait
        )
    }

    return this
        .fillMaxSize()
        .dropShadow(
            shape = keyboardShape,
            shadow = Shadow(
                radius = appDimensions.dp_8,
                color = MaterialTheme.colorScheme.primary,
                offset = shadowOffset,
                alpha = 0.2f
            )
        )
        .background(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = keyboardShape
        )
        .padding(paddingValues)
}