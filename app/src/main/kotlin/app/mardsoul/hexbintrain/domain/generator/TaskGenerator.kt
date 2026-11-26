package app.mardsoul.hexbintrain.domain.generator

import app.mardsoul.hexbintrain.domain.Task
import kotlin.random.Random

abstract class TaskGenerator {
    protected val random: Random = Random.Default
    abstract fun generateTask(): Task
}