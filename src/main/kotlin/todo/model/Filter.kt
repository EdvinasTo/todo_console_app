package todo.model

enum class Filter {
    ALL, ACTIVE, DONE;

    fun matches(task: Task): Boolean = when (this) {
        ALL -> true
        ACTIVE -> !task.done
        DONE -> task.done
    }

    companion object {
        fun parse(text: String): Filter? = Filter.entries.firstOrNull { it.name.equals(text, ignoreCase = true) }
    }
}