package app.mardsoul.hexbintrain.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Immutable
class GraphDimens private constructor(
    private val graphThick: Dp,
    private val lineThick: Dp,
    private val markerSize: Dp,
    private val axisGap: Dp,
    private val graphXGap: Dp,
    private val dashLength: Dp? = null
) {
    context(scope: DrawScope)
    fun getPx(): GraphDimensPx = with(scope) {
        GraphDimensPx(
            graphThick.toPx(),
            lineThick.toPx(),
            markerSize.toPx(),
            axisGap.toPx(),
            graphXGap.toPx(),
            dashLength = dashLength?.toPx()
        )
    }

    companion object {
        @Composable
        fun create(statSize: Int, hasGrid: Boolean = false): GraphDimens {
            val dashLength = if (hasGrid) appDimensions.dp_4 else null
            return GraphDimens(
                graphThick = appDimensions.dp_2,
                lineThick = appDimensions.dp_1,
                markerSize = when {
                    statSize == 1 -> appDimensions.dp_8
                    statSize <= 15 -> appDimensions.dp_6
                    else -> appDimensions.dp_4
                },
                axisGap = appDimensions.dp_4,
                graphXGap = appDimensions.dp_8,
                dashLength = dashLength
            )
        }
    }
}

@Immutable
class GraphDimensPx(
    val graphThick: Float,
    val lineThick: Float,
    val markerSize: Float,
    val axisGap: Float,
    val graphXGap: Float,
    val dashLength: Float? = null
)