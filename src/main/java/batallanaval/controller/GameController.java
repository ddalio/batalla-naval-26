package batallanaval.controller;

import java.util.List;
import java.util.NoSuchElementException;

import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Game;
import batallanaval.model.GameObserver;
import batallanaval.model.InvalidPlacementException;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;
import batallanaval.model.ShotResult;
import batallanaval.view.GameView;

/**
 * Controlador: orquesta la sesion y las partidas, y traduce
 * la entrada de la vista en acciones sobre el modelo.
 */
public class GameController implements GameObserver{

    private GameCatalog catalog = new GameCatalog();
    private Game game;
    private List<Player> players;
    private GameView view;

    public GameController(GameView view) {
        this.view = view;
    }

    public GameController(int version) {
        initGame(version);
    }

    public GameController(Board board, int version) {
        initGame(board, version);
    }

    /** Registra la vista para que reciba las notificaciones del juego. */
    public void setView(GameView view) {
        this.view = view;
    }

    /** Ciclo de sesion: elegir version, jugar y consultar si se repite. */
    public void runSession()  {
        try {
            boolean replay = true;
            while (replay) {
                int version = chooseVersion();
                initGame(version);
                play();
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

    private void initGame(int version) {
        GameFactory factory = catalog.getFactory(version);
        this.game = new Game(factory);
        this.players = game.players();
        this.game.addObserver(this);
    }

    private void initGame(Board board, int version) {
        GameFactory factory = catalog.getFactory(version);
        this.game = new Game(factory, board);
        this.players = game.players();
        this.game.addObserver(this);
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
            String placementPrompt = makePlacementPrompt(player, ship);
            view.showPlacementPrompt(placementPrompt);
            int row = view.readCoordinate();
            int column = view.readCoordinate();
            Orientation orientation = view.readOrientation();
            try {
                Position origin = new Position(row, column);
                game.placeShip(ship, origin, orientation);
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
            view.showShotPrompt(player.name());
            int row = view.readCoordinate();
            int column = view.readCoordinate();
            handleShot(row, column);
        }
        String gameOverPrompt = onGameOver();
        view.gameOver(gameOverPrompt);
    }

    public void placeShip(int playerId, String typeName, int row, int column, Orientation orientation) {
        game.placeShip(playerId, typeName, new Position(row, column), orientation);
    }

    public Ship shipOf(int playerId, ShipCatalog type) {
        return game.shipOf(playerId, type);
    }

    public void placeShip(Ship ship, int row, int column, Orientation orientation) {
        game.placeShip(ship, new Position(row, column), orientation);
    }

    @Override
    public String onShot(Player shooter, Position target, ShotResult result) {
        return shooter + " dispara en fila " + target.row()
                + ", columna " + target.column() + ": " + result;
    }

    @Override
    public String onGameOver() {
        Player winner = lastWinner();
        String message = winner == null
                ? "El juego todavía no ha terminado"
                : "Gano " + winner.name();
        return message;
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
            Player player = game.currentPlayer();
            view.showTurn(player.name());
        }
    }

    public void start() {
        view.showBoard(formatBoard());
        Player player = game.currentPlayer();
        view.showTurn(player.name());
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

    public Player lastWinner() {
        return game.winner();
    }

    private String makePlacementPrompt(Player player, Ship ship) {
        return player.name() + ", ubica " + ship.name()
                + " (largo " + ship.length() + ") en fila columna orientacion (H/V): ";
    }
}
