package batallanaval.model;

import java.util.Objects;

/** Identidad de un jugador. El turno y el ganador los maneja el juego. */
public class Player {
    private final int id;
    private final String name;
    private Fleet fleet;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int id() {
        return id;
    }

    public String name() {
        return name;
    }

    public void setFleet(Fleet fleet) {
        this.fleet = fleet;
        for (Ship ship : fleet.ships()) {
            ship.setOwner(this);
        }
    }

    public Fleet fleet() {
        return fleet;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Player other)) {
            return false;
        }
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
