package todo.cli

import todo.model.Filter
import todo.model.Priority

object CommandParser {

    fun parse(line: String): Result<Command> = runCatching {
        val parts = line.trim().split(Regex("\\s+"), limit = 2)
        val name = parts[0].lowercase()
        val arg = parts.getOrNull(1)?.trim()

        when (name) {
            "add", "a" -> {
                val (priority, title) = splitPriority(requireNotNull(arg) { "Naudojimas: add [!high|!medium|!low] pavadinimas" })
                Command.Add(title, priority)
            }
            "done", "d" -> Command.Done(parseId(arg))
            "del", "rm" -> Command.Delete(parseId(arg))
            "show", "s" -> Command.Show(
                requireNotNull(arg?.let(Filter.Companion::parse)) { "Naudojimas: show all|active|done" }
            )
            "help", "?" -> Command.Help
            "quit", "q", "exit" -> Command.Quit
            else -> throw IllegalArgumentException("Nežinoma komanda: '$name' (įveskite help)")
        }
    }

    private fun parseId(arg: String?): Int =
        requireNotNull(arg?.toIntOrNull()) { "Reikia užduoties ID (skaičius)" }

    private fun splitPriority(text: String): Pair<Priority, String> {
        val first = text.substringBefore(' ')
        if (!first.startsWith("!")) return Priority.MEDIUM to text
        val priority = requireNotNull(Priority.parse(first.drop(1))) { "Nežinomas prioritetas: $first" }
        return priority to text.substringAfter(' ', "")
    }
}