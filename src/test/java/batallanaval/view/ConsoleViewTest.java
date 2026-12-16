package batallanaval.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Ship;

/** Tests de la vista de consola y su integracion con el controlador. */
class ConsoleViewTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;
    private Player player2;
    private GameController controller;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        System.setOut(new PrintStream(output));
        controller = new GameController(new Board(6, 7), 1);
        player2 = controller.players().get(1);
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void playsAFullGameToCompletion() {
        String input = String.join("\n",
                "0", "0", "H",
                "0", "2", "H",
                "0", "4", "H",
                "2", "0", "H",
                "2", "2", "H",
                "5", "0", "H",
                "5", "1", "H",
                "5", "2", "H",
                "5", "3", "H",
                "5", "4", "H",
                "5", "0",
                "5", "1",
                "5", "2",
                "5", "3",
                "5", "4");
        ConsoleView view = new ConsoleView(new Scanner(new StringReader(input)));
        controller.setView(view);

        controller.play();

        String text = output.toString();
        assertTrue(text.contains("ubica Barco (largo 1)"));
        assertTrue(text.contains("Turno de Jugador 1"));
        assertTrue(text.contains("R2"));
        assertTrue(text.contains("Gano Jugador 1"));
    }

    @Test
    void invalidShotPrintsError() {
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("")));
        controller.setView(view);

        controller.handleShot(9, 9);

        assertTrue(output.toString().contains("Error:"));
    }

    @Test
    void winningShotPrintsWinner() {
        Ship ship = player2.fleet().ships().get(0);
        controller.placeShip(player2, ship, 4, 3, Orientation.HORIZONTAL);
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("")));
        controller.setView(view);

        controller.handleShot(4, 3);

        assertTrue(output.toString().contains("Gano Jugador 1"));
    }

    @Test
    void showsVersionsAndReadsChoice() {
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("2\n")));
        view.showVersions(List.of("V1", "V2"));

        int choice = view.readVersionChoice();

        assertEquals(2, choice);
        String text = output.toString();
        assertTrue(text.contains("Elige la version:"));
        assertTrue(text.contains("1. V1"));
        assertTrue(text.contains("2. V2"));
    }

    @Test
    void readsReplayChoice() {
        ConsoleView yes = new ConsoleView(new Scanner(new StringReader("s\n")));
        ConsoleView no = new ConsoleView(new Scanner(new StringReader("n\n")));

        assertTrue(yes.readReplayChoice());
        assertFalse(no.readReplayChoice());
    }

    @Test
    void showsReplayPrompt() {
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("")));

        view.showReplayPrompt();

        assertTrue(output.toString().contains("Jugar otra vez? (s/n): "));
    }
}
