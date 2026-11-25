package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography

@Composable
fun KeyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    keyShape: Shape = MaterialTheme.shapes.medium
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shadowElevation = appDimensions.dp_1,
        border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline),
        shape = keyShape
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = appTypography.keyboardKey
            )
        }
    }
}