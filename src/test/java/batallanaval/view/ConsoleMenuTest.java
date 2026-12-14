package batallanaval.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.GameCatalog;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests del menu de consola. */
class ConsoleMenuTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;

    @BeforeEach
    void redirectOutput() {
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void choosesVersionFromInput() {
        assertEquals(1, menu("1\n").chooseVersion(new GameCatalog().options()));
    }

    @Test
    void retriesAfterInvalidInput() {
        int version = menu("x\n99\n2\n").chooseVersion(new GameCatalog().options());

        assertEquals(2, version);
        assertTrue(output.toString().contains("Entrada invalida"));
        assertTrue(output.toString().contains("Opcion invalida"));
    }

    @Test
    void confirmAcceptsYesAndRejectsNo() {
        assertTrue(menu("s\n").confirm("Jugar otra vez?"));
        assertFalse(menu("n\n").confirm("Jugar otra vez?"));
    }

    private ConsoleMenu menu(String input) {
        return new ConsoleMenu(new Scanner(new StringReader(input)));
    }
}
