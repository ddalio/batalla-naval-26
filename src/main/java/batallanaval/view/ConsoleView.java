package batallanaval.view;

import batallanaval.controller.GameController;
import batallanaval.model.Board;
import batallanaval.model.InvalidPlacementException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Vista por consola. Es solo una de las vistas posibles del juego. */
public class ConsoleView implements GameView {

    private final GameController controller;
    private final Scanner scanner;

    public ConsoleView(GameController controller) {
        this(controller, new Scanner(System.in));
    }

    /** Permite inyectar la entrada para los tests. */
    public ConsoleView(GameController controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    /** Ciclo completo de la partida: ubicacion de barcos, turnos y ganador. */
    public void run() {
        try {
            placeFleets();
            controller.start();
            playTurns();
        } catch (NoSuchElementException e) {
            System.out.println("Fin de la entrada. Partida interrumpida.");
        }
    }

    // Cada jugador ubica todos los barcos que define su version
    private void placeFleets() {
        for (Player player : controller.players()) {
            for (Class<? extends Ship> type : controller.fleet()) {
                placeShip(player, type);
            }
        }
    }

    private void placeShip(Player player, Class<? extends Ship> type) {
        while (true) {
            System.out.print(player.name() + ", ubica " + controller.describeShip(type)
                    + " en fila columna orientacion (H/V): ");
            try {
                int row = scanner.nextInt();
                int column = scanner.nextInt();
                Orientation orientation = scanner.next().equalsIgnoreCase("V")
                        ? Orientation.VERTICAL
                        : Orientation.HORIZONTAL;
                controller.placeShip(player, type, row, column, orientation);
                showBoard(controller.board());
                return;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Usa numeros enteros para fila y columna.");
                scanner.nextLine();
            } catch (InvalidPlacementException e) {
                System.out.println("Ubicacion invalida: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    // Se dispara de a un jugador por vez hasta que alguien gana
    private void playTurns() {
        while (!controller.isOver()) {
            Player player = controller.currentPlayer();
            System.out.print(player.name() + ", dispara (fila columna): ");
            try {
                int row = scanner.nextInt();
                int column = scanner.nextInt();
                controller.handleShot(row, column);
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Usa numeros enteros para fila y columna.");
                scanner.nextLine();
            }
        }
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
