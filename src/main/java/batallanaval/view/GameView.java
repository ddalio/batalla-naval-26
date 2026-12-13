package batallanaval.view;

import batallanaval.model.GameObserver;
import batallanaval.model.Orientation;
import batallanaval.model.Player;

/** Vista del juego. Es un observador, asi se entera de los disparos y del ganador. */
public interface GameView extends GameObserver {

    void showBoard(String board);

    void showTurn(Player player);

    void showError(String message);

    void showVersions();

    public Orientation readOrientation();

    public int readCoordinate();
}
