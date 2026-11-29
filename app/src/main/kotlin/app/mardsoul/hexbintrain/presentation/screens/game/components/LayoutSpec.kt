package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.runtime.Immutable
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.unit.Dp
import app.mardsoul.hexbintrain.presentation.theme.AppDimensions

@Immutable
class LayoutSpec private constructor(
    val widthItem: Dp,
    val heightItem: Dp,
    val gapItems: Dp,
    val gapGroups: Dp,
    val gapRows: Dp
) {
    context(measureScope: MeasureScope)
    fun widthPx(): Int = with(measureScope) { widthItem.roundToPx() }

    context(measureScope: MeasureScope)
    fun heightPx(): Int = with(measureScope) { heightItem.roundToPx() }

    context(measureScope: MeasureScope)
    fun gapItemsPx(): Int = with(measureScope) { gapItems.roundToPx() }

    context(measureScope: MeasureScope)
    fun gapGroupsPx(): Int = with(measureScope) { gapGroups.roundToPx() }

    context(measureScope: MeasureScope)
    fun gapRowsPx(): Int = with(measureScope) { gapRows.roundToPx() }

    companion object {
        fun getLayoutSpec(amountOfItems: Int, dimensions: AppDimensions): LayoutSpec {
            return if (amountOfItems <= 4) {
                LayoutSpec(
                    widthItem = dimensions.dp_44,
                    heightItem = dimensions.dp_52,
                    gapItems = dimensions.dp_4,
                    gapGroups = dimensions.dp_12,
                    gapRows = dimensions.dp_4
                )
            } else {
                LayoutSpec(
                    widthItem = dimensions.dp_40,
                    heightItem = dimensions.dp_52,
                    gapItems = dimensions.dp_2,
                    gapGroups = dimensions.dp_8,
                    gapRows = dimensions.dp_4
                )
            }
        }
    }
}