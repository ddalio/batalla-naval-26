package batallanaval.factory;

import batallanaval.rules.TerminationCriterion;

/** Version 1: barcos de un casillero; gana quien hunde toda la flota enemiga. */
public class ClassicGameFactory implements GameFactory {

    private CriterionFactory criterion;

    public ClassicGameFactory() {
        this.criterion = new FleetSunkCriterionFactory();
    }

    @Override
    public Ship createShip(ShipCatalog type) {
        return new ClassicShipFactory().create(type, null);
    }

    @Override
    public TerminationCriterion createCriterion() {
        return criterion.createTerminationCriterion();
    }
}
