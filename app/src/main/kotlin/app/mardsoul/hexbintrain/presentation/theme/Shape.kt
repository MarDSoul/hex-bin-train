package app.mardsoul.hexbintrain.presentation.theme

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

// Material 3
val shapes = Shapes()

// App specific
@Immutable
data class AppShapes(
    val binKey: Shape = CutCornerShape(12.dp),
    val hexKey: Shape = CutCornerShape(4.dp),
    val inputValue: Shape = CutCornerShape(4.dp)
)