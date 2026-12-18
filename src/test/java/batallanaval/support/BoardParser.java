package batallanaval.support;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import batallanaval.factory.GameFactory;
import batallanaval.model.Board;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;

/** Convierte un tablero escrito como texto en un {@link Board} con barcos ubicados. */
public class BoardParser {

    private static final String WATER = "--";

    private final GameFactory factory;
    private final Map<Integer, Player> players = new HashMap<>();
    private final Map<String, ShipCatalog> typesBySymbol = new HashMap<>();

    public BoardParser(GameFactory factory) {
        this.factory = factory;
        indexShipTypes();
    }

    public Board parse(String text) {
        String[][] cells = split(text);
        Board board = new Board(cells.length, cells[0].length);
        placeShips(board, cells);
        return board;
    }

    private void indexShipTypes() {
        for (ShipCatalog type : ShipCatalog.values()) {
            Ship ship = factory.createShip(type);
            typesBySymbol.put(ship.symbol(), type);
        }
    }

    private void placeShips(Board board, String[][] cells) {
        for (int row = 0; row < cells.length; row++) {
            for (int column = 0; column < cells[row].length; column++) {
                placeShipIfNeeded(board, cells, row, column);
            }
        }
    }

    private void placeShipIfNeeded(Board board, String[][] cells, int row, int column) {
        String token = cells[row][column];
        if (WATER.equals(token)) {
            return;
        }

        Position origin = new Position(row, column);
        if (board.shipAt(origin).isPresent()) {
            return;
        }
        placeShipAt(board, cells, token, origin);
    }

    private String[][] split(String text) {
        List<String> lines = nonEmptyLines(text);
        String[][] cells = cellsOf(lines);
        checkWidths(cells);
        return cells;
    }

    private List<String> nonEmptyLines(String text) {
        List<String> lines = new ArrayList<>();
        for (String line : text.strip().split("\\R")) {
            String trimmed = line.strip();
            if (!trimmed.isEmpty()) {
                lines.add(trimmed);
            }
        }
        return lines;
    }

    private String[][] cellsOf(List<String> lines) {
        String[][] cells = new String[lines.size()][];
        for (int index = 0; index < lines.size(); index++) {
            cells[index] = lines.get(index).split("\\s+");
        }
        return cells;
    }

    private void checkWidths(String[][] cells) {
        int width = cells[0].length;
        for (String[] row : cells) {
            if (row.length != width) {
                throw new IllegalArgumentException("Todas las filas deben tener el mismo ancho");
            }
        }
    }

    private void placeShipAt(Board board, String[][] cells, String token, Position origin) {
        ShipCatalog type = typeOf(token);
        Player owner = ownerOf(token);

        for (Orientation orientation : Orientation.values()) {
            Ship ship = newShip(type, owner, orientation, origin);
            if (matches(board, ship, cells, token)) {
                board.place(ship, origin, orientation);
                return;
            }
        }

        throw new IllegalArgumentException("No se pudo ubicar " + token + " en " + origin);
    }

    private Ship newShip(ShipCatalog type, Player owner, Orientation orientation, Position origin) {
        Ship ship = factory.createShip(type);
        ship.setOwner(owner);
        ship.setOrientation(orientation);
        ship.setPositions(origin);
        return ship;
    }

    private boolean matches(Board board, Ship ship, String[][] cells, String token) {
        for (Position position : ship.positions()) {
            if (!hasTokenAt(board, cells, token, position)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasTokenAt(Board board, String[][] cells, String token, Position position) {
        if (!board.isInside(position)) {
            return false;
        }
        if (board.shipAt(position).isPresent()) {
            return false;
        }
        return token.equals(cells[position.row()][position.column()]);
    }

    private ShipCatalog typeOf(String token) {
        String symbol = token.substring(0, 1);
        ShipCatalog type = typesBySymbol.get(symbol);
        if (type == null) {
            throw new IllegalArgumentException("Simbolo desconocido: " + token);
        }
        return type;
    }

    private Player ownerOf(String token) {
        int id = Integer.parseInt(token.substring(1));
        Player player = players.get(id);
        if (player == null) {
            player = new Player(id, "Jugador " + id);
            players.put(id, player);
        }
        return player;
    }
}
