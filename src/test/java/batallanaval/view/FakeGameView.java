package batallanaval.view;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.NoSuchElementException;

import batallanaval.model.Orientation;

/** Vista falsa para tests: registra las llamadas en lugar de imprimir. */
public class FakeGameView implements GameView {

    private String lastBoard;
    private String lastTurn;
    private String lastError;
    private String lastShooter;
    private String lastTarget;
    private String lastResult;
    private String lastWinner;
    private String lastWinnerPrompt;
    private List<String> lastVersions = List.of();
    private final Deque<Integer> coordinates = new ArrayDeque<>();
    private final Deque<Orientation> orientations = new ArrayDeque<>();
    private final Deque<Integer> versionChoices = new ArrayDeque<>();
    private final Deque<Boolean> replayChoices = new ArrayDeque<>();
    private final List<String> events = new ArrayList<>();

    @Override
    public void showBoard(String board) {
        this.lastBoard = board;
        events.add("board");
    }

    @Override
    public void showTurn(String player) {
        this.lastTurn = player;
        events.add("turn");
    }

    @Override
    public void showError(String message) {
        this.lastError = message;
        events.add("error");
    }

    @Override
    public void showPlacementPrompt(String prompt) {
        events.add("placement");
    }

    @Override
    public void showShotPrompt(String player) {
        events.add("shotPrompt");
    }

    @Override
    public int readCoordinate() {
        if (coordinates.isEmpty()) {
            throw new NoSuchElementException();
        }
        return coordinates.removeFirst();
    }

    @Override
    public Orientation readOrientation() {
        if (orientations.isEmpty()) {
            throw new NoSuchElementException();
        }
        return orientations.removeFirst();
    }

    @Override
    public void showVersions(List<String> options) {
        this.lastVersions = List.copyOf(options);
        events.add("versions");
    }

    @Override
    public int readVersionChoice() {
        events.add("readVersion");
        return versionChoices.isEmpty() ? 1 : versionChoices.removeFirst();
    }

    @Override
    public void showReplayPrompt() {
        events.add("replayPrompt");
    }

    @Override
    public boolean readReplayChoice() {
        events.add("readReplay");
        return replayChoices.isEmpty() ? false : replayChoices.removeFirst();
    }

    public void enqueueVersionChoice(int choice) {
        versionChoices.addLast(choice);
    }

    public void enqueueReplayChoice(boolean choice) {
        replayChoices.addLast(choice);
    }


    @Override
    public void gameOver(String winnerPrompt) {
        lastWinnerPrompt = winnerPrompt;
        lastWinner = winnerPrompt.startsWith("Gano ")
                ? winnerPrompt.substring("Gano ".length())
                : null;
        events.add("gameOver");
    }

    public String lastBoard() {
        return lastBoard;
    }

    public String lastTurn() {
        return lastTurn;
    }

    public String lastError() {
        return lastError;
    }

    public String lastShooter() {
        return lastShooter;
    }

    public String lastTarget() {
        return lastTarget;
    }

    public String lastResult() {
        return lastResult;
    }

    public String lastWinner() {
        return lastWinner;
    }



    public List<String> lastVersions() {
        return lastVersions;
    }

    public List<String> events() {
        return List.copyOf(events);
    }
}
