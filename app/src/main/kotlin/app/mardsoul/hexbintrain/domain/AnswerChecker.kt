package app.mardsoul.hexbintrain.domain

import android.util.Log
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class AnswerChecker @Inject constructor() {
    fun checkAnswer(task: Task, userInput: CharArray): Boolean {
        Log.d(
            "AnswerChecker:checkAnswer",
            "task.answer: ${task.answer}; userInput: ${userInput.concatToString().lowercase()}"
        )
        return task.answer == userInput.concatToString().lowercase()
    }
}