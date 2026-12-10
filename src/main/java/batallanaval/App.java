package batallanaval;

import batallanaval.controller.GameController;
import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
import batallanaval.model.Board;
import batallanaval.model.Game;
import batallanaval.model.Player;
import batallanaval.view.ConsoleView;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Punto de entrada. Selecciona version por Abstract Factory y juega partidas en un ciclo. */
public class App {

    public static void main(String[] args) {
        Player player1 = new Player(1, "Jugador 1");
        Player player2 = new Player(2, "Jugador 2");
        Scanner scanner = new Scanner(System.in);
        ConsoleView selector = new ConsoleView(null, scanner);

        boolean replay = true;
        while (replay) {
            GameFactory factory;
            try {
                factory = selector.chooseVersion(GameCatalog.options());
            } catch (NoSuchElementException e) {
                break;
            }

            Game game = new Game(new Board(6, 7), player1, player2, factory);
            GameController controller = new GameController(game);
            ConsoleView view = new ConsoleView(controller, scanner);
            controller.setView(view);
            view.run();

            System.out.print("Jugar otra vez? (s/n): ");
            replay = scanner.hasNext() && scanner.next().equalsIgnoreCase("s");
        }
    }
}
