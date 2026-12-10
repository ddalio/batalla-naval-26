package batallanaval.factory;

import java.util.List;

import batallanaval.model.ShipCatalog;

/** Flota de un Capital, 2 Submarinos y 2 Genéricos */
public class CapitalSimpleFactory extends ShipFactory {
    
    @Override
    public  List<ShipCatalog> fleet(){
        return List.of(
            ShipCatalog.CAPITAL,
            ShipCatalog.GENERIC,
            ShipCatalog.GENERIC,
            ShipCatalog.SUBMARINE,
            ShipCatalog.SUBMARINE
        );
    }
}
