package app.mardsoul.hexbintrain.presentation.screens.level

import app.mardsoul.hexbintrain.domain.ValueType

data class LevelUiState(
    val taskNumber: String,
    val taskType: ValueType,
    val keyboardType: ValueType,
)
