package todo.model

enum class Priority(val label: String, val weight: Int) {
    LOW("L", 1),
    MEDIUM("M", 2),
    HIGH("H", 3);

    companion object {
        fun parse(text: String): Priority? =
            Priority.entries.firstOrNull { it.name.equals(text, ignoreCase = true) || it.label.equals(text, ignoreCase = true) }
    }
}