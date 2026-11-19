package app.mardsoul.hexbintrain.domain

import kotlin.random.Random

abstract class TaskGenerator {
    protected abstract val random: Random
    abstract fun generateTask(): Task
}