package batallanaval.factory;

import java.util.List;

import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Generic;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;

/** Version 1: 5 barcos génricos. 
 * Termina cuando TODOS los barcos se hunden */
public class GameFactoryV1 implements GameFactory{

    @Override
    public TerminationCriterion createCriterion(){
        return new FleetSunk();
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    @Override
    public  Fleet createFleet(){
        List<Ship> ships = List.of(
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC)
        );

        Fleet fleet  = new Fleet(ships);
        return fleet;
    }

    @Override
    public Ship createShip(ShipCatalog type) {
        if (type == ShipCatalog.GENERIC) {
            return new Generic(); // solo crea este tipo de barco
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }

    @Override
    public int version() { return 1; }

    @Override
    public String description() {
        return "Version 1: 5 barcos genéricos. Termina cuando TODOS los barcos se hunden";
    }
}
