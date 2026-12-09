package app.mardsoul.hexbintrain.domain

import app.mardsoul.hexbintrain.di.AppDefaultScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.TimeSource

class GameTimer @Inject constructor(
    @AppDefaultScope scope: CoroutineScope
) {
    private val _duration = MutableStateFlow(0)
    private val timeSource = TimeSource.Monotonic

    @OptIn(ExperimentalCoroutinesApi::class)
    val remainingTime: StateFlow<Int> = _duration
        .flatMapLatest { duration ->
            flow {
                val mark = timeSource.markNow()
                while (true) {
                    val remaining = duration - mark.elapsedNow().inWholeSeconds
                    if (remaining <= 0) {
                        emit(0)
                        return@flow
                    } else {
                        emit(remaining.toInt())
                        delay(100.milliseconds)
                    }
                }
            }
        }
        .stateIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = 0
        )


    fun start(duration: Int) {
        _duration.value = duration
    }

    fun decrease(seconds: Int) {
        _duration.update { (remainingTime.value - seconds).coerceAtLeast(0) }
    }
}