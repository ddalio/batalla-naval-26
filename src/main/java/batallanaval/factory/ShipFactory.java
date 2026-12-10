package batallanaval.factory;

import java.util.List;

import batallanaval.model.Capital;
import batallanaval.model.Cruiser;
import batallanaval.model.Generic;
import batallanaval.model.Player;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.Submarine;

/** Creador de barcos */
public abstract class ShipFactory {

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    public abstract List<ShipCatalog> fleet();

    public Ship create(ShipCatalog type, Player owner) {
        if (type == ShipCatalog.GENERIC) {
            return new Generic(owner);
        }
        if (type == ShipCatalog.SUBMARINE) {
            return new Submarine(owner);
        }
        if (type == ShipCatalog.CRUISER) {
            return new Cruiser(owner);
        }
        if (type == ShipCatalog.CAPITAL) {
            return new Capital(owner);
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }
}
