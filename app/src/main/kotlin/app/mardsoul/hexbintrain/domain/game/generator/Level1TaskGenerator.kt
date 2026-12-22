package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import kotlin.uuid.Uuid

class Level1TaskGenerator : TaskGenerator() {
    private val taskTypes: List<TaskType.Conversion> = TaskType.Conversion.entries

    override fun generateTask(): Task {
        val value = random.nextBits(8)

        val taskType = taskTypes.random(random)
        val (expression, answer, answerType) =
            when (taskType) {
                TaskType.Conversion.BIN_TO_HEX -> Triple(
                    value.toBinByNibblesStr(),
                    value.toHexStr(),
                    ValueType.HEX
                )

                TaskType.Conversion.HEX_TO_BIN -> Triple(
                    value.toHexStr(),
                    value.toBinStr(),
                    ValueType.BIN
                )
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