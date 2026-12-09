package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Version 3: gana quien hunde toda la flota enemiga o su Capital, lo que ocurra primero. */
public class FleetOrCapitalGameFactory implements GameFactory {

    private final CriterionFactory criterionFactory;

    public FleetOrCapitalGameFactory() {
        this.criterionFactory = new FleetOrCapitalCriterionFactory();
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
