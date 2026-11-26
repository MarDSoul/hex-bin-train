package app.mardsoul.hexbintrain.domain.checker

import android.util.Log
import app.mardsoul.hexbintrain.domain.Task
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class AnswerChecker @Inject constructor() {
    fun checkAnswer(task: Task, userInput: CharArray): Boolean {
        Log.d(
            "AnswerChecker:checkAnswer",
            "task.answer: ${task.answer}; userInput: ${userInput.concatToString()}"
        )
        return task.answer == userInput.concatToString()
    }
}