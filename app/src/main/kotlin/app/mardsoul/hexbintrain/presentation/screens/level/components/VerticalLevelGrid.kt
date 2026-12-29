package app.mardsoul.hexbintrain.presentation.screens.level.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints

@Suppress("SpellCheckingInspection")
@Composable
fun VerticalLevelGrid(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        val availableHeight = constraints.maxHeight
        val availableWidth = constraints.maxWidth

        val maxItemHeight = measurables.maxOf { it.maxIntrinsicHeight(availableWidth) }
        val itemsPerColumn = availableHeight / maxItemHeight
        val columnCounts = (measurables.size + itemsPerColumn - 1) / itemsPerColumn
        val maxItemWidth = availableWidth / columnCounts

        val placeables = measurables.map {
            it.measure(
                Constraints(
                    minWidth = maxItemWidth,
                    maxWidth = maxItemWidth,
                    minHeight = maxItemHeight,
                    maxHeight = maxItemHeight
                )
            )
        }

        layout(availableWidth, availableHeight) {
            val startY = (availableHeight - maxItemHeight * itemsPerColumn) / 2
            placeables.chunked(itemsPerColumn).forEachIndexed { columnIndex, placeables ->
                placeables.forEachIndexed { rowIndex, placeable ->
                    placeable.place(
                        x = columnIndex * maxItemWidth,
                        y = startY + rowIndex * maxItemHeight
                    )
                }
            }
        }
    }
}