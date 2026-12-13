package batallanaval.controller;

import java.util.List;

<<<<<<< HEAD
=======
import batallanaval.factory.GameCatalog;
import batallanaval.factory.GameFactory;
>>>>>>> refactor-ships
import batallanaval.model.Board;
import batallanaval.model.Fleet;
import batallanaval.model.Game;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.view.GameView;

/** Controlador: conecta la vista con el modelo ya configurado por su factory. */
public class GameController {

    private final Game game;
<<<<<<< HEAD
=======
    private final List<Player> players;
>>>>>>> refactor-ships
    private GameView view;
    private GameCatalog catalog = new GameCatalog();
    private int version;

<<<<<<< HEAD
    public GameController(Game game) {
        this.game = game;
=======
    public GameController(Board board, Player player1, Player player2, int version) {
        this(board, player1, player2);
        this.version = version;
    }

    public GameController(Board board, Player player1, Player player2) {
        this.players = List.of(player1, player2);
        GameFactory factory = catalog.getFactory(version);
        this.game = new Game(board, player1, player2, factory);
>>>>>>> refactor-ships
    }

    /** Registra la vista para que reciba las notificaciones del juego. */
    public void setView(GameView view) {
        this.view = view;
        game.addObserver(view);
    }

<<<<<<< HEAD
    public void placeShip(Player player, Class<? extends Ship> type,
            int row, int column, Orientation orientation) {
        game.placeShip(player, type, new Position(row, column), orientation);
=======
    public void placeShip(Player player, Ship ship, int row, int column, Orientation orientation) {
        Position origin = new Position(row, column);
        game.placeShip(player, ship, origin, orientation);
    }

    public List<String> versions() {
        return catalog.options();
    }

        // Cada jugador ubica todos los barcos que define su version
    public void placeFleets() {
        for (Player player : players) {
            Fleet fleet = player.fleet();
            List<Ship> ships = fleet.ships();
            for (Ship ship : ships) {
                int row = view.readCoordinate();
                int column = view.readCoordinate();
                Orientation orientation = view.readOrientation();
                // llamar view para row, col y orientation exceptions??
                placeShip(player, ship, row, column, orientation);
            }
        }
>>>>>>> refactor-ships
    }

    public void handleShot(int row, int column) {
        try {
            game.shoot(new Position(row, column));
        } catch (InvalidShotException e) {
            if (view == null) {
                throw e;
            }
            view.showError(e.getMessage());
            return;
        }
        if (view != null) {
            view.showBoard(formatBoard());
            if (!game.isOver()) {
                view.showTurn(game.currentPlayer());
            }
        }
    }
/// cambiar
    public void showBoard() {
        if (view != null) {
            view.showBoard(game.board());
        }
    }

    public void start() {
        if (view != null) {
            view.showBoard(formatBoard());
            view.showTurn(game.currentPlayer());
        }
    }

    public List<Player> players() {
        return game.players();
    }

<<<<<<< HEAD
    public List<Class<? extends Ship>> fleet() {
        return game.fleet();
    }

    /** Descripcion breve del barco para pedir su ubicacion por consola. */
    public String describeShip(Class<? extends Ship> type) {
        return game.describeShip(type);
    }

    public Board board() {
        return game.board();
=======
    public String formatBoard(){
        return game.board().format();
>>>>>>> refactor-ships
    }

    public Player currentPlayer() {
        return game.currentPlayer();
    }

    public boolean isOver() {
        return game.isOver();
    }
}
