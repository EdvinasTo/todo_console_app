package todo.model

data class Task(
    override val id: Int,
    val title: String,
    val done: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
) : Identifiable {
    init {
        require(id > 0) { "ID turi būti teigiamas" }
        require(title.isNotBlank()) { "Pavadinimas negali būti tuščias" }
    }
}