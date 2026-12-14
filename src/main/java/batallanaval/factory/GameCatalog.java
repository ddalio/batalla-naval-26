package batallanaval.factory;

import java.util.ArrayList;
import java.util.List;

/** Catalogo de versiones disponibles. Agregar una version solo toca este archivo. */
public final class GameCatalog {

    private static final List<GameFactory> FACTORIES = List.of(
            new GameFactoryNull(),
            new GameFactoryV1(),
            new GameFactoryV2(),
            new GameFactoryV3(),
            new GameFactoryV4());

    public GameCatalog() {
    }

    public static List<String> options() {
        List<String> options = new ArrayList<>();
        for(GameFactory factory : FACTORIES){
            options.add(factory.description());
        }
        return options;
    }

    public GameFactory getFactory(int version) {
        try {
            for(GameFactory factory : FACTORIES){
                if(factory.version() == version)
                    return factory;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Versión desconocida: " + version);
        }
        return new GameFactoryNull();                       
    }
}
