package batallanaval.factory;

import java.util.List;

import batallanaval.model.ShipCatalog;

/** Flota de 5 barcos Genéricos */
public class StandardShipFactory extends ShipFactory {
    
    @Override
    public  List<ShipCatalog> fleet(){
        return List.of(
            super.create(ShipCatalog.GENERIC)
            super.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC),
            this.create(ShipCatalog.GENERIC)
        );
    }
}
