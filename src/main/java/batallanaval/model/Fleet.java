package batallanaval.model;

import java.util.List;

/** Conjunto de barcos de un jugador */
public class Fleet {

    private final List<Ship> ships;

    public Fleet(List<Ship> ships) {
        this.ships = List.copyOf(ships);
    }

    public List<Ship> ships() {
        return ships;
    }

    /** Flota formada solo por los barcos del tipo indicado. */
    public Fleet ofType(Class<? extends Ship> type) {
        return new Fleet(ships.stream().filter(type::isInstance).toList());
    }

    public boolean isEmpty() {
        return ships.isEmpty();
    }

    /** Verdadero si todos los barcos estan hundidos (en una flota vacia tambien). */
    public boolean isSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }
}
