package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Ship;
import batallanaval.view.FakeGameView;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

/** Pasos de los escenarios de integracion MVC, usando el controlador y una vista falsa. */
public class MvcSteps {

    private final Player player1 = new Player(1, "Jugador 1");
    private final Player player2 = new Player(2, "Jugador 2");

    private GameController controller;
    private FakeGameView view;

    @Dado("un controlador de la versión {int}")
    public void aControllerForVersion(int version) {
        view = new FakeGameView();
        controller = new GameController(new Board(6, 7), player1, player2, version);
        controller.setView(view);
    }

    @Dado("el Jugador {int} tiene un {word} en la fila {int}, columna {int}")
    public void playerHasShip(int playerId, String typeName, int row, int column) {
        Player player = playerId == 1 ? player1 : player2;
        Ship ship = player.fleet().ships().stream()
                .filter(candidate -> candidate.name().equalsIgnoreCase(typeName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "El Jugador " + playerId + " no tiene un " + typeName)); // TODO: eliminar choque de trenes - maybe con metodo devuelve un ship dado un nombre en Fleet
        controller.placeShip(player, ship, row, column, Orientation.HORIZONTAL);
    }

    @Cuando("el controlador recibe un disparo en la fila {int}, columna {int}")
    public void theControllerReceivesAShot(int row, int column) {
        controller.handleShot(row, column);
    }

    @Entonces("la vista muestra el ganador {string}")
    public void theViewShowsTheWinner(String name) {
        assertNotNull(view.lastWinner(), "La vista no recibio un ganador");
        assertEquals(name, view.lastWinner().name()); // TODO: eliminar choque de trenes
    }

    @Entonces("la vista muestra un error")
    public void theViewShowsAnError() {
        assertNotNull(view.lastError(), "La vista no recibio un error");
    }
}
