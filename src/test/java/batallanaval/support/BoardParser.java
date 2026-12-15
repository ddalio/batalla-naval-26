package batallanaval.support;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Capital;
import batallanaval.model.ships.Cruiser;
import batallanaval.model.ships.Generic;
import batallanaval.model.ships.Null;
import batallanaval.model.ships.Submarine;

/** Convierte un tablero escrito como texto en un {@link Board} con barcos ubicados. */
public class BoardParser {

    private static final String WATER = "--";

    private final Map<Integer, Player> playersById = new HashMap<>();
    private final Map<String, ShipCatalog> typesBySymbol = new HashMap<>();

    public BoardParser(List<Player> players) {
        for (Player player : players) {
            playersById.put(player.id(), player);
        }
        for (ShipCatalog type : ShipCatalog.values()) {
            typesBySymbol.put(createShip(type).symbol(), type);
        }
    }

    public Board parse(String text) {
        String[] lines = text.strip().split("\\R");
        List<String[]> rows = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.strip();
            if (!trimmed.isEmpty()) {
                rows.add(trimmed.split("\\s+"));
            }
        }

        String[][] cells = rows.toArray(new String[0][]);
        int rowCount = cells.length;
        int columnCount = cells[0].length;
        Board board = new Board(rowCount, columnCount);
        boolean[][] used = new boolean[rowCount][columnCount];

        for (int row = 0; row < rowCount; row++) {
            if (cells[row].length != columnCount) {
                throw new IllegalArgumentException("Todas las filas deben tener el mismo ancho");
            }
            for (int column = 0; column < columnCount; column++) {
                String token = cells[row][column];
                if (WATER.equals(token) || used[row][column]) {
                    continue;
                }
                placeShipAt(board, cells, used, token, new Position(row, column));
            }
        }

        return board;
    }

    private void placeShipAt(Board board, String[][] cells, boolean[][] used,
                             String token, Position origin) {
        ShipCatalog type = typesBySymbol.get(token.substring(0, 1));
        if (type == null) {
            throw new IllegalArgumentException("Simbolo desconocido: " + token);
        }
        Player owner = ownerOf(token);

        for (Orientation orientation : Orientation.values()) {
            Ship ship = createShip(type);
            ship.setOwner(owner);
            ship.setOrientation(orientation);
            ship.setPositions(origin);
            if (allMatch(ship.positions(), cells, used, token)) {
                for (Position position : ship.positions()) {
                    used[position.row()][position.column()] = true;
                }
                board.place(ship, origin, orientation);
                return;
            }
        }

        throw new IllegalArgumentException("No se pudo ubicar " + token + " en " + origin);
    }

    private boolean allMatch(List<Position> positions, String[][] cells,
                             boolean[][] used, String token) {
        for (Position position : positions) {
            if (position.row() < 0 || position.row() >= cells.length) {
                return false;
            }
            if (position.column() < 0 || position.column() >= cells[0].length) {
                return false;
            }
            if (used[position.row()][position.column()]) {
                return false;
            }
            if (!token.equals(cells[position.row()][position.column()])) {
                return false;
            }
        }
        return true;
    }

    private Player ownerOf(String token) {
        int id = Integer.parseInt(token.substring(1));
        return playersById.getOrDefault(id, new Player(id, "Jugador " + id));
    }

    private Ship createShip(ShipCatalog type) {
        return switch (type) {
            case GENERIC -> new Generic();
            case SUBMARINE -> new Submarine();
            case CRUISER -> new Cruiser();
            case CAPITAL -> new Capital();
            case NULL -> new Null();
        };
    }
}
