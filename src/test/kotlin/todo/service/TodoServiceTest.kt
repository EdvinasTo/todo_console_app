package todo.service

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue
import todo.model.Filter
import todo.model.Priority
import todo.model.Stats
import todo.model.Task
import todo.repository.InMemoryRepository
import todo.result.Outcome
import todo.result.TodoError

class TodoServiceTest {

    private fun newService() = TodoService(InMemoryRepository())

    private fun TodoService.addOk(
        title: String,
        priority: Priority = Priority.MEDIUM
    ): Task = (add(title, priority) as Outcome.Success).value

    @Test
    fun `add creates active task with trimmed title`() {
        val task = newService().addOk("  Nusipirkti pieno  ")

        assertEquals("Nusipirkti pieno", task.title)
        assertFalse(task.done)
    }

    @Test
    fun `add rejects blank title`() {
        val result = newService().add("   ")

        assertIs<TodoError.InvalidTitle>((result as Outcome.Failure).error)
    }

    @Test
    fun `complete marks task as done`() {
        val service = newService()
        val task = service.addOk("A")

        service.complete(task.id)

        assertTrue(service.list(Filter.DONE).single().done)
    }

    @Test
    fun `delete removes task`() {
        val service = newService()
        val task = service.addOk("A")

        service.delete(task.id)

        assertTrue(service.list().isEmpty())
    }

    @Test
    fun `filters return correct subsets`() {
        val service = newService()
        val taskA = service.addOk("A")
        service.addOk("B")
        service.complete(taskA.id)

        assertEquals(2, service.list(Filter.ALL).size)
        assertEquals(listOf("B"), service.list(Filter.ACTIVE).map { it.title })
        assertEquals(listOf("A"), service.list(Filter.DONE).map { it.title })
    }

    @Test
    fun `list sorts by done then priority`() {
        val service = newService()
        service.addOk("low", Priority.LOW)
        service.addOk("high", Priority.HIGH)
        val completed = service.addOk("done-high", Priority.HIGH)
        service.complete(completed.id)

        assertEquals(
            listOf("high", "low", "done-high"),
            service.list().map { it.title }
        )
    }

    @Test
    fun `stats are computed correctly`() {
        val service = newService()
        val task = service.addOk("A")
        service.addOk("B")
        service.complete(task.id)

        val stats = service.stats()

        assertEquals(Stats(total = 2, done = 1, actions = 3), stats)
        assertEquals(1, stats.active)
    }
}