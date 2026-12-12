package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.domain.game.GameTimer
import app.mardsoul.hexbintrain.domain.game.Task
import app.mardsoul.hexbintrain.domain.game.checker.AnswerChecker
import app.mardsoul.hexbintrain.domain.game.generator.TaskGenerator
import app.mardsoul.hexbintrain.domain.game.generator.TaskGeneratorFactory
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepo
import app.mardsoul.hexbintrain.domain.progress.LevelProgress
import app.mardsoul.hexbintrain.domain.progress.LevelProgressProvider
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatRepo
import app.mardsoul.hexbintrain.domain.utils.getCurLocalDate
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject

@ViewModelScoped
class GameUseCase @Inject constructor(
    levelProgressProvider: LevelProgressProvider,
    private val gameProgressRepo: GameProgressRepo,
    private val statRepo: StatRepo,
    private val taskGeneratorFactory: TaskGeneratorFactory,
    private val answerChecker: AnswerChecker,
    private val gameTimer: GameTimer
) {
    private var taskGenerator: TaskGenerator
    val levelProgress: StateFlow<LevelProgress> = levelProgressProvider.progress
    val curTask: StateFlow<Task?>
        field = MutableStateFlow(null)
    val remainingTime: Flow<Int> = gameTimer.remainingTime

    init {
        val curLevel = levelProgress.value.curLevel
        taskGenerator = taskGeneratorFactory.create(curLevel)
        startNewTask()
    }

    suspend fun submitAnswer(answer: CharArray): Boolean {
        val isAnswerCorrect = answerChecker.checkAnswer(curTask.value!!, answer)
        if (isAnswerCorrect) {
            addScore(gameTimer.remainingTime())
            startNewTask()
            return true
        } else {
            gameTimer.decrease(WRONG_PENALTY)
            return false
        }
    }

    suspend fun skipTask() {
        addScore(0)
        startNewTask()
    }

    private fun startNewTask() {
        val task = taskGenerator.generateTask()
        curTask.value = task
        gameTimer.start(levelProgress.value.curLevel.secondsOnTask.toInt())
    }

    private val scoreMutex = Mutex()
    private suspend fun addScore(score: Int) = scoreMutex.withLock {
        val dailyScore = gameProgressRepo.dailyScore.first()
        val isDateDiff = getCurLocalDate() != dailyScore.date
        if (isDateDiff) {
            val dailyStat = dailyScore.scoreByLevel
                .mapValues { (_, value) ->
                    DailyStat(
                        date = dailyScore.date,
                        attempts = value.attempts,
                        score = value.score
                    )
                }
            statRepo.saveStat(dailyStat)
            gameProgressRepo.clearDailyStat()
            gameProgressRepo.addScore(score)
        } else {
            gameProgressRepo.addScore(score)
        }
    }

    @Suppress("Unused") //TODO: update in 0.3.0 with more levels
    suspend fun goToNextLevel() {
        val curIndex = GameLevel.entries.indexOf(levelProgress.value.curLevel)
        val nextLevel = GameLevel.entries[curIndex + 1] //TODO: exclude IOOBE
        gameProgressRepo.setLevel(nextLevel)
        taskGenerator = taskGeneratorFactory.create(nextLevel)
        startNewTask()
    }

    companion object {
        private const val WRONG_PENALTY = 2
    }
}