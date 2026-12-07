package batallanaval.rules;

import batallanaval.model.Fleet;
import batallanaval.model.Ship;

/** Se cumple cuando el enemigo tiene barcos del tipo indicado y todos estan hundidos. */
public record TypeSunk(Class<? extends Ship> target) implements TerminationCriterion {

    @Override
    public boolean isMet(Fleet enemyFleet) {
        Fleet shipsOfType = enemyFleet.ofType(target);
        // Sin barcos de ese tipo no hay nada que hundir, asi que no se cumple
        return !shipsOfType.isEmpty() && shipsOfType.isSunk();
    }
}
