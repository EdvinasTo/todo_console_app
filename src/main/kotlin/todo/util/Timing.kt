package todo.util

import kotlin.time.Duration
import kotlin.time.TimeSource

fun Duration.pretty(): String = String.format("%.3f s", inWholeMilliseconds / 1000.0)

inline fun <T> timed(block: () -> T): Pair<T, Duration> {
    val start = TimeSource.Monotonic.markNow()
    val result = block()
    return result to start.elapsedNow()
}