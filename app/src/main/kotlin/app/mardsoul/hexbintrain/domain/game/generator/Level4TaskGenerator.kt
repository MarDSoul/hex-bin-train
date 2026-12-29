package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import kotlin.uuid.Uuid

class Level4TaskGenerator : TaskGenerator() {
    private val taskTypes: List<TaskType.LogicalOp> = TaskType.LogicalOp.entries
    private val valueTypes: List<ValueType> = ValueType.entries

    override fun generateTask(): Task {
        val value1 = random.nextBits(8)
        val value2 = random.nextBits(8)

        val taskType = taskTypes.random(random)
        val expression =
            if (taskType == TaskType.LogicalOp.NOT) {
                val valueRadix = genRandomRadix()
                "${taskType.name}\n${getStrByRadix(value1, valueRadix, true)}"
            } else {
                val value1Radix = genRandomRadix()
                val value2Radix = genRandomRadix()
                val value1Str = getStrByRadix(value1, value1Radix, true)
                val value2Str = getStrByRadix(value2, value2Radix, true)
                "${value1Str}\n${taskType.name}\n${value2Str}"
            }
        val answerRaw =
            when (taskType) {
                TaskType.LogicalOp.AND -> value1.and(value2)
                TaskType.LogicalOp.OR -> value1.or(value2)
                TaskType.LogicalOp.XOR -> value1.xor(value2)
                TaskType.LogicalOp.NOT -> value1.inv() and 0xFF
            }
        val answerRadix = genRandomRadix()
        val (answer, answerType) =
            when (answerRadix) {
                ValueType.BIN -> getStrByRadix(answerRaw, answerRadix) to ValueType.BIN
                ValueType.HEX -> getStrByRadix(answerRaw, answerRadix) to ValueType.HEX
            }

        return Task(
            id = Uuid.random(),
            taskType = taskType,
            expression = expression,
            answer = answer,
            answerType = answerType
        )
    }

    private fun genRandomRadix(): ValueType {
        return valueTypes.random(random)
    }

    private fun getStrByRadix(
        value: Int,
        valueType: ValueType,
        isByNibbles: Boolean = false
    ): String {
        return when (valueType) {
            ValueType.BIN -> if (isByNibbles) value.toBinByNibblesStr() else value.toBinStr()
            ValueType.HEX -> value.toHexStr()
        }
    }
}