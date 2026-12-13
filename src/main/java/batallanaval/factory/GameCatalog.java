package batallanaval.factory;

import java.util.List;
<<<<<<< HEAD

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
=======
>>>>>>> refactor-ships

/** Catalogo de versiones disponibles. Agregar una version solo toca este archivo. */
public final class GameCatalog {

    public GameCatalog() {
    }

    public static List<String> options() {
        return List.of(
<<<<<<< HEAD
                new GameOption("Version 1 - flota clasica", List.of(),
                        choice -> forVersion(1)),
                new GameOption("Version 2 - hundir el capital", List.of(),
                        choice -> forVersion(2)),
                new GameOption("Version 3 - flota o capital", List.of(),
                        choice -> forVersion(3)),
                new GameOption("Version 4 - hundir un tipo", standardShipNames(),
                        choice -> forVersion(4, choice)));
    }

    /** Devuelve la factory de la version indicada. La version 4 requiere un tipo objetivo. */
    public static GameFactory forVersion(int version) {
        return switch (version) {
            case 1 -> new ClassicGameFactory();
            case 2 -> new CapitalGameFactory();
            case 3 -> new FleetOrCapitalGameFactory();
            case 4 -> throw new IllegalArgumentException("La version 4 requiere elegir un tipo objetivo");
            default -> throw new IllegalArgumentException("Version desconocida: " + version);
        };
    }

    /** Devuelve la factory de la version indicada, con el tipo objetivo para la version 4. */
    public static GameFactory forVersion(int version, String targetType) {
        if (version != 4) {
            return forVersion(version);
        }
        return new TypeHuntGameFactory(shipTypeNamed(targetType));
=======
                "Version 1: 5 barcos genéricos. Termina cuando TODOS los barcos se hunden",
                "Version 2: 2 barcos genéricos, 1 submarino y 1 capital. Termina cuando el Capital se hunde",
                "Version 3: 1 barcos genérico, 1 submarino, 1 crucero y 1 capital. Termina cuando el Capital se hunde o hunde el resto menos el capital",
                "Version 4: 2 barcos genérico, 2 submarino, 2 crucero. Termina cuando el TODOS los barcos de un tipo se hunden"
        );
>>>>>>> refactor-ships
    }

    public GameFactory getFactory(int version) {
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
                throw new IllegalArgumentException("Versión desconocida: " + version);
        }
    }


}
