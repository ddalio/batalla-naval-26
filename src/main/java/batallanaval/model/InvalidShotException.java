package batallanaval.model;

/** Disparo no permitido: fuera del tablero, a una celda ya impactada o a un barco propio. */
public class InvalidShotException extends RuntimeException {

    public InvalidShotException(String message) {
        super(message);
    }
}
