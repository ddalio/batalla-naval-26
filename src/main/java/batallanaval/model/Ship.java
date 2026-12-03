package batallanaval.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Barco ubicado en el tablero. Sus posiciones salen de la forma de su tipo. */
public class Ship {

    private final Player owner;
    private final ShipType type;
    private final List<Position> positions;
    private final Set<Position> hits = new HashSet<>();

    public Ship(Player owner, ShipType type, Position origin, Orientation orientation) {
        this.owner = owner;
        this.type = type;
        this.positions = type.footprint(origin, orientation);
    }

    public Player owner() {
        return owner;
    }

    public ShipType type() {
        return type;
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
}
