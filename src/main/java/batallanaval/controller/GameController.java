package batallanaval.controller;

import java.util.List;

import batallanaval.model.Board;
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
    private GameView view;

    public GameController(Game game) {
        this.game = game;
    }

    /** Registra la vista para que reciba las notificaciones del juego. */
    public void setView(GameView view) {
        this.view = view;
        game.addObserver(view);
    }

    public void placeShip(Player player, Class<? extends Ship> type,
            int row, int column, Orientation orientation) {
        game.placeShip(player, type, new Position(row, column), orientation);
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
/// cambiar
    public void showBoard() {
        if (view != null) {
            view.showBoard(game.board());
        }
    }

    public void start() {
        if (view != null) {
            view.showBoard(game.board());
            view.showTurn(game.currentPlayer());
        }
    }

    public List<Player> players() {
        return game.players();
    }

    public List<Class<? extends Ship>> fleet() {
        return game.fleet();
    }

    /** Descripcion breve del barco para pedir su ubicacion por consola. */
    public String describeShip(Class<? extends Ship> type) {
        return game.describeShip(type);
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
