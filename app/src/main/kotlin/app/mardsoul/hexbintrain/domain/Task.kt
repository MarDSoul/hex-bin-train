package app.mardsoul.hexbintrain.domain

data class Task(
    val taskType: TaskType,
    val expression: String,
    val answer: String,
    val answerType: ValueType
)
