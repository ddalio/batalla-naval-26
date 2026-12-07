package batallanaval.view;

import batallanaval.model.Board;
import batallanaval.model.GameObserver;
import batallanaval.model.Player;

/** Vista del juego. Es un observador, asi se entera de los disparos y del ganador. */
public interface GameView extends GameObserver {

    void showBoard(Board board);

    void showTurn(Player player);

    void showError(String message);
}
