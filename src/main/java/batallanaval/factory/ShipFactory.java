package batallanaval.factory;

import java.util.List;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;

/** Creador de barcos */
public interface ShipFactory {

    /** Clases de barco que cada jugador debe ubicar; una repetida indica varios barcos. */
    public List<Class<? extends Ship>> fleet();

    public  Ship create(Class<? extends Ship> type, Player owner, Position origin, Orientation orientation);
}
