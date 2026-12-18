package batallanaval.factory;

import java.util.List;

import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Null;
import batallanaval.rules.NullCriterion;
import batallanaval.rules.TerminationCriterion;

/** Version 0: version base
 * manejo de errores */
public class GameFactoryNull implements GameFactory{

    @Override
    public TerminationCriterion createCriterion(){
        return new NullCriterion();
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    @Override
    public  Fleet createFleet(){
        List<Ship> ships = List.of(
            createShip(ShipCatalog.NULL)
        );

        Fleet fleet  = new Fleet(ships);
        return fleet;
    }

    @Override
    public Ship createShip(ShipCatalog type) {
        if(type == ShipCatalog.NULL){
            return new Null();
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }

    @Override
    public int version() { return 0; }

    @Override
    public String description() {
        return "Version 0: Ninguna version. Manejo de errores";
    }

    @Override
    public Board getBoard() {
        return new Board(1, 1);
    }
}
