package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle

@Immutable
class GraphGeometry private constructor(
    val axisStartX: Float,
    val axisEndX: Float,
    val axisTopY: Float,
    val axisBottomY: Float,
    val graphStartX: Float,
    val graphEndX: Float
) {
    val graphWidth: Float
        get() = graphEndX - graphStartX

    companion object {
        context(scope: DrawScope)
        fun calc(
            textMeasurer: TextMeasurer,
            textXExample: String,
            textYExample: String? = null,
            textStyle: TextStyle,
            axisGap: Float,
            graphXGap: Float
        ): GraphGeometry = with(scope) {
            val textXLayout = textMeasurer.measure(textXExample, textStyle)
            val axisStartX = 0f + textXLayout.size.width + axisGap
            val axisEndX = size.width
            val textYLayout = textYExample?.let { textMeasurer.measure(it, textStyle) }
            val textYHeight = textYLayout?.size?.height ?: 0
            val axisBottomY = size.height - textYHeight - axisGap
            val graphStartX = axisStartX + graphXGap
            val graphEndX = axisEndX - graphXGap

            GraphGeometry(
                axisStartX = axisStartX,
                axisEndX = axisEndX,
                axisTopY = 0f,
                axisBottomY = axisBottomY,
                graphStartX = graphStartX,
                graphEndX = graphEndX
            )
        }
    }
}