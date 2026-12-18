package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
class GraphColors(
    val graphColor: Color,
    val dataColor: Color
) {
    val gridColor = dataColor.copy(alpha = 0.33f)
}