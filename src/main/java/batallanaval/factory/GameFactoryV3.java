package batallanaval.factory;

import java.util.List;

import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Capital;
import batallanaval.model.ships.Cruiser;
import batallanaval.model.ships.Generic;
import batallanaval.model.ships.Submarine;
import batallanaval.rules.AnyOf;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Version 3: 1 barcos genérico, 1 submarino, 1 crucero y 1 capital. 
 * Termina cuando el Capital se hunde o hunde el resto menos el capital */
public class GameFactoryV3 implements GameFactory{
    
    private final int ROW = 15;
    private final int COLUMN = 16;
    
    @Override
    public TerminationCriterion createCriterion(){
        return new AnyOf(new FleetSunk(), new TypeSunk(ShipCatalog.CAPITAL));
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    @Override
    public  Fleet createFleet(){
        List<Ship> ships = List.of(
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.CRUISER),
            createShip(ShipCatalog.SUBMARINE),
            createShip(ShipCatalog.CAPITAL)
        );

        Fleet fleet  = new Fleet(ships);
        return fleet;
    }

    @Override
    public Ship createShip(ShipCatalog type) {
        if (type == ShipCatalog.GENERIC) {
            return new Generic(); // solo crea este tipo de barco
        }
        if (type == ShipCatalog.SUBMARINE) {
             return new Submarine();
        }
        if (type == ShipCatalog.CAPITAL) {
             return new Capital();
        }
        if (type == ShipCatalog.CRUISER) {
             return new Cruiser();
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }

    @Override
    public int version() { return 3;}

    @Override
    public String description() {
        return "Version 3: 1 barcos genérico, 1 submarino, 1 crucero y 1 capital. Termina cuando el Capital se hunde o hunde el resto menos el capital";
    }

    @Override
    public Board getBoard() {
        return new Board(ROW, COLUMN);
    }
}
