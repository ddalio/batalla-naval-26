package batallanaval.factory;

import java.util.Collections;
import java.util.List;

import batallanaval.model.Ship;

/** Version 1: cinco barcos genericos de un casillero. */
public class ClassicShipFactory extends ShipFactory {

    private static final int SHIPS_PER_PLAYER = 5;

    @Override
    public List<Class<? extends Ship>> fleet() {
        return Collections.nCopies(SHIPS_PER_PLAYER, ShipCatalog.GENERIC);
    }
}
