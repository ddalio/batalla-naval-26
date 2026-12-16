package batallanaval.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;

/**
 * Vista por consola. Solo se encarga de mostrar datos y leer entrada;
 * no conoce el flujo de la partida (eso lo maneja el controlador).
 */
public class ConsoleView implements GameView {

    private final Scanner scanner;

    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void showBoard(String board) {
        System.out.println(board);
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
    public void showPlacementPrompt(Player player, Ship ship) {
        System.out.print(player.name() + ", ubica " + ship.name()
                + " (largo " + ship.length() + ") en fila columna orientacion (H/V): ");
    }

    @Override
    public void showShotPrompt(Player player) {
        System.out.print(player.name() + ", dispara (fila columna): ");
    }

    @Override
    public int readCoordinate() {
        while (true) {
            int coordinate = readInt();
            if (coordinate < 0) {
                showError("La coordenada no puede ser negativa.");
                continue;
            }
            return coordinate;
        }
    }

    @Override
    public Orientation readOrientation() {
        while (true) {
            String value = scanner.next();
            if (value.equalsIgnoreCase("H")) {
                return Orientation.HORIZONTAL;
            }
            if (value.equalsIgnoreCase("V")) {
                return Orientation.VERTICAL;
            }
            showError("Orientacion invalida. Usa H o V.");
        }
    }

    @Override
    public void showVersions(List<String> options) {
        System.out.println("Elige la version:");
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
        System.out.print("Opcion: ");
    }

    @Override
    public int readVersionChoice() {
        return readInt();
    }

    @Override
    public void showReplayPrompt() {
        System.out.print("Jugar otra vez? (s/n): ");
    }

    @Override
    public boolean readReplayChoice() {
        return scanner.hasNext() && scanner.next().equalsIgnoreCase("s");
    }

    private int readInt() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                showError("Entrada invalida. Usa un numero.");
                scanner.nextLine();
            }
        }
    }

    @Override
    public void onShot(Player shooter, Position target, ShotResult result) {
        System.out.println(shooter.name() + " dispara en fila " + target.row()
                + ", columna " + target.column() + ": " + result);
    }

    @Override
    public void onGameOver(Player winner) {
        if(winner == null){
            System.out.println("El juego todavía no ha terminado");    
        }else{
            System.out.println("Gano " + winner.name());
        }
    }
}
