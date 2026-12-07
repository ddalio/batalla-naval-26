package batallanaval.model;

/** Crucero de tres casilleros en linea. */
public class Cruiser extends Ship {

    public Cruiser(Player owner, Position origin, Orientation orientation) {
        super(owner, origin, orientation, 3);
    }

    @Override
    public String name() {
        return "Crucero";
    }

    @Override
    public String symbol() {
        return "C";
    }

    @Override
    public int length() {
        return 3;
    }
}
