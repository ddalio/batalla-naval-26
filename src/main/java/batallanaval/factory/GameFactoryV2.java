package batallanaval.factory;

import java.util.List;

import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Capital;
import batallanaval.model.ships.Generic;
import batallanaval.model.ships.Submarine;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Version 2: 2 barcos genéricos, 1 submarino y 1 capital. 
 * Termina cuando el Capital se hunde */
public class GameFactoryV2 implements GameFactory{

    private final int ROW = 8;
    private final int COLUMN = 9;

    @Override
    public TerminationCriterion createCriterion(){
        return new TypeSunk(ShipCatalog.CAPITAL);
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    @Override
    public  Fleet createFleet(){
        List<Ship> ships = List.of(
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC),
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
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }

    @Override
    public int version() { return 2;}

    @Override
    public String description() {
        return "Version 2: 2 barcos genéricos, 1 submarino y 1 capital. Termina cuando el Capital se hunde";
    }

    @Override
    public Board getBoard() {
        return new Board(ROW, COLUMN);
    }
}
