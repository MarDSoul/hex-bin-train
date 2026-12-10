package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.domain.checker.AnswerChecker
import app.mardsoul.hexbintrain.domain.generator.TaskGenerator
import app.mardsoul.hexbintrain.domain.generator.TaskGeneratorFactory
import app.mardsoul.hexbintrain.domain.progress.GameProgressRepository
import app.mardsoul.hexbintrain.domain.progress.LevelProgress
import app.mardsoul.hexbintrain.domain.progress.LevelProgressProvider
import app.mardsoul.hexbintrain.domain.statistic.DailyStat
import app.mardsoul.hexbintrain.domain.statistic.StatisticRepository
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
    private val gameProgressRepository: GameProgressRepository,
    private val statisticRepository: StatisticRepository,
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
        val dailyScore = gameProgressRepository.dailyScore.first()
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
            statisticRepository.saveStat(dailyStat)
            gameProgressRepository.clearDailyStat()
            gameProgressRepository.addScore(score)
        } else {
            gameProgressRepository.addScore(score)
        }
    }

    @Suppress("Unused") //TODO: update in 0.3.0 with more levels
    suspend fun goToNextLevel() {
        val curIndex = GameLevel.entries.indexOf(levelProgress.value.curLevel)
        val nextLevel = GameLevel.entries[curIndex + 1] //TODO: exclude IOOBE
        gameProgressRepository.setLevel(nextLevel)
        taskGenerator = taskGeneratorFactory.create(nextLevel)
        startNewTask()
    }

    companion object {
        private const val WRONG_PENALTY = 2
    }
}