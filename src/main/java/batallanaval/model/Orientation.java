package batallanaval.model;

import java.util.Locale;

/** Direccion en que se extiende un barco desde su posicion de origen. */
public enum Orientation {
    HORIZONTAL,
    VERTICAL;

    public static Orientation fromText(String name) {
        return valueOf(name.toUpperCase(Locale.ROOT));
    }
}
