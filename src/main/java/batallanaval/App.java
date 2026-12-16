package batallanaval;

import java.util.Scanner;

import batallanaval.controller.GameController;
import batallanaval.view.ConsoleView;

/** Punto de entrada. */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleView view = new ConsoleView(scanner);
        GameController controller = new GameController();
        controller.runSession(view);
    }
}
