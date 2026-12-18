package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.view.FakeGameView;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

/** Pasos de los escenarios de integracion MVC, usando el controlador y una vista falsa. */
public class MvcSteps {

    private GameController controller;
    private FakeGameView view;

    @Dado("un controlador de la versión {int}")
    public void aControllerForVersion(int version) {
        view = new FakeGameView();
        controller = new GameController(new Board(6, 7), version);
        controller.setView(view);
    }

    @Dado("el Jugador {int} tiene un {word} en la fila {int}, columna {int}")
    public void playerHasShip(int playerId, String typeName, int row, int column) {
        controller.placeShip(playerId, typeName, row, column, Orientation.HORIZONTAL);
    }

    @Cuando("el controlador recibe un disparo en la fila {int}, columna {int}")
    public void theControllerReceivesAShot(int row, int column) {
        controller.handleShot(row, column);
        if (controller.isOver()) {
            view.gameOver(controller.onGameOver());
        }
    }

    @Entonces("la vista muestra el ganador {string}")
    public void theViewShowsTheWinner(String name) throws IllegalAccessException {
        assertNotNull(view.lastWinner(), "La vista no recibio un ganador");
        assertEquals(name, controller.lastWinner().name());
    }

    @Entonces("la vista muestra un error")
    public void theViewShowsAnError() {
        assertNotNull(view.lastError(), "La vista no recibio un error");
    }
}
