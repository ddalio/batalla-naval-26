package batallanaval.view;

import java.util.List;

import batallanaval.model.Orientation;

/**
 * Vista del juego: solo entrada y salida. Es un observador, asi se entera
 * de los disparos y del ganador sin que el modelo la conozca.
 */
public interface GameView {

    void showBoard(String board);

    void showTurn(String player);

    void showError(String message);

    void showPlacementPrompt(String prompt);

    void showShotPrompt(String player);

    int readCoordinate();

    Orientation readOrientation();

    void showVersions(List<String> options);

    int readVersionChoice();

    void showReplayPrompt();

    boolean readReplayChoice();

    void gameOver(String winnerPrompt);
}
