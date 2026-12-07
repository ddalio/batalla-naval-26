package batallanaval.factory;

import batallanaval.model.Ship;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;

/** Crea el criterio "todos los barcos del tipo elegido hundidos". */
public class TypeHuntCriterionFactory implements CriterionFactory {

    private final Class<? extends Ship> target;

    public TypeHuntCriterionFactory(Class<? extends Ship> target) {
        this.target = target;
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new TypeSunk(target);
    }
}
