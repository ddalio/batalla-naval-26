package batallanaval.factory;

import batallanaval.model.ShipCatalog;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Crea el criterio "todos los barcos del tipo elegido hundidos". */
public class TypeHuntCriterionFactory implements CriterionFactory {

    private final ShipCatalog target;

    public TypeHuntCriterionFactory(ShipCatalog target) {
        this.target = target;
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new TypeSunk(target);
    }
}
