package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Version 2: gana quien hunde el Capital enemigo, sin importar los demas barcos. */
public class CapitalGameFactory implements GameFactory {

    private final CriterionFactory criterionFactory;

    public CapitalGameFactory() {
        this.criterionFactory = new CapitalCriterionFactory();
    }

    @Override
    public ShipFactory createShipFactory() {
        return new StandardShipFactory();
    }

    @Override
    public TerminationCriterion createCriterion() {
        return criterionFactory.createTerminationCriterion();
    }
}
