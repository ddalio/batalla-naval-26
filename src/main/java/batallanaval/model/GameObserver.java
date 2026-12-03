package batallanaval.model;

/** Observer: las vistas se enteran de lo que pasa en el juego sin que el modelo las conozca. */
public interface GameObserver {

    void onShot(Player shooter, Position target, ShotResult result);

    void onGameOver(Player winner);
}
