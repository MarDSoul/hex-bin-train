package app.mardsoul.hexbintrain.presentation.screens.game

import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.model.GameLevel

fun TaskType.getDescRes(): Int {
    return when (this) {
        TaskType.BIN_TO_HEX -> R.string.td_bin_to_hex
        TaskType.HEX_TO_BIN -> R.string.td_hex_to_bin
    }
}

fun GameLevel.getNameRes(): Int {
    return when (this) {
        GameLevel.LEVEL_1 -> R.string.ln_level_1
    }
}