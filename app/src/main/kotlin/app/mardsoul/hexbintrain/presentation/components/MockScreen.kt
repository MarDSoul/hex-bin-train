package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MockScreen(
    modifier: Modifier = Modifier,
    title: String = "Mock screen"
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(title)
    }
}