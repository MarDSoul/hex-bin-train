package app.mardsoul.hexbintrain.presentation.screens.game

import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.game.TaskType

fun TaskType.getDescRes(): Int {
    return when (this) {
        TaskType.Conversion.BIN_TO_HEX -> R.string.td_bin_to_hex
        TaskType.Conversion.HEX_TO_BIN -> R.string.td_hex_to_bin
        is TaskType.LogicalOp -> R.string.td_log_op
    }
}