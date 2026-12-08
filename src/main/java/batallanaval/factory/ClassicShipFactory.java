package batallanaval.factory;

import java.util.Collections;
import java.util.List;

import batallanaval.model.Capital;
import batallanaval.model.Cruiser;
import batallanaval.model.Generic;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.Submarine;

/** Version 1: cinco barcos genericos de un casillero. */
public class ClassicShipFactory implements ShipFactory {

    private static final int SHIPS_PER_PLAYER = 5;

    @Override
    public List<Class<? extends Ship>> fleet() {
        return Collections.nCopies(SHIPS_PER_PLAYER, ShipCatalog.GENERIC);
    }

    @Override
    public Ship create(Class<? extends Ship> type, Player owner, Position origin, Orientation orientation) {
        if (type == ShipCatalog.GENERIC) {
            return new Generic(owner, origin, orientation);
        }
        if (type == ShipCatalog.SUBMARINE) {
            return new Submarine(owner, origin, orientation);
        }
        if (type == ShipCatalog.CRUISER) {
            return new Cruiser(owner, origin, orientation);
        }
        if (type == ShipCatalog.CAPITAL) {
            return new Capital(owner, origin, orientation);
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.getSimpleName());
    }
}
