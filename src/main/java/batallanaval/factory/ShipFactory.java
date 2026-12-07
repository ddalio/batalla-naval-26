package batallanaval.factory;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import java.util.List;

/** Factory: crea los barcos de una version del juego. */
public interface ShipFactory {

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    List<Class<? extends Ship>> fleet();

    Ship create(Class<? extends Ship> type, Player owner, Position origin, Orientation orientation);
}
