package app.mardsoul.hexbintrain.presentation

import app.mardsoul.hexbintrain.domain.Task

data class TaskUiState(
    val task: Task = Task(1234)
)
