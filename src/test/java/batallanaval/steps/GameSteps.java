package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.ShipCatalog;
import batallanaval.model.Game;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.ShipType;
import batallanaval.model.ShotResult;
import batallanaval.rules.AnyOf;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;
import batallanaval.support.BoardParser;
import batallanaval.view.BoardFormatter;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.util.List;
import java.util.Map;

/** Pasos que conectan los escenarios Gherkin con el juego. */
public class GameSteps {

    private static final Map<String, ShotResult> RESULTS = Map.of(
            "agua", ShotResult.WATER,
            "impacto", ShotResult.HIT,
            "hundido", ShotResult.SUNK);

    private final Player player1 = new Player(1, "Jugador 1");
    private final Player player2 = new Player(2, "Jugador 2");
    private final BoardFormatter formatter = new BoardFormatter();

    // Por defecto rige la condicion clasica; un paso "Dado que el juego termina..." la cambia
    private TerminationCriterion criterion = new FleetSunk();
    private Game game;
    private ShotResult lastResult;
    private InvalidShotException lastError;

    @Dado("que el juego termina cuando se hunde toda la flota enemiga")
    public void endsWhenFleetIsSunk() {
        criterion = new FleetSunk();
    }

    @Dado("que el juego termina cuando se hunde el barco Capital enemigo")
    public void endsWhenCapitalIsSunk() {
        criterion = new TypeSunk(ShipCatalog.CAPITAL);
    }

    @Dado("que el juego termina cuando se hunde la flota enemiga o el barco Capital")
    public void endsWhenFleetOrCapitalIsSunk() {
        criterion = new AnyOf(new FleetSunk(), new TypeSunk(ShipCatalog.CAPITAL));
    }

    @Dado("que el juego termina cuando se hunden todos los barcos de tipo {string}")
    public void endsWhenTypeIsSunk(String typeName) {
        criterion = new TypeSunk(typeNamed(typeName));
    }

    @Dado("el tablero del juego comienza en el estado")
    public void theBoardStartsAs(String board) {
        BoardParser parser = new BoardParser(List.of(player1, player2), ShipCatalog.all());
        game = new Game(parser.parse(board), player1, player2, criterion);
    }

    @Cuando("el Jugador {int} dispara en la fila {int}, columna {int}")
    public void playerFiresAt(int playerId, int row, int column) {
        fire(playerId, new Position(row, column));
    }

    @Cuando("el Jugador {int} dispara en las posiciones")
    public void playerFiresAtPositions(int playerId, DataTable positions) {
        for (Map<String, Integer> row : positions.asMaps(String.class, Integer.class)) {
            fire(playerId, new Position(row.get("fila"), row.get("columna")));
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

    @Entonces("es el turno del Jugador {int}")
    public void itIsTurnOf(int playerId) {
        assertEquals(playerId, game.currentPlayer().id());
    }

    @Entonces("el juego termina y el Jugador {int} es el ganador")
    public void gameIsOverAndWinnerIs(int playerId) {
        assertTrue(game.isOver());
        assertEquals(playerId, game.winner().orElseThrow().id());
    }

    @Entonces("el juego no termina")
    public void gameIsNotOver() {
        assertFalse(game.isOver());
        assertTrue(game.winner().isEmpty());
    }

    @Entonces("el estado del tablero es")
    public void theBoardIs(String expectedBoard) {
        assertEquals(expectedBoard.strip(), formatter.format(game.board()));
    }

    // Un disparo rechazado no se propaga: se guarda para que un paso Entonces lo compruebe
    private void fire(int playerId, Position target) {
        assertEquals(playerId, game.currentPlayer().id(), "No es el turno del Jugador " + playerId);
        try {
            lastResult = game.shoot(target);
            lastError = null;
        } catch (InvalidShotException e) {
            lastResult = null;
            lastError = e;
        }
    }

    private ShipType typeNamed(String name) {
        return ShipCatalog.all().stream()
                .filter(type -> type.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de barco desconocido: " + name));
    }
}
