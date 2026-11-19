package app.mardsoul.hexbintrain.domain

import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject

@ViewModelScoped
class AnswerChecker @Inject constructor() {
    fun checkAnswer(task: Task, userInput: CharArray): Boolean{
        return true
    }
}