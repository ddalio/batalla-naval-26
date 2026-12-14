/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package batallanaval.model.ships;

import batallanaval.model.Ship;
import batallanaval.model.ShipCatalog;


public class Null extends Ship{

    @Override
    public String name() {
        return "Null";
    }

    @Override
    public ShipCatalog type() {
        return ShipCatalog.NULL;
    }

    @Override
    public String symbol() {
        return "";
    }

    @Override
    public int length() {
        return 0;
    }

}
