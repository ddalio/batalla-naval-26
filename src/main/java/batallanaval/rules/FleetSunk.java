package batallanaval.rules;

import batallanaval.model.Fleet;

/** Se cumple cuando toda la flota enemiga esta hundida. */
public class FleetSunk implements TerminationCriterion {

    @Override
    public boolean isMet(Fleet enemyFleet) {
        return enemyFleet.isSunk();
    }
}
