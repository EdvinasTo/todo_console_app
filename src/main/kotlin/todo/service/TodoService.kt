package todo.service

import todo.model.Filter
import todo.model.Priority
import todo.model.Stats
import todo.model.Task
import todo.repository.Repository
import todo.result.Outcome
import todo.result.TodoError

class TodoService(private val repo: Repository<Task>) {
    var actionCount: Int = 0
        private set

    fun add(title: String, priority: Priority = Priority.MEDIUM): Outcome<Task> {
        val clean = title.trim()
        if (clean.isEmpty()) return Outcome.Failure(TodoError.InvalidTitle("tuščias"))
        if (clean.length > MAX_TITLE) return Outcome.Failure(TodoError.InvalidTitle("ilgiau nei $MAX_TITLE simbolių"))

        val task = Task(repo.nextId(), clean, priority = priority)
        repo.save(task)
        actionCount++
        return Outcome.Success(task)
    }

    fun complete(id: Int): Outcome<Task> {
        val task = repo.find(id) ?: return Outcome.Failure(TodoError.NotFound(id))
        if (task.done) return Outcome.Failure(TodoError.AlreadyDone(id))

        val updated = task.copy(done = true)
        repo.save(updated)
        actionCount++
        check(repo.find(id)?.done == true) { "Būsena neišsaugota" }
        return Outcome.Success(updated)
    }

    fun delete(id: Int): Outcome<Int> {
        if (!repo.remove(id)) return Outcome.Failure(TodoError.NotFound(id))
        actionCount++
        return Outcome.Success(id)
    }

    fun list(filter: Filter = Filter.ALL): List<Task> =
        repo.all()
            .filter(filter::matches)
            .sortedWith(compareBy<Task> { it.done }.thenByDescending { it.priority.weight }.thenBy { it.id })

    fun stats(): Stats {
        val all = repo.all()
        return Stats(total = all.size, done = all.count { it.done }, actions = actionCount)
    }

    companion object {
        const val MAX_TITLE = 80
    }
}
