package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText

context(scope: DrawScope)
fun drawAxis(
    startX: Float,
    endX: Float,
    topY: Float,
    bottomY: Float,
    axisThick: Float,
    axisColor: Color
) {
    with(scope) {
        drawLine(
            color = axisColor,
            start = Offset(startX, topY),
            end = Offset(startX, bottomY),
            strokeWidth = axisThick
        )
        drawLine(
            color = axisColor,
            start = Offset(startX, bottomY),
            end = Offset(endX, bottomY),
            strokeWidth = axisThick
        )
    }
}

/**
 * From top to bottom
 */
typealias textAndYOffset = List<Pair<String, Float>>

context(scope: DrawScope)
fun drawAxisYText(
    textMeasurer: TextMeasurer,
    textAndYOffset: textAndYOffset,
    axisX: Float,
    textGap: Float,
    textColor: Color,
    textStyle: TextStyle
) {
    with(scope) {
        textAndYOffset.forEachIndexed { index, pair ->
            val textLayout = textMeasurer.measure(pair.first, textStyle)
            val yOffset = when (index) {
                0 -> pair.second
                textAndYOffset.lastIndex -> pair.second - textLayout.size.height
                else -> pair.second - textLayout.size.height / 2f
            }
            val xOffset = axisX - textLayout.size.width - textGap

            drawText(
                textLayoutResult = textLayout,
                color = textColor,
                topLeft = Offset(xOffset, yOffset)
            )
        }
    }
}

/**
 * From start to end
 */
typealias textAndXOffset = List<Pair<String, Float>>

context(scope: DrawScope)
fun drawAxisXText(
    textMeasurer: TextMeasurer,
    textAndXOffset: textAndXOffset,
    axisY: Float,
    textGap: Float,
    textColor: Color,
    textStyle: TextStyle
) {
    with(scope) {
        val yOffset = axisY + textGap
        textAndXOffset.forEach { pair ->
            val textLayout = textMeasurer.measure(pair.first, textStyle)
            val xOffset = pair.second - textLayout.size.width / 2f

            drawText(
                textLayoutResult = textLayout,
                color = textColor,
                topLeft = Offset(xOffset, yOffset)
            )
        }
    }
}

context(scope: DrawScope)
fun drawGraph(
    canvasPoints: List<Offset>,
    bottomY: Float,
    lineThick: Float,
    lineColor: Color
) {
    with(scope) {
        val linePath = Path().apply {
            canvasPoints.forEachIndexed { index, offset ->
                if (index == 0) {
                    moveTo(offset.x, offset.y)
                } else {
                    lineTo(offset.x, offset.y)
                }
            }
        }

        val fillPath = Path().apply {
            addPath(linePath)
            lineTo(canvasPoints.last().x, bottomY)
            lineTo(canvasPoints.first().x, bottomY)
            close()
        }

        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                listOf(
                    lineColor.copy(alpha = 0.3f),
                    lineColor.copy(alpha = 0f)
                )
            )
        )

        drawPath(
            path = linePath,
            color = lineColor,
            style = Stroke(width = lineThick)
        )
    }
}