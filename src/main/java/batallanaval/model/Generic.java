package batallanaval.model;

/** Barco generico de un casillero, usado en la version 1. */
public class Generic extends Ship {

    public Generic(Player owner) {
        super(owner);
        super.length = 1;
    }

    @Override
    public String name() {
        return "Barco";
    }

    @Override
    public String symbol() {
        return "R";
    }

    @Override
    public int length() {
        return 1;
    }

    public ShipCatalog type() {
        return ShipCatalog.GENERIC;
    }
}
