package app.mardsoul.hexbintrain.domain

import kotlin.random.Random

abstract class TaskGenerator {
    protected val random: Random = Random.Default
    abstract fun generateTask(): Task
}