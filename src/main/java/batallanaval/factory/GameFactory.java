package batallanaval.factory;

import batallanaval.model.ShipType;
import batallanaval.rules.TerminationCriterion;
import java.util.List;

/**
 * Abstract Factory: cada implementacion es una version del juego.
 * Crea los productos que varian entre versiones, compuestos entre si.
 */
public interface GameFactory {

    /** Tipos de barco que cada jugador debe ubicar; un tipo repetido indica varios barcos. */
    List<ShipType> createShipTypes();

    TerminationCriterion createTerminationCriterion();
}
