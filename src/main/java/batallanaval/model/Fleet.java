package batallanaval.model;

import java.util.List;

/** Conjunto de barcos de un jugador. Es la entrada de los criterios de terminacion. */
public class Fleet {

    private final List<Ship> ships;

    public Fleet(List<Ship> ships) {
        this.ships = List.copyOf(ships);
    }

    public List<Ship> ships() {
        return ships;
    }

    /** Flota formada solo por los barcos del tipo indicado. */
    public Fleet ofType(ShipType type) {
        return new Fleet(ships.stream().filter(ship -> ship.type().equals(type)).toList());
    }

    public boolean isEmpty() {
        return ships.isEmpty();
    }

    /** Verdadero si todos los barcos estan hundidos (en una flota vacia tambien). */
    public boolean isSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }
}
