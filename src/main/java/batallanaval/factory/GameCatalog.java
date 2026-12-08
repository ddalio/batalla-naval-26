package batallanaval.factory;

import batallanaval.model.Orientation;
import batallanaval.model.Player;
import batallanaval.model.Position;
import batallanaval.model.Ship;
import java.util.List;

/** Catalogo de versiones disponibles. Agregar una version solo toca este archivo. */
public final class GameCatalog {

    private static final ShipFactory SAMPLE_FACTORY = new StandardShipFactory();
    private static final Player SAMPLE_OWNER = new Player(0, "muestra");

    private GameCatalog() {
    }

    public static List<GameOption> options() {
        return List.of(
                new GameOption("Version 1 - flota clasica", List.of(),
                        choice -> new ClassicGameFactory()),
                new GameOption("Version 2 - hundir el capital", List.of(),
                        choice -> new CapitalGameFactory()),
                new GameOption("Version 3 - flota o capital", List.of(),
                        choice -> new FleetOrCapitalGameFactory()),
                new GameOption("Version 4 - hundir un tipo", standardShipNames(),
                        choice -> new TypeHuntGameFactory(shipTypeNamed(choice))));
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
