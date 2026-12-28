package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.IntrinsicMeasurable
import androidx.compose.ui.layout.IntrinsicMeasureScope
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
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
        },
        measurePolicy = ProgressIndicatorMeasurePolicy(indicatorThick, textGap)
    )
}

/**
 * Overrides intrinsic measurements to avoid infinite intrinsic sizes from children
 */
private class ProgressIndicatorMeasurePolicy(
    private val indicatorThick: Dp,
    private val textGap: Dp
) : MeasurePolicy {

    context(scope: IntrinsicMeasureScope)
    private fun indicatorThickPx() = with(scope) { indicatorThick.roundToPx() }

    context(scope: IntrinsicMeasureScope)
    private fun textGapPx() = with(scope) { textGap.roundToPx() }

    override fun MeasureScope.measure(
        measurables: List<Measurable>,
        constraints: Constraints
    ): MeasureResult {
        val textPlaceable = measurables[0].measure(Constraints())
        val size = textPlaceable.width + 2 * (indicatorThickPx() + textGapPx())
        val indicatorPlaceable = measurables[1].measure(
            Constraints.fixed(size, size)
        )

        return layout(size, size) {
            indicatorPlaceable.place(0, 0)
            textPlaceable.place(
                x = (size - textPlaceable.width) / 2,
                y = (size - textPlaceable.height) / 2
            )
        }
    }

    override fun IntrinsicMeasureScope.maxIntrinsicHeight(
        measurables: List<IntrinsicMeasurable>,
        width: Int
    ): Int {
        val textWidth = measurables[0].maxIntrinsicWidth(Constraints.Infinity)
        return textWidth + 2 * (indicatorThickPx() + textGapPx())
    }

    override fun IntrinsicMeasureScope.minIntrinsicHeight(
        measurables: List<IntrinsicMeasurable>,
        width: Int
    ): Int {
        return maxIntrinsicHeight(measurables, width)
    }

    override fun IntrinsicMeasureScope.maxIntrinsicWidth(
        measurables: List<IntrinsicMeasurable>,
        height: Int
    ): Int {
        val textWidth = measurables[0].maxIntrinsicWidth(Constraints.Infinity)
        return textWidth + 2 * (indicatorThickPx() + textGapPx())
    }

    override fun IntrinsicMeasureScope.minIntrinsicWidth(
        measurables: List<IntrinsicMeasurable>,
        height: Int
    ): Int {
        return maxIntrinsicWidth(measurables, height)
    }
}