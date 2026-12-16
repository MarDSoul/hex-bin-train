package app.mardsoul.hexbintrain.presentation.screens.stat.components

import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.screens.stat.StatUiState
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char

@Composable
fun StatGraph(
    stat: List<StatUiState.Daily>,
    secondsOnTask: Int,
    isLandscape: Boolean,
    modifier: Modifier = Modifier
) {
    val statSize = stat.size
    val points = stat
        .mapIndexed { index, value ->
            val x = if (statSize <= 1) 0.5f else index.toFloat() / (statSize - 1)
            x to value
        }

    val lineColor = MaterialTheme.colorScheme.primary
    val dataColor = MaterialTheme.colorScheme.onBackground
    val gridColor = dataColor.copy(alpha = 0.33f)

    val lineThick = appDimensions.dp_2
    val axisThick = appDimensions.dp_1
    val markerSize = when {
        statSize == 1 -> appDimensions.dp_8
        statSize <= 15 -> appDimensions.dp_6
        else -> appDimensions.dp_4
    }
    val axisGap = appDimensions.dp_4
    val graphGap = appDimensions.dp_8
    val gridThick = appDimensions.dp_1
    val dashLength = appDimensions.dp_4

    val textMeasurer = rememberTextMeasurer()
    val textStyle = MaterialTheme.typography.labelSmall.copy(textAlign = TextAlign.Center)
    val zeroLabel = "0"
    val maxLabel = secondsOnTask.toString()
    val emptyText = stringResource(R.string.txt_no_data)
    val textGap = appDimensions.dp_2
    val dateFormatter = LocalDate.Format {
        day(); char('\n'); monthName(MonthNames.ENGLISH_ABBREVIATED)
    }
    val textOnGraph = stat
        .map { "%.2f".format(it.avgAnswerTime) to it.date.format(dateFormatter) }

    Canvas(modifier = modifier) {
        val textZeroLayout = textMeasurer.measure(zeroLabel, textStyle)
        drawText(
            textLayoutResult = textZeroLayout,
            color = dataColor,
            topLeft = Offset(0f, 0f)
        )
        val maxLayout = textMeasurer.measure(maxLabel, textStyle)
        val axisYLabelHeight = if (stat.isNotEmpty()) {
            textMeasurer.measure(textOnGraph[0].second, textStyle).size.height
        } else {
            0
        }
        drawText(
            textLayoutResult = maxLayout,
            color = dataColor,
            topLeft = Offset(0f, size.height - maxLayout.size.height - axisYLabelHeight)
        )

        val axisGap = axisGap.toPx()
        val axisXLabelWidth = maxOf(textZeroLayout.size.width, maxLayout.size.width).toFloat()
        val axisOffsetX = axisXLabelWidth + axisGap
        val axisOffsetY = size.height - axisGap - axisYLabelHeight
        drawAxis(axisOffsetX, axisOffsetY, axisThick, dataColor)

        if (points.isEmpty()) {
            val emptyDataLayout = textMeasurer.measure(emptyText, textStyle)
            val emptyTextSize = emptyDataLayout.size
            drawText(
                textLayoutResult = emptyDataLayout,
                color = dataColor,
                topLeft = Offset(
                    x = size.width / 2f - emptyTextSize.width / 2f,
                    y = size.height / 2f - emptyTextSize.height
                )
            )
            return@Canvas
        }

        val markerSizePx = markerSize.toPx()
        val graphGapPx = graphGap.toPx()
        val graphLeft = graphGapPx + axisOffsetX
        val graphWidth = size.width - graphLeft - graphGapPx
        val canvasPoints = points.map {
            val x = graphLeft + graphWidth * it.first
            val y = (axisOffsetY * it.second.avgAnswerTime / secondsOnTask)
                .coerceAtMost(axisOffsetY - markerSizePx / 2f)
            Offset(x, y)
        }

        drawVerticalLines(canvasPoints, axisOffsetY, gridThick, gridColor, dashLength)

        if (isLandscape) {
            val pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 4.dp.toPx()))
            for (i in 0..4) {
                val offsetY = i * axisOffsetY / 4

                drawLine(
                    color = gridColor,
                    start = Offset(axisOffsetX, offsetY),
                    end = Offset(size.width, offsetY),
                    strokeWidth = gridThick.toPx(),
                    pathEffect = pathEffect
                )
            }
        }


        drawGraph(canvasPoints, axisOffsetY, lineThick, lineColor)

        val textGapPx = textGap.toPx()
        canvasPoints.forEachIndexed { index, offset ->
            drawRect(
                color = lineColor,
                topLeft = Offset(
                    x = offset.x - markerSizePx / 2f,
                    y = offset.y - markerSizePx / 2f
                ),
                size = Size(markerSizePx, markerSizePx)
            )

            if (index % 3 != 0 && index != canvasPoints.lastIndex) return@forEachIndexed

            val textPoint = textOnGraph[index].first
            val textPointLayout = textMeasurer.measure(textPoint, textStyle)
            val textPointOffsetY = offset.y - textPointLayout.size.height - textGapPx
            val textOffset = when (index) {
                0 -> Offset(
                    x = offset.x + textGapPx,
                    y = textPointOffsetY
                )

                stat.lastIndex -> Offset(
                    x = offset.x - textPointLayout.size.width,
                    y = textPointOffsetY
                )

                else -> Offset(
                    x = offset.x - textPointLayout.size.width / 2f,
                    y = textPointOffsetY
                )
            }
            drawText(
                textLayoutResult = textPointLayout,
                color = dataColor,
                topLeft = textOffset
            )

            if (shouldShowVertical(index, canvasPoints.lastIndex)) {
                val textAxisX = textOnGraph[index].second
                val textAxisXLayout = textMeasurer.measure(textAxisX, textStyle)
                drawText(
                    textLayoutResult = textAxisXLayout,
                    color = dataColor,
                    topLeft = Offset(
                        x = offset.x - textAxisXLayout.size.width / 2f,
                        y = size.height - textAxisXLayout.size.height
                    )
                )
            }
        }
    }
}

