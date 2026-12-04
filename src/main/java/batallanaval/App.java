package batallanaval;

import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipCatalog;
import batallanaval.model.Board;
import batallanaval.model.Game;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.view.BoardFormatter;

/** Punto de entrada. En esta etapa es un piloto que juega la partida del enunciado. */
public class App {

    public static void main(String[] args) {
        Player player1 = new Player(1, "Jugador 1");
        Player player2 = new Player(2, "Jugador 2");
        // Para cambiar de version alcanza con cambiar la factory
        GameFactory factory = new ClassicGameFactory();
        Game game = new Game(new Board(6, 7), player1, player2, factory.createTerminationCriterion());
        BoardFormatter formatter = new BoardFormatter();

        game.placeShip(player1, ShipCatalog.GENERIC, new Position(1, 1), Orientation.HORIZONTAL);
        game.placeShip(player2, ShipCatalog.GENERIC, new Position(4, 3), Orientation.HORIZONTAL);
        System.out.println("Tablero inicial:\n" + formatter.format(game.board()));

        game.shoot(new Position(4, 3));
        System.out.println("\nEl " + player1.name() + " dispara en la fila 4, columna 3:\n"
                + formatter.format(game.board()));

        game.winner().ifPresent(winner -> System.out.println("\nGano el " + winner.name()));
    }
}
