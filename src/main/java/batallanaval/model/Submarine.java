package batallanaval.model;

/** Submarino de un casillero. */
public class Submarine extends Ship {

    public Submarine(Player owner) {
        super(owner);
        super.length = 1;
    }

    @Override
    public String name() {
        return "Submarino";
    }

    @Override
    public String symbol() {
        return "S";
    }

    @Override
    public int length() {
        return 1;
    }
}
