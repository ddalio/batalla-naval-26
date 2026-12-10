package batallanaval.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import batallanaval.controller.GameController;
import batallanaval.factory.GameFactory;
import batallanaval.factory.GameOption;
import batallanaval.model.Board;
import batallanaval.model.InvalidPlacementException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;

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

    @Override
    public void showVersions(List<GameOption> options) {
        System.out.println("Elige la version:");
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i).label());
        }
        System.out.print("Opcion: ");
    }

    @Override
    public GameFactory chooseVersion(List<GameOption> options) {
        while (true) {
            showVersions(options);
            int index = readInt() - 1;
            if (index < 0 || index >= options.size()) {
                System.out.println("Opcion invalida.");
                continue;
            }
            GameOption option = options.get(index);
            String choice = option.needsChoice() ? chooseExtra(option) : null;
            return option.create(choice);
        }
    }

    private String chooseExtra(GameOption option) {
        while (true) {
            System.out.println("Elige el tipo objetivo:");
            for (int i = 0; i < option.choices().size(); i++) {
                System.out.println((i + 1) + ". " + option.choices().get(i));
            }
            System.out.print("Opcion: ");
            int index = readInt() - 1;
            if (index >= 0 && index < option.choices().size()) {
                return option.choices().get(index);
            }
            System.out.println("Opcion invalida.");
        }
    }

    private int readInt() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Usa un numero.");
                scanner.nextLine();
            }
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
        //System.out.println(board.format());
        System.out.println(controller.showBoard());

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
