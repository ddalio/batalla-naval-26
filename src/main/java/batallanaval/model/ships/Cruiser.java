package batallanaval.model.ships;

import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;

/** Crucero de tres casilleros en linea. */
public class Cruiser extends Ship {

    public Cruiser() {
        super.length = 3;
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

    public ShipCatalog type() {
        return ShipCatalog.CRUISER;
    }
}
