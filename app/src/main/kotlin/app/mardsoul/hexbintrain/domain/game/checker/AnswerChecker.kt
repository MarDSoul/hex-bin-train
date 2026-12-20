package app.mardsoul.hexbintrain.domain.game.checker

import app.mardsoul.hexbintrain.domain.game.Task
import javax.inject.Inject

class AnswerChecker @Inject constructor() {
    fun checkAnswer(task: Task, userInput: CharArray): Boolean {
        return task.answer == userInput.concatToString()
    }
}