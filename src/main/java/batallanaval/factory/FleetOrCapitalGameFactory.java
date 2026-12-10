package batallanaval.factory;

/** Version 3: gana quien hunde toda la flota enemiga o su Capital, lo que ocurra primero. */
public class FleetOrCapitalGameFactory implements GameFactory {

    @Override
    public ShipFactory createShipFactory() {
        return new CapitalAndFleetFactory();
    }

    @Override
    public CriterionFactory createCriterionFactory() {
        return new FleetOrCapitalCriterionFactory();
    }
}
