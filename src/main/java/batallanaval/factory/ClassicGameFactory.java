package batallanaval.factory;

/** Version 1: barcos de un casillero; gana quien hunde toda la flota enemiga. */
public class ClassicGameFactory implements GameFactory {

    @Override
    public ShipFactory createShipFactory() {
        return new ClassicShipFactory();
    }

    @Override
    public CriterionFactory createCriterionFactory() {
        return new FleetSunkCriterionFactory();
    }
}
