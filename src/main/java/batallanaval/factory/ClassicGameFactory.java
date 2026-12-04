package batallanaval.factory;

import batallanaval.model.ShipType;
import batallanaval.rules.FleetSunk;
import batallanaval.rules.TerminationCriterion;
import java.util.Collections;
import java.util.List;

/** Version 1: barcos de un casillero; gana quien hunde toda la flota enemiga. */
public class ClassicGameFactory implements GameFactory {

    private static final int SHIPS_PER_PLAYER = 5;

    @Override
    public List<ShipType> createShipTypes() {
        return Collections.nCopies(SHIPS_PER_PLAYER, ShipCatalog.GENERIC);
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new FleetSunk();
    }
}
