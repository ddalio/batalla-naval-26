package batallanaval.model;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

/**
 * Tablero neutral compartido por los dos jugadores.
 * Es la unica fuente de verdad de los barcos ubicados y de los impactos.
 * No guarda disparos al agua: un tiro fallido no deja marca.
 */
public class Board {

    // La grilla permite buscar por posicion; la lista, armar flotas. Solo place() las modifica.
    private final List<Ship> ships = new ArrayList<>();
    private final int rows;
    private final int columns;
    private final Ship[][] grid;

    /**
     * Crea un tablero vacio.
     * Pre: rows y columns son mayores que 0, si no lanza IllegalArgumentException.
     */
    public Board(int rows, int columns) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("rows y columns deben ser mayores que 0");
        }
        this.rows = rows;
        this.columns = columns;
        this.grid = new Ship[rows][columns];
    }

    public int rows() {
        return rows;
    }

    public int columns() {
        return columns;
    }

    /** Verdadero si la posicion esta dentro de los limites del tablero. */
    public boolean isInside(Position position) {
        if (position.row() < 0 || position.row() >= rows) {
            return false;
        }
        if (position.column() < 0 || position.column() >= columns) {
            return false;
        }

        return true;
    }

    /**
     * Ubica un barco ya creado.
     * Pre: todas las posiciones que ocupa estan dentro del tablero y libres,
     * si no lanza InvalidPlacementException y el tablero no cambia.
     */
    public void place(Ship ship, Position origin, Orientation orientation) {
        ship.setOrientation(orientation);
        ship.setPositions(origin);
        // Se valida todo antes de escribir, para que un error no deje el barco a medias
        for (Position position : ship.positions()) {
            if (!isInside(position)) {
                throw new InvalidPlacementException("El barco se sale del tablero en " + position);
            }
            if (hasShipAt(position)) {
                throw new InvalidPlacementException("La posicion " + position + " ya esta ocupada");
            }
        }

        for (Position position : ship.positions()) {
            grid[position.row()][position.column()] = ship;
        }
        ships.add(ship);
    }

    /** Barco que ocupa la posicion, o null si hay agua o esta fuera del tablero. */
    public Ship shipAt(Position position) {
        if (!isInside(position)) {
            return null;
        }
        return grid[position.row()][position.column()];
    }

    /** Verdadero si hay un barco en la posicion. */
    public boolean hasShipAt(Position position) {
        return shipAt(position) != null;
    }

    /** Verdadero si el jugador tiene un barco en la posicion. */
    public boolean hasShipOf(Player player, Position position) {
        Ship ship = shipAt(position);
        return ship != null && ship.isOwnedBy(player);
    }

    /** Verdadero si hay un barco en la posicion y ya fue impactada en ella. */
    public boolean isHit(Position position) {
        Ship ship = shipAt(position);
        return ship != null && ship.isHitAt(position);
    }

    /**
     * Dispara a la posicion.
     * Pre: esta dentro del tablero y no fue impactada antes,
     * si no lanza InvalidShotException.
     * Devuelve WATER si no hay barco, SUNK si el impacto hunde el barco y HIT en otro caso.
     * Si hay un barco, registra el impacto en el.
     */
    public ShotResult shoot(Position position) {
        if (!isInside(position)) {
            throw new InvalidShotException("No se puede disparar fuera del tablero");
        }
        if (isHit(position)) {
            throw new InvalidShotException("No se puede disparar dos veces a la misma posicion");
        }

        Ship ship = shipAt(position);
        if (ship == null) {
            return ShotResult.WATER;
        }

        ship.hit(position);
        return ship.isSunk() ? ShotResult.SUNK : ShotResult.HIT;
    }

    /** Dibuja el tablero como texto, con numeros de fila y columna. */
    public String format() {
        StringJoiner header = new StringJoiner(" ");
        for (int column = 0; column < columns; column++) {
            header.add(String.format("%2d", column));
        }
        StringBuilder text = new StringBuilder("   ").append(header);
        for (int row = 0; row < rows; row++) {
            text.append('\n').append(String.format("%2d ", row));
            StringJoiner cells = new StringJoiner(" ");
            for (int column = 0; column < columns; column++) {
                String cell = formatCell(new Position(row, column));
                cells.add(cell);
            }
            text.append(cells);
        }
        return text.toString();
    }

    // Un barco intacto se muestra como símbolo + id del jugador, por ejemplo S1.
    private String formatCell(Position position) {
        Ship ship = shipAt(position);
        if (ship == null) {
            return "--";
        }
        if (isHit(position)) {
            return "XX";
        }
        return ship.label();
    }

    /** Flota con todos los barcos del jugador, hundidos o no. */
    public Fleet fleetOf(Player player) {
        List<Ship> playerShips = new ArrayList<>();

        for (Ship ship : ships) {
            if (ship.owner().equals(player)) {
                playerShips.add(ship);
            }
        }

        return new Fleet(playerShips);
    }
}
