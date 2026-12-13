package batallanaval.rules;

import batallanaval.model.Fleet;
import batallanaval.model.ShipCatalog;

/** Se cumple cuando el enemigo tiene barcos del tipo indicado y todos estan hundidos. */
public class TypeSunk implements TerminationCriterion {
    private final ShipCatalog target;

    public TypeSunk(ShipCatalog target) {
        this.target = target;
    }

    @Override
    public boolean isMet(Fleet enemyFleet) {
        Fleet shipsOfType = enemyFleet.ofType(target);
        // Sin barcos de ese tipo no hay nada que hundir, asi que no se cumple
        return !shipsOfType.isEmpty() && shipsOfType.isSunk();
    }
}
