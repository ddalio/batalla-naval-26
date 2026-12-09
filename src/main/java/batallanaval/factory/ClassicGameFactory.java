package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Version 1: barcos de un casillero; gana quien hunde toda la flota enemiga. */
public class ClassicGameFactory implements GameFactory {

    private CriterionFactory criterion;

    public ClassicGameFactory() {
        this.criterion = new FleetSunkCriterionFactory();
    }

    @Override
    public ShipFactory createShipFactory() {
        return new ClassicShipFactory();
    }

    @Override
    public TerminationCriterion createCriterion() {
        return criterion.createTerminationCriterion();
    }
}
