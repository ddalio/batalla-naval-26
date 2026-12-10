package batallanaval.factory;

import batallanaval.model.ShipCatalog;
import batallanaval.rules.AnyOf;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Crea el criterio "flota hundida o capital hundido". */
public class FleetOrCapitalCriterionFactory implements CriterionFactory {

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new AnyOf(new FleetSunk(), new TypeSunk(ShipCatalog.CAPITAL));
    }
}
