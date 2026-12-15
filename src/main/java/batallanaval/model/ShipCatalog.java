package batallanaval.model;

public enum ShipCatalog {
    GENERIC("Barco"),
    SUBMARINE("Submarino"),
    CRUISER("Crucero"),
    CAPITAL("Capital"),
    NULL("Null");

    private final String displayName;

    ShipCatalog(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    public static ShipCatalog fromDisplayName(String name) {
        for (ShipCatalog type : values()) {
            if (type.displayName.equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Tipo de barco desconocido: " + name);
    }
}
