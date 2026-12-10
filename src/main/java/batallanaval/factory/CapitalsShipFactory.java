package batallanaval.factory;

import java.util.List;

import batallanaval.model.ShipCatalog;

/** Flota de 2 Capital, 1 Submarinos, 1 Genéricos y 1 Crucero */
public class CapitalsShipFactory extends ShipFactory {
    
    @Override
    public  List<ShipCatalog> fleet(){
        return List.of(
            ShipCatalog.CAPITAL,
            ShipCatalog.CAPITAL,
            ShipCatalog.SUBMARINE,
            ShipCatalog.GENERIC,
            ShipCatalog.CRUISER
        );
    }
}
