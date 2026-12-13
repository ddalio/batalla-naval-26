package batallanaval.model;

/** Identidad de un jugador. El turno y el ganador los maneja el juego. */
public class Player {
    private int id;
    private String name;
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
    }

    public Fleet fleet() {
        return fleet;
    }
}
