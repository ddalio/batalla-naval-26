package batallanaval.factory;

import java.util.List;

import batallanaval.model.Ship;

/** Versiones 2 y 4: un submarino, un crucero y un capital. */
public class StandardShipFactory extends ShipFactory {

    @Override
    public List<Class<? extends Ship>> fleet() {
        return ShipCatalog.standardFleet();
    }
}
