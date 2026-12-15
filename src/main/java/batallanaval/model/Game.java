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

    public Game(Board board, Player player1, Player player2, GameFactory factory) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
        // setear fleet de cada jugador en el tablero con el gamefactory
        setFleet(player1, factory.createFleet());
        setFleet(player2, factory.createFleet());
        this.criterion = factory.createCriterion();
        this.current = player1;
    }

    

    /**
     * Crea y ubica un barco del jugador.
     * Pre: no hubo disparos todavia (IllegalStateException) y la ubicacion es valida
     * (InvalidPlacementException).
     */
    public void placeShip(Player player, Ship ship, Position origin, Orientation orientation) {
        opponentOf(player); // valida que el jugador participe
        if (started) {
            throw new IllegalStateException("No se pueden ubicar barcos una vez iniciados los disparos");
        }
        board.place(ship, origin, orientation);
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

    public Player winner() throws IllegalAccessException {
        if(!isOver())
            throw new IllegalAccessException("El juego todavía no ha terminado.");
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

    private void setFleet(Player player, Fleet createFleet) {
        for(Ship ship : createFleet.ships()) {
            ship.setOwner(player);
        }
        player.setFleet(createFleet);
    }

    private void notifyObservers(Player shooter, Position target, ShotResult result) {
        for (GameObserver observer : observers) {
            observer.onShot(shooter, target, result);
            if (isOver()) {
                observer.onGameOver(winner);
            }
        }
    }

}
