package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Factory: crea el criterio de terminacion de una version del juego. */
public interface CriterionFactory {

    TerminationCriterion createTerminationCriterion();
}
