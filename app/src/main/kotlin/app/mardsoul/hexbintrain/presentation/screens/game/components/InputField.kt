package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appTypography

@Composable
fun InputField(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    width: Dp = appDimensions.dp_44,
    height: Dp = appDimensions.dp_52
) {
    val (borderColor, backgroundColor, contentColor) =
        if (isSelected) {
            Triple(
                MaterialTheme.colorScheme.outline,
                MaterialTheme.colorScheme.primaryContainer,
                MaterialTheme.colorScheme.onPrimaryContainer
            )
        } else {
            Triple(
                MaterialTheme.colorScheme.outlineVariant,
                MaterialTheme.colorScheme.surfaceContainerLow,
                MaterialTheme.colorScheme.onSurface
            )
        }
    Surface(
        onClick = onClick,
        modifier = modifier
            .size(width = width, height = height),
        border = BorderStroke(appDimensions.dp_1, borderColor),
        shape = MaterialTheme.shapes.small,
        color = backgroundColor,
        contentColor = contentColor
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = appTypography.inputValue
            )
        }
    }
}