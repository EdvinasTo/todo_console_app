package todo

import todo.cli.TodoConsole
import todo.renderer.AnsiRenderer
import todo.repository.InMemoryRepository
import todo.service.TodoService
import todo.util.timed

fun main() {
    val service = TodoService(InMemoryRepository())
    val renderer = AnsiRenderer()
    val console = TodoConsole(service, renderer)

    val (_, elapsed) = timed {
        console.run()
    }

    println()
    println(renderer.summary(service.list(), service.stats(), elapsed))
}