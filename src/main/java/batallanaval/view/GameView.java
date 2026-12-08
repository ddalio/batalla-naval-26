package batallanaval.view;

import batallanaval.factory.GameFactory;
import batallanaval.factory.GameOption;
import batallanaval.model.Board;
import batallanaval.model.GameObserver;
import batallanaval.model.Player;
import java.util.List;

/** Vista del juego. Es un observador, asi se entera de los disparos y del ganador. */
public interface GameView extends GameObserver {

    void showBoard(Board board);

    void showTurn(Player player);

    void showError(String message);

    default void showVersions(List<GameOption> options) {
    }

    default GameFactory chooseVersion(List<GameOption> options) {
        throw new UnsupportedOperationException("Esta vista no selecciona versiones");
    }
}
