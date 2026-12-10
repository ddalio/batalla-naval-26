package batallanaval.factory;

import java.util.List;

import batallanaval.model.Capital;
import batallanaval.model.Cruiser;
import batallanaval.model.Generic;
import batallanaval.model.Player;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.Submarine;
import batallanaval.rules.TerminationCriterion;

/** Creador de barcos */
public class GameFactoryV1 implements GameFactory{

    public TerminationCriterion creaTerminationCriterion(){
        return new FleetSunk();
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    public  List<Ship> fleet(){
        return List.of(
            this.create(ShipCatalog.GENERIC)
            this.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC)
        );
    }

    public Ship create(ShipCatalog type) {
        if (type == ShipCatalog.GENERIC) {
            return new Generic(); // solo crea este tipo de barco
        }
        // if (type == ShipCatalog.SUBMARINE) {
        //     return new Submarine();
        // }
        // if (type == ShipCatalog.CRUISER) {
        //     return new Cruiser();
        // }
        // if (type == ShipCatalog.CAPITAL) {
        //     return new Capital();
        // }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }
}
