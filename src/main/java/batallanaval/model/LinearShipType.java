package batallanaval.model;

import java.util.List;
import java.util.stream.IntStream;

/** Barco que ocupa length casilleros contiguos en linea recta. */
public record LinearShipType(String name, String symbol, int length) implements ShipType {

    public LinearShipType {
        if (length < 1) {
            throw new IllegalArgumentException("El largo debe ser al menos 1: " + length);
        }
    }

    @Override
    public List<Position> footprint(Position origin, Orientation orientation) {
        boolean horizontal = orientation == Orientation.HORIZONTAL;
        return IntStream.range(0, length)
                .mapToObj(i -> horizontal ? origin.shifted(0, i) : origin.shifted(i, 0))
                .toList();
    }
}
