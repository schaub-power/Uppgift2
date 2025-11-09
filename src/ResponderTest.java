import org.junit.jupiter.api.*;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class ResponderTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private Responder responder;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
        responder = new Responder();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Test normal response (non-empty input)")
    void testNormalResponse() {
        responder.respondToInput("Hello there");
        String output = outputStream.toString().trim();
        assertTrue(output.contains("You said: Hello there"), "Expected echo response not found.");
    }

    @Test
    @DisplayName("Test empty input response")
    void testEmptyInputResponse() {
        responder.respondToInput("   ");
        String output = outputStream.toString().trim();
        assertTrue(output.contains("You didn’t type anything!"), "Empty input message missing.");
    }

    @Test
    @DisplayName("Test stop input does not print anything")
    void testStopInputResponse() {
        responder.respondToInput("stop");
        String output = outputStream.toString().trim();
        assertEquals("", output, "Stop command should not produce output.");
    }
}
