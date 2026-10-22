package todo.result

sealed interface Outcome<out T> {
    data class Success<out T>(val value: T) : Outcome<T>
    data class Failure(val error: TodoError) : Outcome<Nothing>
}
