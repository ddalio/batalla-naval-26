package batallanaval.factory;

import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;

/** Crea el criterio "toda la flota hundida". */
public class FleetSunkCriterionFactory implements CriterionFactory {

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new FleetSunk();
    }
}
