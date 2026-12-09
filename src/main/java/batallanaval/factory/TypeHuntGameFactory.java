package batallanaval.factory;

import batallanaval.model.Ship;
import batallanaval.rules.TerminationCriterion;

/** Version 4: gana quien hunde todos los barcos enemigos de un tipo dado. */
public class TypeHuntGameFactory implements GameFactory {

    private final Class<? extends Ship> target;
    private final CriterionFactory criterionFactory;

    /** Pre: el tipo pertenece a la flota de la version, si no lanza IllegalArgumentException. */
    public TypeHuntGameFactory(Class<? extends Ship> target) {
        if (!ShipCatalog.standardFleet().contains(target)) {
            throw new IllegalArgumentException("El tipo no esta en la flota: " + target.getSimpleName());
        }
        this.target = target;
        criterionFactory = new TypeHuntCriterionFactory(target);
    }

    @Override
    public ShipFactory createShipFactory() {
        return new StandardShipFactory();
    }

    @Override
    public TerminationCriterion createCriterion() {
        return criterionFactory.createTerminationCriterion();
    }
}
