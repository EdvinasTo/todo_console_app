package todo.model

import kotlin.test.Test
import kotlin.test.assertFailsWith

class TaskTest {

    @Test
    fun `task rejects blank title`() {
        assertFailsWith<IllegalArgumentException> {
            Task(1, " ")
        }
    }
}