package batallanaval.factory;

import java.util.List;
import java.util.function.Function;

/**
 * Una version jugable del catalogo: etiqueta para el menu, parametros extra
 * que el usuario debe elegir y como construir su GameFactory.
 */
public record GameOption(String label, List<String> choices, Function<String, GameFactory> builder) {

    public GameOption {
        choices = List.copyOf(choices);
    }

    /** Verdadero si la version necesita que el usuario elija un parametro extra. */
    public boolean needsChoice() {
        return !choices.isEmpty();
    }

    public GameFactory create(String choice) {
        return builder.apply(choice);
    }
}
