package batallanaval.model;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

/** Conjunto de barcos de un jugador */
public class Fleet {

    private final List<Ship> ships;

    public Fleet(List<Ship> ships) {
        this.ships = List.copyOf(ships);
    }

    public List<Ship> ships() {
        return ships;
    }

    public String shipNames() {
        StringJoiner names = new StringJoiner(", ");
        for (Ship ship : ships) {
            names.add(ship.name());
        }
        return names.toString();
    }

    public Ship shipNamed(String name) {
        for (Ship ship : ships) {
            if (ship.name().equalsIgnoreCase(name)) {
                return ship;
            }
        }
        throw new IllegalArgumentException("La flota no tiene un " + name);
    }

    public Ship unplacedShipNamed(String name) {
        for (Ship ship : ships) {
            if (ship.name().equalsIgnoreCase(name) && ship.positions() == null) {
                return ship;
            }
        }
        return shipNamed(name);
    }

    /** Flota formada solo por los barcos del tipo indicado. */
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
