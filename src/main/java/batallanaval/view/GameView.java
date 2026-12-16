package batallanaval.view;

import java.util.List;

import batallanaval.model.GameObserver;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Ship;

/**
 * Vista del juego: solo entrada y salida. Es un observador, asi se entera
 * de los disparos y del ganador sin que el modelo la conozca.
 */
public interface GameView extends GameObserver {

    void showBoard(String board);

    void showTurn(Player player);

    void showError(String message);

    void showPlacementPrompt(Player player, Ship ship);

    void showShotPrompt(Player player);

    int readCoordinate();

    Orientation readOrientation();

    void showVersions(List<String> options);

    int readVersionChoice();

    void showReplayPrompt();

    boolean readReplayChoice();
}
