package todo.renderer

import todo.model.Filter
import todo.model.Stats
import todo.model.Task
import todo.util.pretty
import kotlin.time.Duration

class AnsiRenderer(private val useColor: Boolean = true) : Renderer {

    private fun paint(text: String, code: String): String =
        if (useColor) "\u001B[${code}m$text\u001B[0m" else text

    override fun render(tasks: List<Task>, filter: Filter): String = buildString {
        appendLine(paint("-- Užduotys [${filter.name}] --------------", "1;34"))
        if (tasks.isEmpty()) appendLine("| (tuščia)")
        tasks.forEach { t ->
            val box = if (t.done) paint("[x]", "32") else "[ ]"
            val prio = paint("(${t.priority.label})", t.priority.ansi())
            val title = if (t.done) paint(t.title, "9;90") else t.title
            appendLine("| $box #${t.id} $prio $title")
        }
        append(paint("--------------------------", "1;34"))
    }

    override fun summary(tasks: List<Task>, stats: Stats, elapsed: Duration): String = buildString {
        appendLine(render(tasks, Filter.ALL))
        with(stats) {
            appendLine(paint("Iš viso: $total | Atlikta: $done | Aktyvių: $active", "1"))
            appendLine(paint("Atliktų veiksmų skaičius: $actions", "1"))
        }
        if (tasks.isNotEmpty() && tasks.all { it.done }) appendLine(paint("Viskas atlikta!", "32"))
        append(paint("Programos veikimo trukmė: ${elapsed.pretty()}", "1;35"))
    }

    override fun ok(message: String) = paint("✔ $message", "32")
    override fun error(message: String) = paint("✘ $message", "31")

    override fun help(): String = """
        |Komandos:
        |  add [!high|!medium|!low] tekstas   – nauja užduotis
        |  done <id>                          – pažymėti atlikta
        |  del <id>                           – ištrinti
        |  show all|active|done               – filtras
        |  help                               – pagalba
        |  quit                               – išeiti
    """.trimMargin()
}