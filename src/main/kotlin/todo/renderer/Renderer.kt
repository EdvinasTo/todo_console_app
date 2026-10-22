package todo.renderer

import todo.model.Filter
import todo.model.Stats
import todo.model.Task
import kotlin.time.Duration

interface Renderer {
    fun render(tasks: List<Task>, filter: Filter): String
    fun summary(tasks: List<Task>, stats: Stats, elapsed: Duration): String
    fun ok(message: String): String
    fun error(message: String): String
    fun help(): String
}