package batallanaval.factory;

import java.util.List;

/** Catalogo de versiones disponibles. Agregar una version solo toca este archivo. */
public final class GameCatalog {


    public GameCatalog() {
    }

    public  List<String> options() {
        List<String> options = List.of(
            "Version 1: 5 barcos genéricos. Termina cuando TODOS los barcos se hunden",
            "Version 2: 2 barcos genéricos, 1 submarino y 1 capital. Termina cuando el Capital se hunde",
            "Version 3: 1 barcos genérico, 1 submarino, 1 crucero y 1 capital. Termina cuando el Capital se hunde o hunde el resto menos el capital",
            "Version 4: 2 barcos genérico, 2 submarino, 2 crucero. Termina cuando el TODOS los barcos de un tipo se hunden"
        );
        return options;
    }

    public GameFactory getFactory(int version) {
        try {
            switch (version) {
                case 1:
                    return new GameFactoryV1();
                case 2:
                    return new GameFactoryV2();
                case 3:
                    return new GameFactoryV3();
                case 4:
                    return new GameFactoryV4();
                default:
                    break;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Versión desconocida: " + version);
        }
        return new GameFactoryNull();                       
    }
}
