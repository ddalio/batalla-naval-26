package batallanaval.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import batallanaval.factory.GameFactory;
<<<<<<< HEAD
import batallanaval.factory.ShipFactory;
=======
>>>>>>> refactor-ships
import batallanaval.rules.TerminationCriterion;

/**
 * Partida entre dos jugadores sobre un tablero compartido.
 * Es el unico dueno del turno y del ganador. Empieza el jugador 1.
 */
public class Game {

    private final Board board;
    private final Player player1;
    private final Player player2;
    private final ShipFactory shipFactory;
    private final TerminationCriterion criterion;
    private final List<GameObserver> observers = new ArrayList<>();
    private Player current;
    private Player winner;
    private boolean started;

    public Game(Board board, Player player1, Player player2, GameFactory factory) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
<<<<<<< HEAD
        this.shipFactory = factory.createShipFactory();
        this.criterion = factory.createCriterionFactory().createTerminationCriterion();
=======
        // setear fleet de cada jugador en el tablero con el gamefactory
        setFleet(player1, factory.createFleet());
        setFleet(player2, factory.createFleet());
        this.criterion = factory.createCriterion();
>>>>>>> refactor-ships
        this.current = player1;
    }

    

    /**
     * Crea y ubica un barco del jugador.
     * Pre: no hubo disparos todavia (IllegalStateException) y la ubicacion es valida
     * (InvalidPlacementException).
     */
<<<<<<< HEAD
    public void placeShip(Player player, Class<? extends Ship> type, Position origin, Orientation orientation) {
=======
    public void placeShip(Player player, Ship ship, Position origin, Orientation orientation) {
>>>>>>> refactor-ships
        opponentOf(player); // valida que el jugador participe
        if (started) {
            throw new IllegalStateException("No se pueden ubicar barcos una vez iniciados los disparos");
        }
<<<<<<< HEAD
        Ship ship = shipFactory.create(type, player, origin, orientation);
        board.place(ship);
=======
        board.place(ship, origin, orientation);
>>>>>>> refactor-ships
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

        if (result == ShotResult.WATER) {
            current = opponentOf(shooter);
        } else if (criterion.isMet(board.fleetOf(opponentOf(shooter)))) {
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

    public boolean isOver() {
        return winner != null;
    }

    public Optional<Player> winner() {
        return Optional.ofNullable(winner);
    }

    public Board board() {
        return board;
    }

    public List<Player> players() {
        return List.of(player1, player2);
    }

    /** Flota que cada jugador debe ubicar segun la version. */
    public List<Class<? extends Ship>> fleet() {
        return shipFactory.fleet();
    }

    /** Descripcion breve del barco para pedir su ubicacion por consola. */
    public String describeShip(Class<? extends Ship> type) {
        Ship sample = shipFactory.create(type, player1, new Position(0, 0), Orientation.HORIZONTAL);
        return sample.name() + " (largo " + sample.length() + ")";
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

<<<<<<< HEAD
    public void notifyObservers(Player shooter, Position target, ShotResult result) {
        for(GameObserver o : observers) {
            o.onShot(shooter, target, result);
            if (winner != null) {
                o.onGameOver(winner);
            }
        }
    }
=======
    private void setFleet(Player player, Fleet createFleet) {
        for(Ship ship : createFleet.ships()) {
            ship.setOwner(player);
        }
        player.setFleet(createFleet);
    }

>>>>>>> refactor-ships
}
