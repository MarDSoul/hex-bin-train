package app.mardsoul.hexbintrain.presentation.screens.stat.components

import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.presentation.components.GraphColors
import app.mardsoul.hexbintrain.presentation.components.GraphDimens
import app.mardsoul.hexbintrain.presentation.components.GraphGeometry
import app.mardsoul.hexbintrain.presentation.components.drawAxis
import app.mardsoul.hexbintrain.presentation.components.drawAxisXText
import app.mardsoul.hexbintrain.presentation.components.drawAxisYText
import app.mardsoul.hexbintrain.presentation.components.drawGraph
import app.mardsoul.hexbintrain.presentation.screens.stat.StatUiState
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import kotlin.math.roundToInt

@Composable
fun StatGraph(
    stat: List<StatUiState.Daily>, //nonempty param, ensure on top StatScreen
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

    val graphColors =
        GraphColors(
            graphColor = MaterialTheme.colorScheme.primary,
            dataColor = MaterialTheme.colorScheme.onBackground
        )

    val graphDimens = GraphDimens.create(statSize, hasGrid = true)

    val textMeasurer = rememberTextMeasurer()
    val textStyle = MaterialTheme.typography.labelSmall.copy(textAlign = TextAlign.Center)
    val zeroLabel = "0"
    val maxLabel = secondsOnTask.toString()
    val textGap = appDimensions.dp_2
    val dateFormatter = LocalDate.Format {
        day(); char('\n'); monthName(MonthNames.ENGLISH_ABBREVIATED)
    }
    val textOnGraph = stat
        .map { "%.2f".format(it.avgAnswerTime) to it.date.format(dateFormatter) }

    Canvas(modifier = modifier) {
        val graphDimensPx = graphDimens.getPx()
        val graphGeometry = GraphGeometry.calc(
            textMeasurer = textMeasurer,
            textXExample = maxLabel,
            textYExample = textOnGraph[0].second,
            textStyle = textStyle,
            axisGap = graphDimensPx.axisGap,
            graphXGap = graphDimensPx.graphXGap
        )

        drawAxis(
            startX = graphGeometry.axisStartX,
            endX = graphGeometry.axisEndX,
            topY = graphGeometry.axisTopY,
            bottomY = graphGeometry.axisBottomY,
            axisThick = graphDimensPx.lineThick,
            axisColor = graphColors.dataColor
        )

        val canvasPoints = points.map {
            val x = graphGeometry.graphStartX + graphGeometry.graphWidth * it.first
            val y = (graphGeometry.axisBottomY * it.second.avgAnswerTime / secondsOnTask)
                .coerceAtMost(graphGeometry.axisBottomY - graphDimensPx.markerSize / 2f)
            Offset(x, y)
        }

        val dashLengthPx = graphDimensPx.dashLength!!
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLengthPx, dashLengthPx))
        val textAndYOffset = mutableListOf<Pair<String, Float>>()
        if (isLandscape) {
            for (i in 0..4) {
                val offsetY = i * graphGeometry.axisBottomY / 4
                val textY = (i * secondsOnTask / 4f).roundToInt().toString()
                drawLine(
                    color = graphColors.gridColor,
                    start = Offset(graphGeometry.axisStartX, offsetY),
                    end = Offset(graphGeometry.axisEndX, offsetY),
                    strokeWidth = graphDimensPx.lineThick,
                    pathEffect = pathEffect
                )
                textAndYOffset.add(textY to offsetY)
            }
        } else {
            textAndYOffset.add(zeroLabel to 0f)
            textAndYOffset.add(maxLabel to graphGeometry.axisBottomY)
        }

        drawAxisYText(
            textMeasurer = textMeasurer,
            textAndYOffset = textAndYOffset,
            axisX = graphGeometry.axisStartX,
            textGap = graphDimensPx.axisGap,
            textColor = graphColors.dataColor,
            textStyle = textStyle
        )

        val textAndXOffset = mutableListOf<Pair<String, Float>>()
        canvasPoints.forEachIndexed { index, offset ->
            if (index % 6 == 0 || index == canvasPoints.lastIndex) {
                drawLine(
                    color = graphColors.gridColor,
                    start = Offset(offset.x, graphGeometry.axisBottomY),
                    end = Offset(offset.x, offset.y),
                    strokeWidth = graphDimensPx.lineThick,
                    pathEffect = pathEffect
                )
                textAndXOffset.add(textOnGraph[index].second to offset.x)
            }
        }

        drawAxisXText(
            textMeasurer = textMeasurer,
            textAndXOffset = textAndXOffset,
            axisY = graphGeometry.axisBottomY,
            textGap = graphDimensPx.axisGap,
            textColor = graphColors.dataColor,
            textStyle = textStyle
        )

        drawGraph(
            canvasPoints = canvasPoints,
            bottomY = graphGeometry.axisBottomY,
            lineThick = graphDimensPx.graphThick,
            lineColor = graphColors.graphColor
        )

        val textGapPx = textGap.toPx()
        canvasPoints.forEachIndexed { index, offset ->
            drawRect(
                color = graphColors.graphColor,
                topLeft = Offset(
                    x = offset.x - graphDimensPx.markerSize / 2f,
                    y = offset.y - graphDimensPx.markerSize / 2f
                ),
                size = Size(graphDimensPx.markerSize, graphDimensPx.markerSize)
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
                color = graphColors.dataColor,
                topLeft = textOffset
            )
        }
    }
}