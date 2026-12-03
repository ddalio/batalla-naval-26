package batallanaval.model;

import java.util.List;

/** Strategy: define el nombre, el simbolo y la forma que ocupa un tipo de barco. */
public interface ShipType {

    String name();

    /** Letra con que se dibuja el barco en el tablero (el formateador le agrega el jugador). */
    String symbol();

    /** Posiciones que ocupa un barco de este tipo ubicado en origin, sin validar limites. */
    List<Position> footprint(Position origin, Orientation orientation);
}
