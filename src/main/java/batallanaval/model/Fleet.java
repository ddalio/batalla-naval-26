package batallanaval.model;

import java.util.ArrayList;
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
<<<<<<< HEAD
    public Fleet ofType(Class<? extends Ship> type) {
        List<Ship> shipOfType = new ArrayList<>();

        for (Ship ship : ships) {
            if (ship.getClass().equals(type)) {
                shipOfType.add(ship);
            }
        }

        return new Fleet(shipOfType);
=======
    public Fleet ofType(ShipCatalog type) {
        List<Ship> matchingShips = new ArrayList<>();
        if (type != null) {
            for (Ship ship : ships) {
                if (ship.type() == type) {
                    matchingShips.add(ship);
                }
            }
        }
        return new Fleet(matchingShips);
>>>>>>> refactor-ships
    }

    public boolean isEmpty() {
        return ships.isEmpty();
    }

    /** Verdadero si todos los barcos estan hundidos (en una flota vacia tambien). */
    public boolean isSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }

        return true;
    }
}
