package todo.renderer

import todo.model.Priority

fun Priority.ansi(): String = when (this) {
    Priority.HIGH -> "31"
    Priority.MEDIUM -> "33"
    Priority.LOW -> "36"
}
