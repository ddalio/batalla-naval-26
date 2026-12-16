package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.view.ConsoleView;
import io.cucumber.java.After;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

public class ConsoleSteps {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private PrintStream originalOut;
    private ConsoleView view;
    private GameController controller;
    private int versionChoice;
    private boolean replayChoice;
    private int coordinate;
    private batallanaval.model.Orientation orientation;

    @After
    public void restoreOutput() {
        if (originalOut != null) {
            System.setOut(originalOut);
            originalOut = null;
        }
    }

    @Dado("una vista de consola con entrada {string}")
    public void aConsoleViewWithInput(String input) {
        startCapture();
        view = new ConsoleView(new Scanner(new StringReader(normalize(input))));
    }

    @Dado("un controlador de consola de la versión {int}")
    public void aConsoleController(int version) {
        startCapture();
        view = new ConsoleView(new Scanner(new StringReader("")));
        controller = new GameController(new Board(6, 7), version);
        controller.setView(view);
    }

    @Dado("un controlador de consola de la versión {int} con entrada completa")
    public void aConsoleControllerWithFullInput(int version) {
        startCapture();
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
        view = new ConsoleView(new Scanner(new StringReader(input)));
        controller = new GameController(new Board(6, 7), version);
        controller.setView(view);
    }

    @Cuando("la vista muestra las versiones {string}")
    public void theViewShowsVersions(String options) {
        List<String> list = Arrays.stream(options.split(","))
                .map(String::trim)
                .toList();
        view.showVersions(list);
    }

    @Cuando("la vista lee la elección de versión")
    public void theViewReadsVersionChoice() {
        versionChoice = view.readVersionChoice();
    }

    @Cuando("la vista muestra el pedido de revancha")
    public void theViewShowsReplayPrompt() {
        view.showReplayPrompt();
    }

    @Cuando("la vista lee la elección de revancha")
    public void theViewReadsReplayChoice() {
        replayChoice = view.readReplayChoice();
    }

    @Cuando("se juega la partida por consola")
    public void theConsoleGameIsPlayed() {
        controller.play();
    }

    @Cuando("la vista lee una coordenada")
    public void theViewReadsCoordinate() {
        coordinate = view.readCoordinate();
    }

    @Cuando("la vista lee una orientación")
    public void theViewReadsOrientation() {
        orientation = view.readOrientation();
    }

    @Dado("el Jugador {int} tiene un {word} en consola en la fila {int}, columna {int}")
    public void playerHasShipInConsole(int playerId, String typeName, int row, int column) {
        batallanaval.model.Player player = controller.getPlayer(playerId);
        batallanaval.model.Ship ship = player.fleet().shipNamed(typeName);
        controller.placeShip(player, ship, row, column, batallanaval.model.Orientation.HORIZONTAL);
    }

    @Cuando("el controlador de consola recibe un disparo en la fila {int}, columna {int}")
    public void theConsoleControllerReceivesAShot(int row, int column) {
        controller.handleShot(row, column);
    }

    @Entonces("la elección de versión es {int}")
    public void theVersionChoiceIs(int expected) {
        assertEquals(expected, versionChoice);
    }

    @Entonces("la elección de revancha es afirmativa")
    public void replayChoiceIsYes() {
        assertTrue(replayChoice);
    }

    @Entonces("la elección de revancha es negativa")
    public void replayChoiceIsNo() {
        assertEquals(false, replayChoice);
    }

    @Entonces("la coordenada leída es {int}")
    public void coordinateReadIs(int expected) {
        assertEquals(expected, coordinate);
    }

    @Entonces("la orientación leída es horizontal")
    public void orientationReadIsHorizontal() {
        assertEquals(batallanaval.model.Orientation.HORIZONTAL, orientation);
    }

    @Entonces("la salida contiene {string}")
    public void outputContains(String expected) {
        assertTrue(output.toString().contains(expected), output.toString());
    }

    private void startCapture() {
        if (originalOut == null) {
            originalOut = System.out;
            System.setOut(new PrintStream(output));
        }
    }

    private String normalize(String input) {
        return input.replace("\\n", "\n");
    }
}

