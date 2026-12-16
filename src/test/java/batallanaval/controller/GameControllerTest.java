package batallanaval.controller;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;
import batallanaval.view.FakeGameView;

/** Tests unitarios del controlador con una vista falsa. */

/** En general chequear si se puede pasar a BDD estos tests */
class GameControllerTest {

    private Player player1;
    private Player player2;
    private FakeGameView view;
    private GameController controller;

    @BeforeEach
    void setUp() {
        controller = new GameController(new Board(6, 7), 1);
        player1 = controller.players().get(0);
        player2 = controller.players().get(1);
        view = new FakeGameView();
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
        controller.placeShip(player1, firstShipOf(player1), 1, 1, Orientation.HORIZONTAL);
        controller.start();

        assertTrue(view.lastBoard().contains("R1"));
    }

    @Test
    void validHitUpdatesBoardAndKeepsTurn() {
        List<Ship> ships = player2.fleet().ships();
        controller.placeShip(player2, ships.get(0), 0, 0, Orientation.HORIZONTAL);
        controller.placeShip(player2, ships.get(1), 2, 2, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(0, 0);

        assertEquals(ShotResult.SUNK, view.lastResult());
        assertEquals(player1, view.lastTurn());
        assertTrue(view.lastBoard().contains("XX"));
    }

    @Test
    void waterPassesTurn() {
        controller.placeShip(player2, firstShipOf(player2), 0, 0, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(5, 6);

        assertEquals(ShotResult.WATER, view.lastResult());
        assertEquals(player2, view.lastTurn());
    }

    @Test
    void invalidShotShowsErrorAndKeepsState() {
        controller.placeShip(player1, firstShipOf(player1), 1, 1, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(1, 1);

        assertNotNull(view.lastError());
        assertEquals(player1, view.lastTurn());
        assertTrue(view.lastBoard().contains("R1"));
        assertFalse(view.events().contains("shot"));
    }

    @Test
    void winningShotNotifiesView() {
        controller.placeShip(player2, firstShipOf(player2), 4, 3, Orientation.HORIZONTAL);
        controller.start();

        controller.handleShot(4, 3);

        assertEquals(player1, view.lastWinner());
        assertTrue(view.events().contains("gameOver"));
    }

    @Test
    void runSessionShowsVersionsAndStopsWhenNoReplay() {
        GameController sessionController = new GameController();
        FakeGameView sessionView = new FakeGameView();
        sessionView.enqueueVersionChoice(1);
        sessionView.enqueueReplayChoice(false);

        // No input for placement/shots: play() catches end-of-input and session ends.
        sessionController.runSession(sessionView);

        assertTrue(sessionView.lastVersions().size() > 0);
        assertTrue(sessionView.events().contains("versions"));
        assertTrue(sessionView.events().contains("readVersion"));
        assertTrue(sessionView.events().contains("readReplay"));
    }

    @Test
    void runSessionRetriesOnInvalidVersion() {
        GameController sessionController = new GameController();
        FakeGameView sessionView = new FakeGameView();
        sessionView.enqueueVersionChoice(99);
        sessionView.enqueueVersionChoice(1);
        sessionView.enqueueReplayChoice(false);

        sessionController.runSession(sessionView);

        assertTrue(sessionView.events().contains("error"));
        assertEquals(2, sessionView.events().stream().filter("readVersion"::equals).count());
    }

    private Ship firstShipOf(Player player) {
        return player.fleet().ships().get(0); // TODO: eliminar choque de trenes
    }
}
