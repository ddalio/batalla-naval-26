package batallanaval.model;

import java.util.ArrayList;
import java.util.List;

import batallanaval.factory.GameFactory;
import batallanaval.rules.TerminationCriterion;

/**
 * Partida entre dos jugadores sobre un tablero compartido.
 * Es el unico dueno del turno y del ganador. Empieza el jugador 1.
 */
public class Game {

    private final Board board;
    private final Player player1;
    private final Player player2;
    private final TerminationCriterion criterion;
    private final List<GameObserver> observers = new ArrayList<>();
    private Player current;
    private Player winner;
    private boolean started;

    public Game(GameFactory factory) {
        this(factory, factory.getBoard());
    }

    public Game(GameFactory factory, Board board) {
        this(board, new Player(1, "Jugador 1"), new Player(2, "Jugador 2"), factory);
    }

    public Game(GameFactory factory, int rows, int columns) {
        this(factory, new Board(rows, columns));
    }

    public Game(Board board, Player player1, Player player2, GameFactory factory) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        this.player1.setFleet(factory.createFleet());
        this.player2.setFleet(factory.createFleet());
        this.criterion = factory.createCriterion();
        this.current = player1;
    }

    

    /**
     * Crea y ubica un barco del jugador.
     * Pre: no hubo disparos todavia (IllegalStateException) y la ubicacion es valida
     * (InvalidPlacementException).
     */
    public void placeShip(Ship ship, Position origin, Orientation orientation) {
        opponentOf(ship.owner()); // valida que el jugador participe
        if (started) {
            throw new IllegalStateException("No se pueden ubicar barcos una vez iniciados los disparos");
        }
        board.place(ship, origin, orientation);
    }

    public void placeShip(int playerId, String typeName, Position origin, Orientation orientation) {
        Ship ship = shipOf(playerId, typeName);
        placeShip(ship, origin, orientation);
    }

    public Ship shipOf(int playerId, String typeName) {
        return player(playerId).fleet().shipNamed(typeName);
    }

    public Ship shipOf(int playerId, ShipCatalog type) {
        for (Ship ship : player(playerId).fleet().ships()) {
            if (ship.type() == type && ship.positions() == null) {
                return ship;
            }
        }
        for (Ship ship : player(playerId).fleet().ships()) {
            if (ship.type() == type) {
                return ship;
            }
        }
        throw new IllegalArgumentException("La flota no tiene un " + type.displayName());
    }

    /**
     * Dispara como jugador actual.
     * Pre: el juego no termino (IllegalStateException) y el disparo es valido: dentro
     * del tablero, a una celda no impactada y que no tenga un barco propio (InvalidShotException).
     * Un impacto deja el turno al mismo jugador; el agua lo pasa al oponente.
     */
    public ShotResult shoot(Position target) {
        if (isOver()) {
            throw new IllegalStateException("El juego ya termino");
        }
        if (board.shipAt(target).filter(ship -> ship.owner().equals(current)).isPresent()) {
            throw new InvalidShotException("No se puede disparar a un barco propio");
        }

        ShotResult result = board.shoot(target);
        started = true;
        Player shooter = current;
        Player opponent = opponentOf(shooter);
        Fleet fleet = board.fleetOf(opponent);

        if (result == ShotResult.WATER) {
            current = opponentOf(shooter);
        } else if (criterion.isMet(fleet)) {
            winner = shooter;
        }

        notifyObservers(shooter, target, result);
        
        return result;
    }

    public Player currentPlayer() {
        return current;
    }

    /** El otro jugador. Pre: player participa del juego (IllegalArgumentException). */
    public Player opponentOf(Player player) {
        if (player.equals(player1)) {
            return player2;
        }
        if (player.equals(player2)) {
            return player1;
        }
        throw new IllegalArgumentException("El jugador no participa del juego: " + player);
    }

    public Player player(int id) {
        if (player1.id() == id) {
            return player1;
        }
        if (player2.id() == id) {
            return player2;
        }
        throw new IllegalArgumentException("El jugador no participa del juego: " + id);
    }

    public boolean isOver() {
        return winner != null;
    }

    public Player winner() {
        if(!isOver())
            return null;
        return winner;
    }

    public Board board() {
        return board;
    }

    public String boardFormat(){
        return board.format();
    }

    public List<Player> players() {
        return List.of(player1, player2);
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Player shooter, Position target, ShotResult result) {
        for (GameObserver observer : observers) {
            observer.onShot(shooter, target, result);
            if (isOver()) {
                observer.onGameOver();
            }
        }
    }

}
