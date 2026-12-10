package batallanaval.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipCatalog;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.ShotResult;
import batallanaval.view.FakeGameView;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests unitarios del controlador con una vista falsa. */
class GameControllerTest {

    private Player player1;
    private Player player2;
    private FakeGameView view;
    private GameController controller;

    @BeforeEach
    void setUp() {
        player1 = new Player(1, "Jugador 1");
        player2 = new Player(2, "Jugador 2");
        GameFactory factory = new ClassicGameFactory();
        view = new FakeGameView();
        controller = new GameController(new Board(6, 7), player1, player2,
                factory.createShipFactory(), factory.createCriterionFactory());
        controller.setView(view);
    }

    @Test
    void startShowsBoardAndFirstTurn() {
        controller.start();

        assertNotNull(view.lastBoard());
        assertEquals(player1, view.lastTurn());
        assertEquals(List.of("board", "turn"), view.events());
    }

    @Test
    void placeShipCreatesAndPlacesShip() {
        controller.placeShip(player1, ShipCatalog.GENERIC, 1, 1, Orientation.HORIZONTAL);
        controller.start();

        assertEquals(ShipCatalog.GENERIC, view.lastBoard().shipAt(new Position(1, 1)).orElseThrow().getClass());
        assertTrue(view.lastBoard().format().contains("R1"));
    }

    @Test
    void validHitUpdatesBoardAndKeepsTurn() {
        controller.placeShip(player2, ShipCatalog.GENERIC, 0, 0, Orientation.HORIZONTAL);
        controller.placeShip(player2, ShipCatalog.GENERIC, 2, 2, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(0, 0);

        assertEquals(ShotResult.SUNK, view.lastResult());
        assertEquals(player1, view.lastTurn());
        assertTrue(view.lastBoard().isHit(new Position(0, 0)));
    }

    @Test
    void waterPassesTurn() {
        controller.placeShip(player2, ShipCatalog.GENERIC, 0, 0, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(5, 6);

        assertEquals(ShotResult.WATER, view.lastResult());
        assertEquals(player2, view.lastTurn());
    }

    @Test
    void invalidShotShowsErrorAndKeepsState() {
        controller.placeShip(player1, ShipCatalog.GENERIC, 1, 1, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(1, 1);

        assertNotNull(view.lastError());
        assertEquals(player1, view.lastTurn());
        assertTrue(view.lastBoard().format().contains("R1"));
        assertFalse(view.events().contains("shot"));
    }

    @Test
    void winningShotNotifiesView() {
        controller.placeShip(player2, ShipCatalog.GENERIC, 4, 3, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(4, 3);

        assertEquals(player1, view.lastWinner());
        assertTrue(view.events().contains("gameOver"));
    }
}
