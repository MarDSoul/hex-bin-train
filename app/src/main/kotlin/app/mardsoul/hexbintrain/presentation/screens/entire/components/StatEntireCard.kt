package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import kotlinx.datetime.LocalDate

@Composable
fun StatEntireCard(
    stat: Map<LocalDate, Float>,
    secondsOnTask: Int,
    navigateToStat: () -> Unit,
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_stat,
        titleStyle = MaterialTheme.typography.titleLarge,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = MaterialTheme.shapes.medium
            ) {
                StatGraph(
                    stat = stat,
                    secondsOnTask = secondsOnTask,
                    modifier = Modifier
                        .padding(appDimensions.dp_12)
                )
            }

            Button(
                onClick = navigateToStat,
                modifier = Modifier.fillMaxWidth(0.4f),
                shape = MaterialTheme.shapes.small
            ) {
                Text(stringResource(R.string.btn_statistic))
            }
        }
    }
}

@Composable
private fun StatGraph(
    stat: Map<LocalDate, Float>,
    secondsOnTask: Int,
    modifier: Modifier = Modifier
) {
    val sortedStat = remember(stat) {
        stat
            .toSortedMap() //TODO: move sorted function to ViewModel layer
            .values
            .toList()
            .takeLast(30)
    }
    val statSize = sortedStat.size
    val points = sortedStat
        .mapIndexed { index, value ->
            val x = if (statSize <= 1) 0.5f else index.toFloat() / (statSize - 1)
            x to value
        }

    val lineColor = MaterialTheme.colorScheme.primary
    val axisColor = MaterialTheme.colorScheme.onSurface

    val lineThick = appDimensions.dp_2
    val axisThick = appDimensions.dp_1
    val markerSize = when {
        statSize == 1 -> appDimensions.dp_8
        statSize <= 15 -> appDimensions.dp_6
        else -> appDimensions.dp_4
    }
    val axisGap = appDimensions.dp_4
    val graphGap = appDimensions.dp_8

    val textMeasurer = rememberTextMeasurer()
    val textStyle = MaterialTheme.typography.labelSmall.copy(textAlign = TextAlign.End)
    val graphName = stringResource(R.string.txt_avg_response_time)
    val zeroLabel = "0"
    val maxLabel = secondsOnTask.toString()
    val emptyText = stringResource(R.string.txt_no_data)

    Canvas(modifier = modifier) {
        val zeroLayout = textMeasurer.measure(zeroLabel, textStyle)
        drawText(
            textLayoutResult = zeroLayout,
            color = axisColor,
            topLeft = Offset(0f, 0f)
        )
        val maxLayout = textMeasurer.measure(maxLabel, textStyle)
        drawText(
            textLayoutResult = maxLayout,
            color = axisColor,
            topLeft = Offset(0f, size.height - maxLayout.size.height)
        )

        val axisGapPx = axisGap.toPx()
        val axisLabelWidth = maxOf(zeroLayout.size.width, maxLayout.size.width).toFloat()
        val axisOffsetX = axisLabelWidth + axisGapPx
        val axisThickPx = axisThick.toPx()
        drawLine(
            color = axisColor,
            start = Offset(axisOffsetX, size.height),
            end = Offset(axisOffsetX, 0f),
            strokeWidth = axisThickPx
        )
        drawLine(
            color = axisColor,
            start = Offset(axisOffsetX, size.height),
            end = Offset(size.width, size.height),
            strokeWidth = axisThickPx
        )

        val graphNameLayout = textMeasurer.measure(graphName, textStyle)
        drawText(
            textLayoutResult = graphNameLayout,
            color = axisColor,
            topLeft = Offset(
                x = size.width - graphNameLayout.size.width,
                y = 0f
            )
        )

        if (points.isEmpty()) {
            val emptyDataLayout = textMeasurer.measure(emptyText, textStyle)
            val emptyTextSize = emptyDataLayout.size
            drawText(
                textLayoutResult = emptyDataLayout,
                color = axisColor,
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
            val y = (size.height * it.second / secondsOnTask)
                .coerceAtMost(size.height - markerSizePx / 2f)
            Offset(x, y)
        }

        canvasPoints.forEach {
            drawRect(
                color = lineColor,
                topLeft = Offset(
                    x = it.x - markerSizePx / 2f,
                    y = it.y - markerSizePx / 2f
                ),
                size = Size(markerSizePx, markerSizePx)
            )
        }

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
            lineTo(canvasPoints.last().x, size.height)
            lineTo(canvasPoints.first().x, size.height)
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
            style = Stroke(
                width = lineThickPx
            )
        )
    }
}