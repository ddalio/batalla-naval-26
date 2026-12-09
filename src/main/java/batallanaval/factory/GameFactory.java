package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/**
 * Abstract Factory: cada implementacion es una version del juego.
 * Compone una ShipFactory (barcos) y una CriterionFactory (condicion de victoria).
 */
public interface GameFactory {

    ShipFactory createShipFactory();

    TerminationCriterion createCriterion();
}
