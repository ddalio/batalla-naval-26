package batallanaval;

import java.util.Arrays;

/**
 * Juego minimo y descartable para validar la infraestructura de la etapa 1.
 * Se reemplaza por el modelo real (Board, Ship, etc.) a partir de la etapa 2.
 */
public class PilotGame {

    private static final String WATER = "--";
    private static final String HIT = "XX";

    private final String[][] cells;
    private Integer winner;

    /** Crea el juego a partir de un tablero en texto: filas separadas por salto de linea, celdas por espacio. */
    public PilotGame(String boardText) {
        cells = boardText.strip().lines()
                .map(line -> line.strip().split("\\s+"))
                .toArray(String[][]::new);
    }

    /** El jugador dispara a una coordenada (base 0). Si hunde el ultimo barco enemigo, gana. */
    public void fire(int player, int row, int column) {
        String cell = cells[row][column];
        if (cell.equals(WATER) || cell.equals(HIT)) {
            return;
        }
        cells[row][column] = HIT;
        int enemy = ownerOf(cell);
        if (!hasShipsOf(enemy)) {
            winner = player;
        }
    }

    public boolean isOver() {
        return winner != null;
    }

    public int getWinner() {
        return winner;
    }

    @Override
    public String toString() {
        return String.join("\n", Arrays.stream(cells).map(row -> String.join(" ", row)).toList());
    }

    // El dueno es el ultimo caracter de la celda: R1 -> 1, S2 -> 2
    private int ownerOf(String cell) {
        return Character.getNumericValue(cell.charAt(1));
    }

    private boolean hasShipsOf(int player) {
        return Arrays.stream(cells).flatMap(Arrays::stream)
                .anyMatch(cell -> !cell.equals(WATER) && !cell.equals(HIT) && ownerOf(cell) == player);
    }
}
