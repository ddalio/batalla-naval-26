package batallanaval.view;

import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.controller.GameController;
import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipCatalog;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests de la vista de consola capturando la salida. */
class ConsoleViewTest {

    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();

    private Player player1;
    private Player player2;
    private GameController controller;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(output));
        player1 = new Player(1, "Jugador 1");
        player2 = new Player(2, "Jugador 2");
        GameFactory factory = new ClassicGameFactory();
        controller = new GameController(new Board(6, 7), player1, player2,
                factory.createShipFactory(), factory.createCriterionFactory());
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void runPlaysAFullGame() {
        StringBuilder input = new StringBuilder();
        // El Jugador 1 ubica sus cinco barcos en la fila 0
        for (int column = 0; column < 5; column++) {
            input.append("0 ").append(column).append(" H\n");
        }
        // El Jugador 2 ubica sus cinco barcos en la fila 5
        for (int column = 0; column < 5; column++) {
            input.append("5 ").append(column).append(" H\n");
        }
        // El Jugador 1 hunde los cinco barcos del Jugador 2
        for (int column = 0; column < 5; column++) {
            input.append("5 ").append(column).append("\n");
        }
        ConsoleView view = new ConsoleView(controller, new Scanner(new StringReader(input.toString())));
        controller.setView(view);

        view.run();

        String text = output.toString();
        assertTrue(text.contains("ubica Barco (largo 1)"));
        assertTrue(text.contains("Turno de Jugador 1"));
        assertTrue(text.contains("R2"));
        assertTrue(text.contains("Gano Jugador 1"));
    }

    @Test
    void invalidShotPrintsError() {
        ConsoleView view = new ConsoleView(controller);
        controller.setView(view);

        controller.handleShot(9, 9);

        assertTrue(output.toString().contains("Error:"));
    }

    @Test
    void winningShotPrintsWinner() {
        controller.placeShip(player2, ShipCatalog.GENERIC, 4, 3, Orientation.HORIZONTAL);
        ConsoleView view = new ConsoleView(controller);
        controller.setView(view);

        controller.handleShot(4, 3);

        assertTrue(output.toString().contains("Gano Jugador 1"));
    }
}
