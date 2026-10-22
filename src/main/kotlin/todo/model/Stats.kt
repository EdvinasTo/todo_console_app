package todo.model

data class Stats(val total: Int, val done: Int, val actions: Int) {
    val active: Int get() = total - done
}