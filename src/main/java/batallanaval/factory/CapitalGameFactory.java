package batallanaval.factory;

/** Version 2: gana quien hunde el Capital enemigo, sin importar los demas barcos. */
public class CapitalGameFactory implements GameFactory {

    @Override
    public ShipFactory createShipFactory() {
        return new StandardShipFactory();
    }

    @Override
    public CriterionFactory createCriterionFactory() {
        return new CapitalCriterionFactory();
    }
}
