package batallanaval.rules;

import batallanaval.model.Fleet;

/** Strategy: decide si la flota enemiga cumple la condicion que da la victoria. */
public interface TerminationCriterion {

    boolean isMet(Fleet enemyFleet);
}
