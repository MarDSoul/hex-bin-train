package app.mardsoul.hexbintrain.presentation.screens.level

import androidx.lifecycle.ViewModel
import app.mardsoul.hexbintrain.domain.ValueType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LevelViewModel @Inject constructor() : ViewModel() {
    private val _levelUiState = MutableStateFlow(LevelUiState(
        taskNumber = "1010",
        taskType = ValueType.BIN,
        keyboardType = ValueType.HEX
    ))
    val levelUiState = _levelUiState.asStateFlow()
}