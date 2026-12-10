package batallanaval.factory;

import batallanaval.model.ShipCatalog;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Crea el criterio "capital hundido". */
public class CapitalCriterionFactory implements CriterionFactory {

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new TypeSunk(ShipCatalog.CAPITAL);
    }
}
