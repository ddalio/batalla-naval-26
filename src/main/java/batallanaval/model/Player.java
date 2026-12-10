package batallanaval.model;

/** Identidad de un jugador. El turno y el ganador los maneja el juego. */
public class Player {
    private final int id;
    private final String name;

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
}
