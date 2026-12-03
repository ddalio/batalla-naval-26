package batallanaval.model;

/** Coordenada del tablero, con base 0. */
public record Position(int row, int column) {

    /** Posicion desplazada la cantidad de filas y columnas indicada. */
    public Position shifted(int rowOffset, int columnOffset) {
        return new Position(row + rowOffset, column + columnOffset);
    }
}
