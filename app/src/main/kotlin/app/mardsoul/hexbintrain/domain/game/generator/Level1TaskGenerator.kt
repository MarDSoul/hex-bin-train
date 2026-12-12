package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import kotlin.uuid.Uuid

class Level1TaskGenerator : TaskGenerator() {

    override fun generateTask(): Task {
        val value = random.nextBits(8)
        val bin = value.toString(radix = 2)
            .padStart(8, '0')
        val binEx = bin
            .chunked(4)
            .joinToString(" ")
        val hex = value.toString(radix = 16)
            .padStart(2, '0')
            .uppercase()
        val taskType = TaskType.entries.random(random)
        val (expression, answer, answerType) =
            when (taskType) {
                TaskType.BIN_TO_HEX -> Triple(binEx, hex, ValueType.HEX)
                TaskType.HEX_TO_BIN -> Triple(hex, bin, ValueType.BIN)
            }
        return Task(
            id = Uuid.random(),
            taskType = taskType,
            expression = expression,
            answer = answer,
            answerType = answerType
        )
    }
}