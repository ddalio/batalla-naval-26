package batallanaval.factory;

import java.util.List;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;

/** Catalogo de versiones disponibles. Agregar una version solo toca este archivo. */
public final class GameCatalog {

    private static final ShipFactory SAMPLE_FACTORY = new StandardShipFactory();
    private static final Player SAMPLE_OWNER = new Player(0, "muestra");

    private GameCatalog() {
    }

    public static List<GameOption> options() {
        return List.of(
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
    }

    private static List<String> standardShipNames() {
        return ShipCatalog.standardFleet().stream()
                .map(GameCatalog::nameOf)
                .toList();
    }

    private static Class<? extends Ship> shipTypeNamed(String name) {
        return ShipCatalog.standardFleet().stream()
                .filter(type -> nameOf(type).equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de barco desconocido: " + name));
    }

    private static String nameOf(Class<? extends Ship> type) {
        return SAMPLE_FACTORY.create(type, SAMPLE_OWNER, new Position(0, 0), Orientation.HORIZONTAL).name();
    }
}
