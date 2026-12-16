package batallanaval.controller;

import java.util.List;
import java.util.NoSuchElementException;

import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Game;
import batallanaval.model.InvalidPlacementException;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.view.GameView;

/**
 * Controlador: orquesta la sesion y las partidas, y traduce
 * la entrada de la vista en acciones sobre el modelo.
 */
public class GameController {

    private GameCatalog catalog = new GameCatalog();
    private Game game;
    private List<Player> players;
    private GameView view;

    public GameController() {
    }

    public GameController(int version) {
        this(new Board(6, 7), version);
    }

    public GameController(Board board, int version) {
        initGame(board, version);
    }

    /** Registra la vista para que reciba las notificaciones del juego. */
    public void setView(GameView view) {
        this.view = view;
        if (game != null) {
            game.addObserver(view);
        }
    }

    /** Ciclo de sesion: elegir version, jugar y consultar si se repite. */
    public void runSession(GameView view)  {
        setView(view);
        try {
            boolean replay = true;
            while (replay) {
                int version = chooseVersion();
                initGame(new Board(6, 7), version);
                play();
                view.onGameOver(game.winner());
                view.showReplayPrompt();
                replay = view.readReplayChoice();
            }
        } catch (NoSuchElementException e) {
            // Fin de la entrada: se cierra la sesion.
        }
    }

    private int chooseVersion() {
        List<String> options = catalog.options();
        while (true) {
            view.showVersions(options);
            int choice = view.readVersionChoice();
            if (choice >= 1 && choice <= options.size()) {
                return choice;
            }
            view.showError("Opcion invalida.");
        }
    }

    private void initGame(Board board, int version) {
        Player player1 = new Player(1, "Jugador 1");
        Player player2 = new Player(2, "Jugador 2");
        this.players = List.of(player1, player2);
        GameFactory factory = catalog.getFactory(version);
        this.game = new Game(board, player1, player2, factory);
    }

    public Player getPlayer(int id){
        return players.get(id - 1);
    }

    /** Ciclo completo de la partida: ubicacion de barcos, turnos y ganador. */
    public void play() {
        try {
            placeFleets();
            start();
            playTurns();
        } catch (NoSuchElementException e) {
            if (view != null) {
                view.showError("Fin de la entrada. Partida interrumpida.");
            }
        }
    }

    // Cada jugador ubica todos los barcos que define su version
    public void placeFleets() {
        for (Player player : players) {
            Fleet fleet = player.fleet();
            for (Ship ship : fleet.ships()) {
                placeShipWithView(player, ship);
            }
        }
    }

    private void placeShipWithView(Player player, Ship ship) {
        while (true) {
            view.showPlacementPrompt(player, ship);
            int row = view.readCoordinate();
            int column = view.readCoordinate();
            Orientation orientation = view.readOrientation();
            try {
                placeShip(player, ship, row, column, orientation);
                view.showBoard(formatBoard());
                return;
            } catch (InvalidPlacementException e) {
                view.showError(e.getMessage());
            }
        }
    }

    // Se dispara de a un jugador por vez hasta que alguien gana
    private void playTurns() {
        while (!game.isOver()) {
            Player player = game.currentPlayer();
            view.showShotPrompt(player);
            int row = view.readCoordinate();
            int column = view.readCoordinate();
            handleShot(row, column);
        }
    }

    public void placeShip(Player player, Ship ship, int row, int column, Orientation orientation) {
        Position origin = new Position(row, column);
        game.placeShip(player, ship, origin, orientation);
    }

    public void handleShot(int row, int column) {
        try {
            game.shoot(new Position(row, column));
        } catch (InvalidShotException e) {
            view.showError(e.getMessage());
            return;
        }
        view.showBoard(formatBoard());
        if (!game.isOver()) {
            view.showTurn(game.currentPlayer());
        }
    }

    public void start() {
        view.showBoard(formatBoard());
        view.showTurn(game.currentPlayer());
    }

    public List<String> versions() {
        return catalog.options();
    }

    public List<Player> players() {
        return game.players();
    }

    public String formatBoard() {
        return game.boardFormat();
    }

    public Player currentPlayer() {
        return game.currentPlayer();
    }

    public boolean isOver() {
        return game.isOver();
    }

    public Player lastWinner() throws IllegalAccessException{
        return game.winner();
    }
}
