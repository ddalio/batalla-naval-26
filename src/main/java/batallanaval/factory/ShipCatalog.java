package batallanaval.factory;

import batallanaval.model.LinearShipType;
import batallanaval.model.ShipType;
import batallanaval.model.SingleCellShipType;
import java.util.List;

/** Tipos de barco disponibles en las distintas versiones del juego. */
public final class ShipCatalog {

    public static final ShipType GENERIC = new SingleCellShipType("Barco", "R");
    public static final ShipType SUBMARINE = new LinearShipType("Submarino", "S", 1);
    public static final ShipType CRUISER = new LinearShipType("Crucero", "C", 3);
    public static final ShipType CAPITAL = new LinearShipType("Capital", "K", 5);

    private ShipCatalog() {
    }

    public static List<ShipType> all() {
        return List.of(GENERIC, SUBMARINE, CRUISER, CAPITAL);
    }

    /** Flota de las versiones con varios tipos de barco: uno de cada tipo. */
    public static List<ShipType> standardFleet() {
        return List.of(SUBMARINE, CRUISER, CAPITAL);
    }
}
