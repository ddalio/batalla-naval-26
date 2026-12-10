package batallanaval.factory;

import java.util.List;

import batallanaval.model.Capital;
import batallanaval.model.Cruiser;
import batallanaval.model.Generic;
import batallanaval.model.Ship;
import batallanaval.model.Submarine;

/** Clases de barco disponibles en las distintas versiones del juego. */
public final class ShipCatalog {

    public static final Class<Generic> GENERIC = Generic.class;
    public static final Class<Submarine> SUBMARINE = Submarine.class;
    public static final Class<Cruiser> CRUISER = Cruiser.class;
    public static final Class<Capital> CAPITAL = Capital.class;

    private ShipCatalog() {
    }

    public static List<Class<? extends Ship>> all() {
        return List.<Class<? extends Ship>>of(GENERIC, SUBMARINE, CRUISER, CAPITAL);
    }

    /** Flota de las versiones con varios tipos de barco: uno de cada tipo. */
    public static List<Class<? extends Ship>> standardFleet() {
        return List.<Class<? extends Ship>>of(SUBMARINE, CRUISER, CAPITAL);
    }
    /** Flota con un capital y varios submarinos y cruceros */
    public static List<Class<? extends Ship>> capitalAndFleet() {
        return List.<Class<? extends Ship>>of(SUBMARINE, SUBMARINE, CRUISER, CRUISER, CAPITAL);
    }
}
