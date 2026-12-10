package batallanaval.factory;

import java.util.List;

import batallanaval.model.Ship;

/** Versiones 3: un capital y varias flotas de submarinos y cruceros */
public class CapitalAndFleetFactory extends ShipFactory {

    @Override
    public List<Class<? extends Ship>> fleet() {
        return ShipCatalog.capitalAndFleet();
    }
}
