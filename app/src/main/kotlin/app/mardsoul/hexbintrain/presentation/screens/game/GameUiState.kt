package app.mardsoul.hexbintrain.presentation.screens.game

import androidx.annotation.StringRes
import androidx.compose.runtime.Stable
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.utils.getDescRes
import app.mardsoul.hexbintrain.presentation.utils.getNameRes

@Stable
data class TaskUiState(
    @StringRes val description: Int = TaskType.Conversion.BIN_TO_HEX.getDescRes(),
    val task: String = "0000 0000",
    val keyboardType: ValueType = ValueType.HEX
)

@Stable
data class UserInputUiState(
    val characters: CharArray = charArrayOf(),
    val currentPosition: Int = 0
) {
    val isSubmitEnabled = characters.all { it != '\u0000' }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as UserInputUiState

        if (currentPosition != other.currentPosition) return false
        if (!characters.contentEquals(other.characters)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = currentPosition
        result = 31 * result + characters.contentHashCode()
        return result
    }
}

@Stable
data class LevelProgressUiState(
    @StringRes val levelName: Int = GameLevel.LEVEL_1.getNameRes(),
    val curScore: Int = 0,
    val scoreNextLevel: Int = 1024,
) {
    val progress: Float
        get() = (curScore / scoreNextLevel.toFloat()).coerceAtMost(1f)

    val isLevelAvailable: Boolean = curScore >= scoreNextLevel
}