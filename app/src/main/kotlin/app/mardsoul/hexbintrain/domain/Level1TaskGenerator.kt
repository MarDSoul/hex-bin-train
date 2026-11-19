package app.mardsoul.hexbintrain.domain

import kotlin.random.Random

class Level1TaskGenerator : TaskGenerator() {
    override val random: Random = Random.Default

    override fun generateTask(): Task {
        val value = random.nextBits(4)
        val bin = value.toString(radix = 2).padStart(4, '0')
        val hex = value.toString(radix = 16).padStart(1, '0')
        val taskType = TaskType.entries.random(random)
        val (expression, answer, answerType) =
            when (taskType) {
                TaskType.BIN_TO_HEX -> Triple(bin, hex, ValueType.HEX)
                TaskType.HEX_TO_BIN -> Triple(hex, bin, ValueType.BIN)
            }
        return Task(
            taskType = taskType,
            expression = expression,
            answer = answer,
            answerType = answerType
        )
    }
}