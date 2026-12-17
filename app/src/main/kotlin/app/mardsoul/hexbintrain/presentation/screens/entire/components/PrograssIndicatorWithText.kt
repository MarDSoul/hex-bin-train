package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun ProgressIndicatorWithText(
    text: String,
    progress: Float,
    modifier: Modifier = Modifier,
    indicatorThick: Dp = appDimensions.dp_4
) {
    val textGap = appDimensions.dp_4
    Layout(
        modifier = modifier,
        content = {
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
                style = MaterialTheme.typography.labelMedium
            )

            CircularProgressIndicator(
                progress = { progress.coerceAtMost(1f) },
                strokeCap = StrokeCap.Square,
                strokeWidth = indicatorThick
            )
        }
    ) { measurables, _ ->
        val indicatorThickPx = indicatorThick.roundToPx()
        val textGapPx = textGap.roundToPx()
        val textPlaceable = measurables[0].measure(Constraints())
        val size = textPlaceable.width + 2 * (indicatorThickPx + textGapPx)
        val indicatorPlaceable = measurables[1].measure(
            Constraints.fixed(size, size)
        )

        layout(size, size) {
            indicatorPlaceable.place(0, 0)
            textPlaceable.place(
                x = (size - textPlaceable.width) / 2,
                y = (size - textPlaceable.height) / 2
            )
        }
    }
}