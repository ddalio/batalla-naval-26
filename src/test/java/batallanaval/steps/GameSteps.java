package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.factory.CapitalGameFactory;
import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.FleetOrCapitalGameFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipCatalog;
import batallanaval.factory.ShipFactory;
import batallanaval.factory.StandardShipFactory;
import batallanaval.factory.TypeHuntGameFactory;
import batallanaval.model.Game;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;
import batallanaval.support.BoardParser;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Pasos que conectan los escenarios Gherkin con el juego. */
public class GameSteps {

    private static final Map<String, ShotResult> RESULTS = Map.of(
            "agua", ShotResult.WATER,
            "impacto", ShotResult.HIT,
            "hundido", ShotResult.SUNK);

    private final Player player1 = new Player(1, "Jugador 1");
    private final Player player2 = new Player(2, "Jugador 2");

    // Por defecto rige la version 1; un paso "Dado que se juega la version..." la cambia
    private GameFactory factory = new ClassicGameFactory();
    private Game game;
    private ShotResult lastResult;
    private InvalidShotException lastError;
    private IllegalArgumentException factoryError;

    @Dado("que se juega la versión {int}")
    public void versionIs(int version) {
        factory = switch (version) {
            case 1 -> new ClassicGameFactory();
            case 2 -> new CapitalGameFactory();
            case 3 -> new FleetOrCapitalGameFactory();
            default -> throw new IllegalArgumentException("Version desconocida: " + version);
        };
    }

    @Dado("que se juega la versión 4 buscando el tipo {string}")
    public void versionFourHuntingType(String typeName) {
        try {
            factory = new TypeHuntGameFactory(typeNamed(typeName));
        } catch (IllegalArgumentException e) {
            factoryError = e;
        }
    }

    @Dado("el tablero del juego comienza en el estado")
    public void theBoardStartsAs(String board) {
        BoardParser parser = new BoardParser(
                List.of(player1, player2), ShipCatalog.all(), factory.createShipFactory());
        game = new Game(parser.parse(board), player1, player2,
                factory.createCriterionFactory().createTerminationCriterion());
    }

    @Entonces("la flota a ubicar es {string}")
    public void fleetToPlaceIs(String expectedNames) {
        ShipFactory shipFactory = factory.createShipFactory();
        String names = shipFactory.fleet().stream()
                .map(type -> shipName(shipFactory, type))
                .collect(Collectors.joining(", "));
        assertEquals(expectedNames, names);
    }

    @Entonces("la versión es rechazada")
    public void versionIsRejected() {
        assertNotNull(factoryError, "Se esperaba que la factory rechazara el tipo");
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
        assertEquals(expectedBoard.stripTrailing(), game.board().format());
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

    private String shipName(ShipFactory shipFactory, Class<? extends Ship> type) {
        return shipFactory.create(type, player1, new Position(0, 0), Orientation.HORIZONTAL).name();
    }

    private Class<? extends Ship> typeNamed(String name) {
        ShipFactory shipFactory = new StandardShipFactory();
        return ShipCatalog.all().stream()
                .filter(type -> shipName(shipFactory, type).equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de barco desconocido: " + name));
    }
}
