package todo.cli

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import todo.model.Priority

class CommandParserTest {

    @Test
    fun `parser reads add with priority`() {
        val command = CommandParser.parse(
            "add !high Parašyti ataskaitą"
        ).getOrThrow()

        assertEquals(
            Command.Add("Parašyti ataskaitą", Priority.HIGH),
            command
        )
    }

    @Test
    fun `parser rejects invalid commands and ids`() {
        assertTrue(CommandParser.parse("foo").isFailure)
        assertTrue(CommandParser.parse("done abc").isFailure)
        assertTrue(CommandParser.parse("show nothing").isFailure)
    }
}