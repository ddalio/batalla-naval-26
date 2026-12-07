package batallanaval.factory;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import java.util.List;

/** Versiones 2 a 4: un submarino, un crucero y un capital. */
public class StandardShipFactory implements ShipFactory {

    @Override
    public List<Class<? extends Ship>> fleet() {
        return ShipCatalog.standardFleet();
    }

    @Override
    public Ship create(Class<? extends Ship> type, Player owner, Position origin, Orientation orientation) {
        try {
            return type.getDeclaredConstructor(Player.class, Position.class, Orientation.class)
                    .newInstance(owner, origin, orientation);
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException("No se pudo crear el barco " + type.getSimpleName(), e);
        }
    }
}
