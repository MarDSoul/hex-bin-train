package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import kotlin.uuid.Uuid

class Level3TaskGenerator : TaskGenerator() {
    private val taskTypes: List<TaskType.LogicalOp> = TaskType.LogicalOp.entries

    override fun generateTask(): Task {
        val value1 = random.nextBits(8)
        val value2 = random.nextBits(8)

        val taskType = taskTypes.random(random)
        val expression =
            if (taskType == TaskType.LogicalOp.NOT) {
                "${taskType.name}\n${value1.toHexStr()}"
            } else {
                "${value1.toHexStr()}\n${taskType.name}\n${value2.toHexStr()}"
            }
        val answer =
            when (taskType) {
                TaskType.LogicalOp.AND -> value1.and(value2)
                TaskType.LogicalOp.OR -> value1.or(value2)
                TaskType.LogicalOp.XOR -> value1.xor(value2)
                TaskType.LogicalOp.NOT -> value1.inv() and 0xFF
            }.toHexStr()

        return Task(
            id = Uuid.random(),
            taskType = taskType,
            expression = expression,
            answer = answer,
            answerType = ValueType.HEX
        )
    }
}