package batallanaval;

import batallanaval.controller.GameController;
import batallanaval.factory.ClassicGameFactory;
import batallanaval.factory.CriterionFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipFactory;
import batallanaval.model.Board;
import batallanaval.model.Player;
import batallanaval.view.ConsoleView;
import java.util.Scanner;

/** Punto de entrada. Juega partidas completas por consola en un ciclo. */
public class App {

    public static void main(String[] args) {
        Player player1 = new Player(1, "Jugador 1");
        Player player2 = new Player(2, "Jugador 2");

        // Para cambiar de version alcanza con cambiar la factory
        GameFactory factory = new ClassicGameFactory();
        ShipFactory shipFactory = factory.createShipFactory();
        CriterionFactory criterionFactory = factory.createCriterionFactory();

        Scanner scanner = new Scanner(System.in);
        boolean replay = true;
        while (replay) {
            GameController controller = new GameController(
                    new Board(6, 7), player1, player2, shipFactory, criterionFactory);
            ConsoleView view = new ConsoleView(controller, scanner);
            controller.setView(view);
            view.run();

            System.out.print("Jugar otra vez? (s/n): ");
            replay = scanner.hasNext() && scanner.next().equalsIgnoreCase("s");
        }
    }
}
