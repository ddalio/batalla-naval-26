package batallanaval.view;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShotResult;
import java.util.ArrayList;
import java.util.List;

/** Vista falsa para tests: registra las llamadas en lugar de imprimir. */
public class FakeGameView implements GameView {

    private String lastBoard;
    private Player lastTurn;
    private String lastError;
    private Player lastShooter;
    private Position lastTarget;
    private ShotResult lastResult;
    private Player lastWinner;
    private Player lastPlacementPlayer;
    private Ship lastPlacementShip;
    private final List<String> events = new ArrayList<>();

    @Override
    public void showBoard(String board) {
        this.lastBoard = board;
        events.add("board");
    }

    @Override
    public void showTurn(Player player) {
        this.lastTurn = player;
        events.add("turn");
    }

    @Override
    public void showError(String message) {
        this.lastError = message;
        events.add("error");
    }

    @Override
    public void showPlacementPrompt(Player player, Ship ship) {
        this.lastPlacementPlayer = player;
        this.lastPlacementShip = ship;
        events.add("placement");
    }

    @Override
    public void showShotPrompt(Player player) {
        events.add("shotPrompt");
    }

    @Override
    public int readCoordinate() {
        return 0;
    }

    @Override
    public Orientation readOrientation() {
        return Orientation.HORIZONTAL;
    }

    @Override
    public void onShot(Player shooter, Position target, ShotResult result) {
        this.lastShooter = shooter;
        this.lastTarget = target;
        this.lastResult = result;
        events.add("shot");
    }

    @Override
    public void onGameOver(Player winner) {
        this.lastWinner = winner;
        events.add("gameOver");
    }

    public String lastBoard() {
        return lastBoard;
    }

    public Player lastTurn() {
        return lastTurn;
    }

    public String lastError() {
        return lastError;
    }

    public Player lastShooter() {
        return lastShooter;
    }

    public Position lastTarget() {
        return lastTarget;
    }

    public ShotResult lastResult() {
        return lastResult;
    }

    public Player lastWinner() {
        return lastWinner;
    }

    public Player lastPlacementPlayer() {
        return lastPlacementPlayer;
    }

    public Ship lastPlacementShip() {
        return lastPlacementShip;
    }

    public List<String> events() {
        return List.copyOf(events);
    }
}
