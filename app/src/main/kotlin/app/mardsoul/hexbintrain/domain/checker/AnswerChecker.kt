package app.mardsoul.hexbintrain.domain.checker

import app.mardsoul.hexbintrain.domain.Task
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class AnswerChecker @Inject constructor() {
    fun checkAnswer(task: Task, userInput: CharArray): Boolean {
        return task.answer == userInput.concatToString()
    }
}