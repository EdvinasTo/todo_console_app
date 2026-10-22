package todo.result

sealed interface TodoError {
    data class NotFound(val id: Int) : TodoError
    data class AlreadyDone(val id: Int) : TodoError
    data class InvalidTitle(val reason: String) : TodoError
}

fun TodoError.describe(): String = when (this) {
    is TodoError.NotFound -> "Užduotis #$id nerasta"
    is TodoError.AlreadyDone -> "Užduotis #$id jau atlikta"
    is TodoError.InvalidTitle -> "Neteisingas pavadinimas: $reason"
}