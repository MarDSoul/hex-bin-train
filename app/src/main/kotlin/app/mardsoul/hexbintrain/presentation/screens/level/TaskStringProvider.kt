package app.mardsoul.hexbintrain.presentation.screens.level

import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.domain.TaskType
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class TaskDescIdProvider @Inject constructor() {
    fun getTaskDescription(taskType: TaskType): Int {
        return when (taskType) {
            TaskType.BIN_TO_HEX -> R.string.td_bin_to_hex
            TaskType.HEX_TO_BIN -> R.string.td_hex_to_bin
        }
    }
}