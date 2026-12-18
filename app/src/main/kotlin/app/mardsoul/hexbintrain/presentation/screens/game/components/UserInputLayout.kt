package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.unit.Constraints
import app.mardsoul.hexbintrain.domain.game.ValueType

@Suppress("SpellCheckingInspection", "ReplaceWithOperatorAssignment")
@Composable
fun UserInputLayout(
    answerType: ValueType,
    layoutSpec: LayoutSpec,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val grouped = when (answerType) {
        ValueType.BIN -> 4
        ValueType.HEX -> 2
    }
    Layout(
        modifier = modifier,
        content = content
    ) { measurables, constraints ->
        val widthItem = layoutSpec.widthPx()
        val heightItem = layoutSpec.heightPx()
        val gapItems = layoutSpec.gapItemsPx()
        val gapGroups = layoutSpec.gapGroupsPx()
        val gapRows = layoutSpec.gapRowsPx()

        val placeables = measurables.map {
            it.measure(Constraints.fixed(widthItem, heightItem))
        }
        val groupWidth = widthItem * grouped + gapItems * (grouped - 1)
        val maxWidth = constraints.maxWidth
        val maxGroupsInRow =
            (maxWidth + gapGroups) / (groupWidth + gapGroups)
        val chunkList = placeables.chunked(grouped)
        val totalGroups = chunkList.size
        val numberOfRows = (totalGroups + maxGroupsInRow - 1) / maxGroupsInRow
        val maxHeight =
            numberOfRows * heightItem + (numberOfRows - 1) * gapRows

        val chunkedRows = chunkList.chunked(maxGroupsInRow)
        val rowWidth = chunkedRows.first().let { row ->
            row.size * groupWidth + (row.size - 1) * gapGroups
        }

        layout(maxWidth, maxHeight) {
            val startX = (maxWidth - rowWidth) / 2
            val cursor = Cursor(startX, 0)
            chunkedRows.forEach {
                placeRow(it, gapItems, gapGroups, cursor)
                cursor.x = startX
                cursor.y = cursor.y + heightItem + gapRows
            }
        }
    }
}

private class Cursor(var x: Int, var y: Int)

@Suppress("ReplaceWithOperatorAssignment")
context(placementScope: Placeable.PlacementScope)
private fun placeGroup(itemList: List<Placeable>, gapItems: Int, cursor: Cursor) {
    with(placementScope) {
        itemList.forEach {
            it.place(cursor.x, cursor.y)
            cursor.x = cursor.x + it.width + gapItems
        }
    }
}

context(placementScope: Placeable.PlacementScope)
private fun placeRow(
    rowList: List<List<Placeable>>,
    gapItems: Int,
    gapGroups: Int,
    cursor: Cursor
) {
    with(placementScope) {
        rowList.forEach { group ->
            placeGroup(group, gapItems, cursor)
            cursor.x = cursor.x - gapItems + gapGroups
        }
    }
}