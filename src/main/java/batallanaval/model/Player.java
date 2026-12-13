package batallanaval.model;

/** Identidad de un jugador. El turno y el ganador los maneja el juego. */
public class Player {
<<<<<<< HEAD
    private final int id;
    private final String name;
=======
    private int id;
    private String name;
    private Fleet fleet;
>>>>>>> refactor-ships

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
<<<<<<< HEAD
=======

    public void setFleet(Fleet fleet) {
        this.fleet = fleet;
    }

    public Fleet fleet() {
        return fleet;
    }
>>>>>>> refactor-ships
}
