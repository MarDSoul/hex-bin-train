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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.components.GraphColors
import app.mardsoul.hexbintrain.presentation.components.GraphDimens
import app.mardsoul.hexbintrain.presentation.components.GraphGeometry
import app.mardsoul.hexbintrain.presentation.components.drawAxis
import app.mardsoul.hexbintrain.presentation.components.drawAxisYText
import app.mardsoul.hexbintrain.presentation.components.drawGraph
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireUiState
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape
import kotlinx.datetime.LocalDate

@Composable
fun StatEntireCard(
    statCard: EntireUiState.StatCard,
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
                SmallStatGraph(
                    stat = statCard.stat,
                    secondsOnTask = statCard.secondsOnTask,
                    modifier = Modifier.padding(appDimensions.dp_12)
                )
            }

            Button(
                onClick = navigateToStat,
                modifier = Modifier.fillMaxWidth(if (isLandscape) 0.8f else 0.4f),
                shape = MaterialTheme.shapes.small
            ) {
                Text(stringResource(R.string.btn_statistic))
            }
        }
    }
}

@Composable
private fun SmallStatGraph(
    stat: List<Pair<LocalDate, Float>>,
    secondsOnTask: Int,
    modifier: Modifier = Modifier
) {
    val statSize = stat.size
    val points = stat
        .mapIndexed { index, value ->
            val x = if (statSize <= 1) 0.5f else index.toFloat() / (statSize - 1)
            x to value.second
        }

    val graphColors =
        GraphColors(
            graphColor = MaterialTheme.colorScheme.primary,
            dataColor = MaterialTheme.colorScheme.onSurface
        )

    val graphDimens = GraphDimens.create(statSize)

    val textMeasurer = rememberTextMeasurer()
    val textStyle = MaterialTheme.typography.labelSmall.copy(textAlign = TextAlign.End)
    val graphName = stringResource(R.string.txt_avg_response_time)
    val zeroLabel = "0"
    val maxLabel = secondsOnTask.toString()
    val emptyText = stringResource(R.string.txt_no_data)

    Canvas(modifier = modifier) {
        val graphDimensPx = graphDimens.getPx()
        val graphGeometry = GraphGeometry.calc(
            textMeasurer = textMeasurer,
            textXExample = maxLabel,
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

        drawAxisYText(
            textMeasurer = textMeasurer,
            textAndYOffset = listOf(zeroLabel to 0f, maxLabel to size.height),
            axisX = graphGeometry.axisStartX,
            textGap = graphDimensPx.axisGap,
            textColor = graphColors.dataColor,
            textStyle = textStyle
        )

        val graphNameLayout = textMeasurer.measure(graphName, textStyle)
        drawText(
            textLayoutResult = graphNameLayout,
            color = graphColors.dataColor,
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
                color = graphColors.dataColor,
                topLeft = Offset(
                    x = size.width / 2f - emptyTextSize.width / 2f,
                    y = size.height / 2f - emptyTextSize.height
                )
            )
            return@Canvas
        }

        val canvasPoints = points.map {
            val x = graphGeometry.graphStartX + graphGeometry.graphWidth * it.first
            val y = (graphGeometry.axisBottomY * it.second / secondsOnTask)
                .coerceAtMost(graphGeometry.axisBottomY - graphDimensPx.markerSize / 2f)
            Offset(x, y)
        }

        drawGraph(
            canvasPoints = canvasPoints,
            bottomY = graphGeometry.axisBottomY,
            lineThick = graphDimensPx.graphThick,
            lineColor = graphColors.graphColor
        )

        canvasPoints.forEach {
            drawRect(
                color = graphColors.graphColor,
                topLeft = Offset(
                    x = it.x - graphDimensPx.markerSize / 2f,
                    y = it.y - graphDimensPx.markerSize / 2f
                ),
                size = Size(graphDimensPx.markerSize, graphDimensPx.markerSize)
            )
        }
    }
}