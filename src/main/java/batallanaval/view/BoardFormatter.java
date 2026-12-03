package batallanaval.view;

import batallanaval.model.Board;
import batallanaval.model.Position;
import java.util.StringJoiner;

/** Dibuja el tablero como texto, con dos caracteres por celda. */
public class BoardFormatter {

    private static final String WATER = "--";
    private static final String HIT = "XX";

    public String format(Board board) {
        StringJoiner lines = new StringJoiner("\n");
        for (int row = 0; row < board.rows(); row++) {
            StringJoiner cells = new StringJoiner(" ");
            for (int column = 0; column < board.columns(); column++) {
                cells.add(formatCell(board, new Position(row, column)));
            }
            lines.add(cells.toString());
        }
        return lines.toString();
    }

    // Un barco intacto se muestra como simbolo + id del jugador, por ejemplo S1
    private String formatCell(Board board, Position position) {
        return board.shipAt(position)
                .map(ship -> board.isHit(position) ? HIT : ship.type().symbol() + ship.owner().id())
                .orElse(WATER);
    }
}
