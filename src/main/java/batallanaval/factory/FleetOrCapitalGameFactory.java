package batallanaval.factory;

import batallanaval.model.ShipType;
import batallanaval.rules.AnyOf;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;
import java.util.List;

/** Version 3: gana quien hunde toda la flota enemiga o su Capital, lo que ocurra primero. */
public class FleetOrCapitalGameFactory implements GameFactory {

    @Override
    public List<ShipType> createShipTypes() {
        return ShipCatalog.standardFleet();
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new AnyOf(new FleetSunk(), new TypeSunk(ShipCatalog.CAPITAL));
    }
}
