package batallanaval.view;

import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Ship;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests de la vista de consola y su integracion con el controlador. */
class ConsoleViewTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;
    private Player player1;
    private Player player2;
    private GameController controller;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        System.setOut(new PrintStream(output));
        player1 = new Player(1, "Jugador 1");
        player2 = new Player(2, "Jugador 2");
        controller = new GameController(new Board(6, 7), player1, player2, 1);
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
}
