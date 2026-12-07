package batallanaval.view;

import batallanaval.model.Board;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.ShotResult;
import java.util.ArrayList;
import java.util.List;

/** Vista falsa para tests: registra las llamadas en lugar de imprimir. */
public class FakeGameView implements GameView {

    private Board lastBoard;
    private Player lastTurn;
    private String lastError;
    private Player lastShooter;
    private Position lastTarget;
    private ShotResult lastResult;
    private Player lastWinner;
    private final List<String> events = new ArrayList<>();

    @Override
    public void showBoard(Board board) {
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

    public Board lastBoard() {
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

    public List<String> events() {
        return List.copyOf(events);
    }
}
