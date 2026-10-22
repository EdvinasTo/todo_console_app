package todo.cli

import todo.model.Filter
import todo.model.Priority

sealed interface Command {
    data class Add(val title: String, val priority: Priority) : Command
    data class Done(val id: Int) : Command
    data class Delete(val id: Int) : Command
    data class Show(val filter: Filter) : Command
    data object Help : Command
    data object Quit : Command
}