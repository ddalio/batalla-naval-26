package batallanaval.view;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
import batallanaval.factory.TypeHuntGameFactory;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests del menu generico de versiones. */
class ConsoleMenuTest {

    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void choosesSimpleVersion() {
        GameFactory factory = menu("1\n").choose(GameCatalog.options());

        assertInstanceOf(ClassicGameFactory.class, factory);
    }

    @Test
    void retriesInvalidAndNonNumericInput() {
        GameFactory factory = menu("x\n99\n1\n").choose(GameCatalog.options());

        assertInstanceOf(ClassicGameFactory.class, factory);
        assertTrue(output.toString().contains("Entrada invalida"));
        assertTrue(output.toString().contains("Opcion invalida"));
    }

    @Test
    void choosesTargetTypeForVersionFour() {
        GameFactory factory = menu("4\n3\n").choose(GameCatalog.options());

        assertInstanceOf(TypeHuntGameFactory.class, factory);
    }

    @Test
    void retriesInvalidTargetType() {
        GameFactory factory = menu("4\n99\n2\n").choose(GameCatalog.options());

        assertInstanceOf(TypeHuntGameFactory.class, factory);
        assertTrue(output.toString().contains("Opcion invalida"));
    }

    private ConsoleMenu menu(String input) {
        return new ConsoleMenu(new Scanner(new StringReader(input)));
    }
}
