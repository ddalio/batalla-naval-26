package batallanaval.model.ships;

import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;

/** Capital de cinco casilleros en linea. */
public class Capital extends Ship {

    public Capital() {
        super.length = 5;
    }

    @Override
    public String name() {
        return "Capital";
    }

    @Override
    public String symbol() {
        return "K";
    }

    @Override
    public int length() {
        return 5;
    }

    public ShipCatalog type() {
        return ShipCatalog.CAPITAL;
    }
}
