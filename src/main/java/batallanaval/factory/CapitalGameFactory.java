package batallanaval.factory;

import batallanaval.model.ShipType;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;
import java.util.List;

/** Version 2: gana quien hunde el Capital enemigo, sin importar los demas barcos. */
public class CapitalGameFactory implements GameFactory {

    @Override
    public List<ShipType> createShipTypes() {
        return ShipCatalog.standardFleet();
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new TypeSunk(ShipCatalog.CAPITAL);
    }
}
