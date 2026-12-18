package app.mardsoul.hexbintrain.domain.game

import kotlin.uuid.Uuid

data class Task(
    private val id: Uuid, //for using in StateFlow
    val taskType: TaskType,
    val expression: String,
    val answer: String,
    val answerType: ValueType
)
