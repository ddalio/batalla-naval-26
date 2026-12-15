package batallanaval.steps;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Game;
import batallanaval.model.InvalidPlacementException;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ShotResult;
import batallanaval.support.BoardParser;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

/** Pasos que conectan los escenarios Gherkin con el juego. */
public class GameSteps {

    private static final Map<String, ShotResult> RESULTS = Map.of(
            "agua", ShotResult.WATER,
            "impacto", ShotResult.HIT,
            "hundido", ShotResult.SUNK);

    private final GameCatalog catalog = new GameCatalog();
    private final Player player1 = new Player(1, "Jugador 1");
    private final Player player2 = new Player(2, "Jugador 2");

    // Por defecto rige la version 1; un paso "Dado que se juega la version..." la cambia
    private GameFactory factory = catalog.getFactory(1);
    private Game game;
    private ShotResult lastResult;
    private InvalidShotException lastError;
    private RuntimeException lastPlacementError;

    @Dado("que se juega la versión {int}")
    public void versionIs(int version) {
        factory = catalog.getFactory(version);
    }

    @Dado("un tablero de {int} filas y {int} columnas para la versión {int}")
    public void aBoardForVersion(int rows, int columns, int version) {
        factory = catalog.getFactory(version);
        game = new Game(new Board(rows, columns), player1, player2, factory);
        lastResult = null;
        lastError = null;
        lastPlacementError = null;
    }

    @Dado("el tablero del juego comienza en el estado")
    public void theBoardStartsAs(String board) {
        Board parsed = new BoardParser(List.of(player1, player2)).parse(board);
        game = new Game(parsed, player1, player2, factory);
        lastPlacementError = null;
    }

    @Entonces("la flota a ubicar es {string}")
    public void fleetToPlaceIs(String expectedNames) {
        Fleet fleet = factory.createFleet();
        assertEquals(expectedNames, fleet.shipNames());
    }

    @Cuando("el Jugador {int} dispara en la fila {int}, columna {int}")
    public void playerFiresAt(int playerId, int row, int column) {
        fire(playerId, new Position(row, column));
    }

    @Cuando("el Jugador {int} dispara en las posiciones")
    public void playerFiresAtPositions(int playerId, DataTable positions) {
        for (Map<String, Integer> row : positions.asMaps(String.class, Integer.class)) {
            fire(playerId, new Position(row.get("fila"), row.get("columna"))); //TODO: chequear
        }
    }

    @Entonces("el resultado del disparo es {word}")
    public void shotResultIs(String result) {
        assertEquals(RESULTS.get(result), lastResult);
    }

    @Entonces("el disparo es rechazado")
    public void shotIsRejected() {
        assertNotNull(lastError, "Se esperaba que el disparo fuera rechazado");
    }

    @Cuando("el Jugador {int} intenta ubicar un {word} {word} en la fila {int}, columna {int}")
    public void playerTriesToPlaceShip(int playerId, String typeName,
            String orientationName, int row, int column) {
        try {
            placeShip(playerId, typeName, orientationName, row, column);
            lastPlacementError = null;
        } catch (InvalidPlacementException | IllegalArgumentException | IllegalStateException e) {
            lastPlacementError = e;
        }
    }

    @Dado("el Jugador {int} ubicó un {word} {word} en la fila {int}, columna {int}")
    public void playerPlacedShip(int playerId, String typeName,
            String orientationName, int row, int column) {
        placeShip(playerId, typeName, orientationName, row, column);
        lastPlacementError = null;
    }

    @Entonces("la ubicación es aceptada")
    public void placementIsAccepted() {
        assertNull(lastPlacementError, "Se esperaba que la ubicación fuera aceptada");
    }

    @Entonces("la ubicación es rechazada por una posición inválida")
    public void placementIsRejectedByPosition() {
        assertTrue(lastPlacementError instanceof InvalidPlacementException,
                "Se esperaba InvalidPlacementException pero fue: " + lastPlacementError);
    }

    @Entonces("la ubicación es rechazada porque el jugador no participa")
    public void placementIsRejectedByPlayer() {
        assertTrue(lastPlacementError instanceof IllegalArgumentException,
                "Se esperaba IllegalArgumentException pero fue: " + lastPlacementError);
    }

    @Entonces("la ubicación es rechazada porque el juego ya comenzó")
    public void placementIsRejectedBecauseGameStarted() {
        assertTrue(lastPlacementError instanceof IllegalStateException,
                "Se esperaba IllegalStateException pero fue: " + lastPlacementError);
    }

    @Entonces("es el turno del Jugador {int}")
    public void itIsTurnOf(int playerId) {
        assertEquals(playerId, game.currentPlayer().id());
    }

    @Entonces("el juego termina y el Jugador {int} es el ganador")
    public void gameIsOverAndWinnerIs(int playerId) throws IllegalAccessException {
        assertTrue(game.isOver());
        Player winner = game.winner();
        assertEquals(playerId, winner.id());
    }

    @Entonces("el juego no termina")
    public void gameIsNotOver() {
        assertFalse(game.isOver());
    }

    @Entonces("el estado del tablero es")
    public void theBoardIs(String expectedBoard) {
        assertEquals(expectedBoard.stripTrailing(), game.board().format());
    }

 // TODO: tmb chequear porque no se por que esto esta aca
    private void placeShip(int playerId, String typeName,
            String orientationName, int row, int column) {
        Player player = playerById(playerId); 
        ShipCatalog type = ShipCatalog.fromDisplayName(typeName);
        Ship ship = factory.createShip(type);
        ship.setOwner(player);
        game.placeShip(player, ship, new Position(row, column), orientationNamed(orientationName));
    }

    private Player playerById(int playerId) { 
        if (playerId == player1.id()) {
            return player1;
        }
        if (playerId == player2.id()) {
            return player2;
        }
        return new Player(playerId, "Jugador " + playerId);
    }

    private Orientation orientationNamed(String name) {
        return Orientation.valueOf(name.toUpperCase(Locale.ROOT));
    }

    // Un disparo rechazado no se propaga: se guarda para que un paso Entonces lo compruebe
    private void fire(int playerId, Position target) {
        Player currentPlayer = game.currentPlayer();
        assertEquals(playerId, currentPlayer.id(), "No es el turno del Jugador " + playerId);
        try {
            lastResult = game.shoot(target);
            lastError = null;
        } catch (InvalidShotException e) {
            lastResult = null;
            lastError = e;
        }
    }
}