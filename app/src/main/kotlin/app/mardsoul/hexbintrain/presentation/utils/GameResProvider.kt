package app.mardsoul.hexbintrain.presentation.utils

import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.model.GameLevel

fun GameLevel.getNameRes(): Int {
    return when (this) {
        GameLevel.LEVEL_1 -> R.string.ln_level_1
        GameLevel.LEVEL_2 -> R.string.ln_level_2
        GameLevel.LEVEL_3 -> R.string.ln_level_3
        GameLevel.LEVEL_4 -> R.string.ln_level_4
    }
}

fun GameLevel.getDescRes(): Int {
    return when (this) {
        GameLevel.LEVEL_1 -> R.string.ld_level_1
        GameLevel.LEVEL_2 -> R.string.ld_level_2
        GameLevel.LEVEL_3 -> R.string.ld_level_3
        GameLevel.LEVEL_4 -> R.string.ln_level_4
    }
}