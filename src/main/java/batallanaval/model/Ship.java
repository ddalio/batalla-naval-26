package batallanaval.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * Barco ubicado en el tablero. Concentra el estado (dueno, posiciones e impactos);
 * cada subclase fija su nombre, simbolo y longitud.
 */
public abstract class Ship {

    private final Player owner;
    private final List<Position> positions;
    private final Set<Position> hits = new HashSet<>();

    protected Ship(Player owner, Position origin, Orientation orientation, int length) {
        this.owner = owner;
        this.positions = footprint(origin, orientation, length);
    }

    public Player owner() {
        return owner;
    }

    public List<Position> positions() {
        return positions;
    }

    public boolean occupies(Position position) {
        return positions.contains(position);
    }

    /** Registra un impacto. Precondicion: el barco ocupa la posicion. */
    public void hit(Position position) {
        if (!occupies(position)) {
            throw new IllegalArgumentException("El barco no ocupa " + position);
        }
        hits.add(position);
    }

    public boolean isHitAt(Position position) {
        return hits.contains(position);
    }

    public boolean isSunk() {
        return hits.size() == positions.size();
    }

    /** Posiciones que ocupa el barco segun su longitud, sin validar limites. */
    public List<Position> footprint(Position origin, Orientation orientation) {
        return footprint(origin, orientation, length());
    }

    private static List<Position> footprint(Position origin, Orientation orientation, int length) {
        boolean horizontal = orientation == Orientation.HORIZONTAL;
        return IntStream.range(0, length)
                .mapToObj(i -> horizontal ? origin.shifted(0, i) : origin.shifted(i, 0))
                .toList();
    }

    public abstract String name();

    public abstract String symbol();

    public abstract int length();
}
