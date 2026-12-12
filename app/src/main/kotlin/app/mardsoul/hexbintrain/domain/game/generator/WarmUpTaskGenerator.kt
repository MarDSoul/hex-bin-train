package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.TaskType
import app.mardsoul.hexbintrain.domain.game.ValueType
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject
import kotlin.uuid.Uuid

@ViewModelScoped
class WarmUpTaskGenerator @Inject constructor() : TaskGenerator() {

    override fun generateTask(): Task {
        val value = random.nextBits(4)
        val bin = value.toString(radix = 2)
            .padStart(4, '0')
        val hex = value.toString(radix = 16)
            .padStart(1, '0')
            .uppercase()
        val taskType = TaskType.entries.random(random)
        val (expression, answer, answerType) =
            when (taskType) {
                TaskType.BIN_TO_HEX -> Triple(bin, hex, ValueType.HEX)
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