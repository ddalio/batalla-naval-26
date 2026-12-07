package batallanaval.factory;

import batallanaval.model.Generic;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import java.util.Collections;
import java.util.List;

/** Version 1: cinco barcos genericos de un casillero. */
public class ClassicShipFactory implements ShipFactory {

    private static final int SHIPS_PER_PLAYER = 5;

    @Override
    public List<Class<? extends Ship>> fleet() {
        return Collections.<Class<? extends Ship>>nCopies(SHIPS_PER_PLAYER, Generic.class);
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