context(scope: DrawScope)
private fun drawGraph(
    canvasPoints: List<Offset>,
    axisOffsetY: Float,
    lineThick: Dp,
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
            lineTo(canvasPoints.last().x, axisOffsetY)
            lineTo(canvasPoints.first().x, axisOffsetY)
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

        val lineThickPx = lineThick.toPx()
        drawPath(
            path = linePath,
            color = lineColor,
            style = Stroke(width = lineThickPx)
        )
    }
}

context(scope: DrawScope)
private fun drawAxis(axisOffsetX: Float, axisOffsetY: Float, axisThick: Dp, axisColor: Color) {
    with(scope) {
        val axisThickPx = axisThick.toPx()
        drawLine(
            color = axisColor,
            start = Offset(axisOffsetX, axisOffsetY),
            end = Offset(axisOffsetX, 0f),
            strokeWidth = axisThickPx
        )
        drawLine(
            color = axisColor,
            start = Offset(axisOffsetX, axisOffsetY),
            end = Offset(size.width, axisOffsetY),
            strokeWidth = axisThickPx
        )
    }
}

context(scope: DrawScope)
private fun drawVerticalLines(
    canvasPoints: List<Offset>,
    axisOffsetY: Float,
    gridThick: Dp,
    gridColor: Color,
    dashLength: Dp
) {
    with(scope) {
        val dashIntervalPx = dashLength.toPx()
        val gridThickPx = gridThick.toPx()
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashIntervalPx, dashIntervalPx))
        canvasPoints.forEachIndexed { index, offset ->
            if (shouldShowVertical(index, canvasPoints.lastIndex)) {
                drawLine(
                    color = gridColor,
                    start = Offset(offset.x, axisOffsetY),
                    end = Offset(offset.x, offset.y),
                    strokeWidth = gridThickPx,
                    pathEffect = pathEffect
                )
            }
        }
    }
}

private fun shouldShowVertical(curIndex: Int, lastIndex: Int): Boolean {
    return curIndex % 6 == 0 || curIndex == lastIndex
}