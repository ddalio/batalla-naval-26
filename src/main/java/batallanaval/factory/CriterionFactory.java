package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Creador del criterio de terminacion (Factory Method). */
public interface CriterionFactory {

    public TerminationCriterion createTerminationCriterion();
}
