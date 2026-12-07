package batallanaval.view;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.ShotResult;

/** Vista por consola. Es solo una de las vistas posibles del juego. */
public class ConsoleView implements GameView {

    private final GameController controller;

    public ConsoleView(GameController controller) {
        this.controller = controller;
    }

    /** Arranca la partida mostrando el estado inicial. */
    public void run() {
        controller.start();
    }

    @Override
    public void showBoard(Board board) {
        System.out.println(board.format());
    }

    @Override
    public void showTurn(Player player) {
        System.out.println("Turno de " + player.name());
    }

    @Override
    public void showError(String message) {
        System.out.println("Error: " + message);
    }

    @Override
    public void onShot(Player shooter, Position target, ShotResult result) {
        System.out.println(shooter.name() + " dispara en fila " + target.row()
                + ", columna " + target.column() + ": " + result);
    }

    @Override
    public void onGameOver(Player winner) {
        System.out.println("Gano " + winner.name());
    }
}
