package batallanaval.factory;

import java.util.List;

import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ships.Cruiser;
import batallanaval.model.ships.Generic;
import batallanaval.model.ships.Submarine;
import batallanaval.rules.AnyOf;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Version 4: 2 barcos genérico, 2 submarino, 2 crucero.
 * Termina cuando el TODOS los barcos de un tipo se hunden */
public class GameFactoryV4 implements GameFactory{
    private final int ROW = 10;
    private final int COLUMN = 11;
    
    @Override
    public TerminationCriterion createCriterion(){
        return new AnyOf(new TypeSunk(ShipCatalog.GENERIC), 
        new TypeSunk(ShipCatalog.SUBMARINE), 
        new TypeSunk(ShipCatalog.CRUISER)); // coincide con cualquiera de los tipos de barcos
    }

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    @Override
    public  Fleet createFleet(){
        List<Ship> ships = List.of(
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.GENERIC),
            createShip(ShipCatalog.CRUISER),
            createShip(ShipCatalog.CRUISER),
            createShip(ShipCatalog.SUBMARINE),
            createShip(ShipCatalog.SUBMARINE)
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
        if (type == ShipCatalog.CRUISER) {
             return new Cruiser();
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + type.name());
    }

    @Override
    public int version() { return 4; }

    @Override
    public String description() {
        return "Version 4: 2 barcos genérico, 2 submarino, 2 crucero. Termina cuando el TODOS los barcos de un tipo se hunden";
    }

    @Override
    public Board getBoard() {
        return new Board(ROW, COLUMN);
    }
}
