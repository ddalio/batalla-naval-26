package batallanaval.factory;

import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.rules.TerminationCriterion;

/**
 * Abstract Factory: cada implementacion es una version del juego.
 * Compone una ShipFactory (barcos) y una CriterionFactory (condicion de victoria).
 */
public interface GameFactory {

    Fleet createFleet();

    Ship createShip(ShipCatalog type);

    TerminationCriterion createCriterion();

    int version();

    String description();

    Board getBoard();
}
