package batallanaval;

import java.util.NoSuchElementException;
import java.util.Scanner;

import batallanaval.controller.GameController;
import batallanaval.factory.GameCatalog;
import batallanaval.view.ConsoleMenu;
import batallanaval.view.ConsoleView;

/** Punto de entrada. Elige una version y juega partidas en un ciclo. */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu(scanner);
        ConsoleView view = new ConsoleView(scanner);

        try {
            boolean replay = true;
            while (replay) {
                int version = menu.chooseVersion(GameCatalog.options());
                GameController controller = new GameController(version);
                controller.setView(view);
                controller.play();

                replay = menu.confirm("Jugar otra vez? (s/n): ");
            }
        } catch (NoSuchElementException e) {
            // Fin de la entrada: se cierra la aplicacion.
        }
    }
}
