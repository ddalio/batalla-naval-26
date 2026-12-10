package batallanaval.model;

/** Submarino de dos casilleros. */
public class Submarine extends Ship {

    public Submarine(Player owner) {
        super(owner);
        super.length = 2;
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
        return 2;
    }

    public ShipCatalog type() {
        return ShipCatalog.SUBMARINE;
    }
}
