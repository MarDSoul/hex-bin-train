package app.mardsoul.hexbintrain.domain.game.generator

import app.mardsoul.hexbintrain.domain.game.Task
import kotlin.random.Random

abstract class TaskGenerator {
    protected val random: Random = Random.Default
    abstract fun generateTask(): Task
}