package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import kotlin.uuid.Uuid

class Level2TaskGenerator : TaskGenerator() {
    private val taskTypes: List<TaskType.LogicalOp> = TaskType.LogicalOp.entries
        .filter { it != TaskType.LogicalOp.NOT }

    override fun generateTask(): Task {
        val value1 = random.nextBits(8)
        val value2 = random.nextBits(8)

        val taskType = taskTypes.random(random)
        val expression =
            "${value1.toBinByNibblesStr()}\n${taskType.name}\n${value2.toBinByNibblesStr()}"
        val answer =
            when (taskType) {
                TaskType.LogicalOp.AND -> value1.and(value2)
                TaskType.LogicalOp.OR -> value1.or(value2)
                TaskType.LogicalOp.XOR -> value1.xor(value2)
                TaskType.LogicalOp.NOT -> throw IllegalStateException("Unsupported task type: $taskType")
            }.toBinStr()

        return Task(
            id = Uuid.random(),
            taskType = taskType,
            expression = expression,
            answer = answer,
            answerType = ValueType.BIN
        )
    }
}