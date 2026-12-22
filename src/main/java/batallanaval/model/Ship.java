package batallanaval.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Barco ubicado en el tablero. Concentra el estado (dueno, posiciones e impactos);
 * cada subclase fija su nombre, simbolo y longitud.
 */
public abstract class Ship {

    private Player owner;
    private List<Position> positions;
    private Orientation orientation;
    private Set<Position> hits = new HashSet<>();
    protected int length;

    protected Ship() { }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public Player owner() {
        return owner;
    }

    public boolean isOwnedBy(Player player) {
        return owner.equals(player);
    }

    public List<Position> positions() {
        return positions;
    }

    public Orientation orientation() {
        return orientation;
    }
    
    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public void setPositions(Position origin) {
        this.positions = footprint(origin, orientation, length());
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
    
    /** Devuelve las posiciones que ocupa el barco segun su longitud y orientacion. */
    private static List<Position> footprint(Position origin, Orientation orientation, int length) {
        Objects.requireNonNull(origin, "origin no puede ser nulo");
        Objects.requireNonNull(orientation, "orientation no puede ser nula");
        if (length < 0) {
            throw new IllegalArgumentException("length no puede ser negativa: " + length);
        }

        int rowStep = (orientation == Orientation.VERTICAL) ? 1 : 0;
        int colStep = (orientation == Orientation.HORIZONTAL) ? 1 : 0;

        List<Position> result = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            result.add(origin.shifted(rowStep * i, colStep * i));
        }
        return List.copyOf(result);
    }

    public String name() {
        ShipCatalog type = type();
        return type.displayName();
    }

    // como se ve en el board 
    public String label(){
        return symbol() + owner.id();
    }


    public abstract ShipCatalog type();

    public abstract String symbol();

    public abstract int length();
}
