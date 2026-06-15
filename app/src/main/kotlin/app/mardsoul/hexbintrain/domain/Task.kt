package app.mardsoul.hexbintrain.domain

data class Task(
    val originalValue: Int,
    val presentationType: ValueType,
    val answerType: ValueType
)
