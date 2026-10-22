package todo.cli

import todo.model.Filter
import todo.renderer.Renderer
import todo.result.Outcome
import todo.result.describe
import todo.service.TodoService

class TodoConsole(private val service: TodoService, private val renderer: Renderer) {
    fun run() {
        var filter = Filter.ALL
        println(renderer.help())

        while (true) {
            print("> ")
            val line = readlnOrNull() ?: return          // Ctrl+D / pabaiga
            if (line.isBlank()) continue

            val command = CommandParser.parse(line)
                .onFailure { println(renderer.error(it.message ?: "Klaida")) }
                .getOrNull() ?: continue

            try {
                when (command) {
                    is Command.Add -> report(
                        renderer,
                        service.add(command.title, command.priority)
                    ) { "Pridėta #${it.id}" }

                    is Command.Done -> report(renderer, service.complete(command.id)) { "Atlikta #${it.id}" }
                    is Command.Delete -> report(renderer, service.delete(command.id)) { "Ištrinta #$it" }
                    is Command.Show -> filter = command.filter
                    Command.Help -> println(renderer.help())
                    Command.Quit -> return
                }
                if (command != Command.Help) println(renderer.render(service.list(filter), filter))
            } catch (e: IllegalStateException) {
                println(renderer.error("Vidinė klaida: ${e.message}"))
            } finally {
                System.out.flush()
            }
        }
    }

    private inline fun <T> report(renderer: Renderer, outcome: Outcome<T>, success: (T) -> String) {
        when (outcome) {
            is Outcome.Success -> println(renderer.ok(success(outcome.value)))
            is Outcome.Failure -> println(renderer.error(outcome.error.describe()))
        }
    }
}