package batallanaval;

/** Punto de entrada. En esta etapa es un piloto que juega la partida del enunciado. */
public class App {

    private static final String PILOT_BOARD = """
            -- -- -- -- -- -- --
            -- R1 -- -- -- -- --
            -- -- -- -- -- -- --
            -- -- -- -- -- -- --
            -- -- -- R2 -- -- --
            -- -- -- -- -- -- --
            """;

    public static void main(String[] args) {
        PilotGame game = new PilotGame(PILOT_BOARD);
        System.out.println("Tablero inicial:\n" + game);

        game.fire(1, 4, 3);
        System.out.println("\nEl jugador 1 dispara en la fila 4, columna 3:\n" + game);

        if (game.isOver()) {
            System.out.println("\nGano el jugador " + game.getWinner());
        }
    }
}
