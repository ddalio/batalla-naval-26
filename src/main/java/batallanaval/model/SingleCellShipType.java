package batallanaval.model;

import java.util.List;

/** Barco de un solo casillero: la orientacion no importa. */
public record SingleCellShipType(String name, String symbol) implements ShipType {

    @Override
    public List<Position> footprint(Position origin, Orientation orientation) {
        return List.of(origin);
    }
}
