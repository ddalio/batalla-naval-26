package batallanaval.rules;

import batallanaval.model.Fleet;
import java.util.List;

/** Composite: se cumple cuando se cumple al menos uno de sus criterios. */
public class AnyOf implements TerminationCriterion {

    private final List<TerminationCriterion> criteria;

    public AnyOf(TerminationCriterion... criteria) {
        if (criteria.length == 0) {
            throw new IllegalArgumentException("Se necesita al menos un criterio");
        }
        this.criteria = List.of(criteria);
    }

    @Override
    public boolean isMet(Fleet enemyFleet) {
        return criteria.stream().anyMatch(criterion -> criterion.isMet(enemyFleet));
    }
}
