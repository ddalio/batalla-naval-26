package batallanaval;


import batallanaval.controller.GameController;
import batallanaval.view.ConsoleView;
import batallanaval.view.GameView;

/** Punto de entrada. */
public class App {

    public static void main(String[] args) {
        GameView view = new ConsoleView();
        GameController controller = new GameController(view);
        controller.runSession();
    }
}
