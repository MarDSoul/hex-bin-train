package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.appShapes
import app.mardsoul.hexbintrain.presentation.theme.appTypography

@Composable
fun InputField(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor =
        if (isSelected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.inversePrimary
        }
    Surface(
        onClick = onClick,
        modifier = modifier
            .size(width = appDimensions.dp_44, height = appDimensions.dp_52),
        border = BorderStroke(appDimensions.dp_1, borderColor),
        shape = appShapes.inputValue
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = appTypography.inputValue
            )
        }
    }
}