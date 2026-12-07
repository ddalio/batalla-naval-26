package batallanaval;

import batallanaval.controller.GameController;
import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.CriterionFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipCatalog;
import batallanaval.factory.ShipFactory;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.view.ConsoleView;

/** Punto de entrada. En esta etapa es un piloto que juega la partida del enunciado. */
public class App {

    public static void main(String[] args) {
        Player player1 = new Player(1, "Jugador 1");
        Player player2 = new Player(2, "Jugador 2");

        // Para cambiar de version alcanza con cambiar la factory
        GameFactory factory = new ClassicGameFactory();
        ShipFactory shipFactory = factory.createShipFactory();
        CriterionFactory criterionFactory = factory.createCriterionFactory();

        GameController controller = new GameController(
                new Board(6, 7), player1, player2, shipFactory, criterionFactory);
        ConsoleView view = new ConsoleView(controller);
        controller.setView(view);

        controller.placeShip(player1, ShipCatalog.GENERIC, 1, 1, Orientation.HORIZONTAL);
        controller.placeShip(player2, ShipCatalog.GENERIC, 4, 3, Orientation.HORIZONTAL);

        view.run();
        controller.handleShot(4, 3);
    }
}
