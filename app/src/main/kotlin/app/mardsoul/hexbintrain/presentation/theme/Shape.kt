package app.mardsoul.hexbintrain.presentation.theme

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

// Material 3
val shapes = Shapes(
    extraSmall = CutCornerShape(2.dp),
    small = CutCornerShape(4.dp),
    medium = CutCornerShape(8.dp),
    large = CutCornerShape(12.dp),
    extraLarge = CutCornerShape(16.dp)
)

// App specific
@Immutable
data class AppShapes(
    val keyboardShapePortrait: Shape = CutCornerShape(topStart = 12.dp, topEnd = 12.dp),
    val keyboardShapeLandscape: Shape = CutCornerShape(topStart = 12.dp, bottomStart = 12.dp),
    val btnLevel: Shape = CutCornerShape(
        topStart = 4.dp,
        topEnd = 4.dp,
        bottomEnd = 4.dp,
        bottomStart = 8.dp
    ),
    val btnStart: Shape = CutCornerShape(
        topStart = 4.dp,
        topEnd = 4.dp,
        bottomEnd = 8.dp,
        bottomStart = 4.dp
    )
)