package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.PilotGame;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

/** Pasos que conectan los escenarios Gherkin con el juego. */
public class GameSteps {

    private PilotGame game;

    @Dado("el tablero del juego comienza en el estado")
    public void theBoardStartsAs(String board) {
        game = new PilotGame(board);
    }

    @Cuando("el Jugador {int} dispara en la fila {int}, columna {int}")
    public void playerFiresAt(int player, int row, int column) {
        game.fire(player, row, column);
    }

    @Entonces("el juego termina y el Jugador {int} es el ganador")
    public void gameIsOverAndWinnerIs(int player) {
        assertTrue(game.isOver());
        assertEquals(player, game.getWinner());
    }

    @Entonces("el estado del tablero es")
    public void theBoardIs(String expectedBoard) {
        assertEquals(expectedBoard.strip(), game.toString());
    }
}
