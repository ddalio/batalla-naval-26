package batallanaval.support;

import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.ShipType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Arma un Board a partir del texto del enunciado (dos caracteres por celda).
 * Cada celda de barco es simbolo + id del jugador, por ejemplo S1 o K2.
 * Los barcos se leen en orden de filas; cada uno se busca primero horizontal y
 * despues vertical, tomando tantas celdas iguales como largo tiene su tipo.
 */
public class BoardParser {

    private static final String WATER = "--";

    private final Map<Integer, Player> playersById = new HashMap<>();
    private final Map<String, ShipType> typesBySymbol = new HashMap<>();

    public BoardParser(List<Player> players, List<ShipType> types) {
        players.forEach(player -> playersById.put(player.id(), player));
        types.forEach(type -> typesBySymbol.put(type.symbol(), type));
    }

    public Board parse(String text) {
        String[][] cells = text.strip().lines()
                .map(line -> line.strip().split("\\s+"))
                .toArray(String[][]::new);
        int rows = cells.length;
        int columns = cells[0].length;

        Board board = new Board(rows, columns);
        boolean[][] used = new boolean[rows][columns];

        for (int row = 0; row < rows; row++) {
            if (cells[row].length != columns) {
                throw new IllegalArgumentException("La fila " + row + " no tiene " + columns + " celdas");
            }
            for (int column = 0; column < columns; column++) {
                if (!cells[row][column].equals(WATER) && !used[row][column]) {
                    placeShipAt(board, cells, used, new Position(row, column));
                }
            }
        }
        return board;
    }

    private void placeShipAt(Board board, String[][] cells, boolean[][] used, Position origin) {
        String token = cells[origin.row()][origin.column()];
        ShipType type = typesBySymbol.get(token.substring(0, 1));
        Player owner = playersById.get(Character.getNumericValue(token.charAt(1)));
        if (type == null || owner == null) {
            throw new IllegalArgumentException("Celda no valida en un estado inicial: " + token);
        }

        for (Orientation orientation : Orientation.values()) {
            List<Position> positions = type.footprint(origin, orientation);
            if (allMatch(positions, token, cells, used)) {
                positions.forEach(position -> used[position.row()][position.column()] = true);
                board.place(owner, type, origin, orientation);
                return;
            }
        }
        throw new IllegalArgumentException("No se pudo armar el barco " + token + " en " + origin);
    }

    // Todas las posiciones estan dentro del texto, sin usar, y con la misma celda
    private boolean allMatch(List<Position> positions, String token, String[][] cells, boolean[][] used) {
        return positions.stream().allMatch(position ->
                position.row() < cells.length
                        && position.column() < cells[0].length
                        && !used[position.row()][position.column()]
                        && cells[position.row()][position.column()].equals(token));
    }
}
