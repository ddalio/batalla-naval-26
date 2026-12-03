package batallanaval.model;

/** Se intento ubicar un barco fuera del tablero o sobre otro barco. */
public class InvalidPlacementException extends RuntimeException {

    public InvalidPlacementException(String message) {
        super(message);
    }
}
