package batallanaval.factory;

import batallanaval.model.ShipType;
import batallanaval.rules.TerminationCriterion;
import batallanaval.rules.TypeSunk;
import java.util.List;

/** Version 4: gana quien hunde todos los barcos enemigos de un tipo dado. */
public class TypeHuntGameFactory implements GameFactory {

    private final ShipType targetType;

    /** Pre: el tipo pertenece a la flota de la version, si no lanza IllegalArgumentException. */
    public TypeHuntGameFactory(ShipType targetType) {
        if (!ShipCatalog.standardFleet().contains(targetType)) {
            throw new IllegalArgumentException("El tipo no esta en la flota: " + targetType.name());
        }
        this.targetType = targetType;
    }

    @Override
    public List<ShipType> createShipTypes() {
        return ShipCatalog.standardFleet();
    }

    @Override
    public TerminationCriterion createTerminationCriterion() {
        return new TypeSunk(targetType);
    }
}
