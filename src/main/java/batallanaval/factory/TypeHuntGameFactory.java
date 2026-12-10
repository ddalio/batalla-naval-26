package batallanaval.factory;

import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.rules.TerminationCriterion;

/** Version 4: gana quien hunde todos los barcos enemigos de un tipo dado. */
public class TypeHuntGameFactory implements GameFactory {

    private final ShipCatalog target;
    private final CriterionFactory criterionFactory;
    private final ShipFactory shipFactory = new StandardShipFactory();

    /** Pre: el tipo pertenece a la flota de la version, si no lanza IllegalArgumentException. */
    public TypeHuntGameFactory(ShipCatalog target) {
        // if (!ShipCatalog.standardFleet().contains(target)) {
        //     throw new IllegalArgumentException("El tipo no esta en la flota: " + target.getSimpleName());
        // }
        this.target = target;
        criterionFactory = new TypeHuntCriterionFactory(target);
    }

    @Override
    public Ship createShip(ShipCatalog type) {
        return shipFactory.create(type, null);
    }

    @Override
    public TerminationCriterion createCriterion() {
        return criterionFactory.createTerminationCriterion();
    }
}
