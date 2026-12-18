package app.mardsoul.hexbintrain.domain.game

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TimeMark
import kotlin.time.TimeSource

class GameTimer @Inject constructor() {
    private val _deadline = MutableStateFlow<TimeMark?>(null)
    private val timeSource = TimeSource.Monotonic

    @OptIn(ExperimentalCoroutinesApi::class)
    val remainingTime: Flow<Int> = _deadline
        .flatMapLatest {
            flow {
                while (true) {
                    val remaining = remainingTime()
                    emit(remaining)
                    if (remaining == 0) break
                    delay(100.milliseconds)
                }
            }
        }

    /**
     * Synchronous access is need for score calculation,
     * since remainingTime is exposed as a cold flow
     */
    fun remainingTime(): Int {
        val mark = _deadline.value ?: return 0
        return (-mark.elapsedNow())
            .plus(999.milliseconds)
            .inWholeSeconds
            .coerceAtLeast(0)
            .toInt()
    }

    fun start(duration: Int) {
        _deadline.value = timeSource.markNow() + duration.seconds
    }

    fun decrease(seconds: Int) {
        _deadline.update { it?.minus(seconds.seconds) }
    }
}