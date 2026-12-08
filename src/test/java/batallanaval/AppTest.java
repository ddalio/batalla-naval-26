package batallanaval;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests del punto de entrada con entrada y salida simuladas. */
class AppTest {

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    void playsAGameAndStopsWhenInputEnds() {
        runWith(classicGameInput());

        assertTrue(output.toString().contains("Gano Jugador 1"));
    }

    @Test
    void stopsWhenPlayerDeclinesReplay() {
        runWith(classicGameInput() + "n\n");

        assertTrue(output.toString().contains("Gano Jugador 1"));
    }

    @Test
    void replaysWhenPlayerAccepts() {
        runWith(classicGameInput() + "s\n");

        assertTrue(output.toString().contains("Jugar otra vez?"));
    }

    @Test
    void stopsWhenThereIsNoInput() {
        runWith("");

        assertTrue(output.toString().contains("Elige la version"));
    }

    // Version 1: ambos ubican cinco barcos y el Jugador 1 hunde la flota rival
    private String classicGameInput() {
        StringBuilder input = new StringBuilder("1\n");
        for (int column = 0; column < 5; column++) {
            input.append("0 ").append(column).append(" H\n");
        }
        for (int column = 0; column < 5; column++) {
            input.append("5 ").append(column).append(" H\n");
        }
        for (int column = 0; column < 5; column++) {
            input.append("5 ").append(column).append("\n");
        }
        return input.toString();
    }

    private void runWith(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        App.main(new String[0]);
    }
}
