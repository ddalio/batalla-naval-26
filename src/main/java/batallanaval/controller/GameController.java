package batallanaval.controller;

import batallanaval.factory.CriterionFactory;
import batallanaval.factory.GameFactory;
import batallanaval.factory.ShipFactory;
import batallanaval.model.Board;
import batallanaval.model.Game;
import batallanaval.model.InvalidShotException;
import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import batallanaval.view.GameView;
import java.util.List;

/** Controlador: conecta la vista con el modelo y usa la Abstract Factory de la version. */
public class GameController {

    private final Game game;
    private final ShipFactory shipFactory;
    private final List<Player> players;
    private GameView view;

    public GameController(Board board, Player player1, Player player2, GameFactory factory) {
        this(board, player1, player2, factory.createShipFactory(), factory.createCriterionFactory());
    }

    public GameController(Board board, Player player1, Player player2,
            ShipFactory shipFactory, CriterionFactory criterionFactory) {
        this.shipFactory = shipFactory;
        this.players = List.of(player1, player2);
        this.game = new Game(board, player1, player2, criterionFactory.createTerminationCriterion());
    }

    /** Registra la vista para que reciba las notificaciones del juego. */
    public void setView(GameView view) {
        this.view = view;
        game.addObserver(view);
    }

    public void placeShip(Player player, Class<? extends Ship> type,
            int row, int column, Orientation orientation) {
        Ship ship = shipFactory.create(type, player, new Position(row, column), orientation);
        game.placeShip(player, ship);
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
            view.showBoard(game.board());
            if (!game.isOver()) {
                view.showTurn(game.currentPlayer());
            }
        }
    }

    public void start() {
        if (view != null) {
            view.showBoard(game.board());
            view.showTurn(game.currentPlayer());
        }
    }

    public List<Player> players() {
        return players;
    }

    public List<Class<? extends Ship>> fleet() {
        return shipFactory.fleet();
    }

    /** Descripcion breve del barco para pedir su ubicacion por consola. */
    public String describeShip(Class<? extends Ship> type) {
        Ship sample = shipFactory.create(type, players.get(0), new Position(0, 0), Orientation.HORIZONTAL);
        return sample.name() + " (largo " + sample.length() + ")";
    }

    public Board board() {
        return game.board();
    }

    public Player currentPlayer() {
        return game.currentPlayer();
    }

    public boolean isOver() {
        return game.isOver();
    }
}
