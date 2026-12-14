/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package batallanaval.rules;

import batallanaval.model.Fleet;

/** No criterio. Manejo de errores */
public class NullCriterion implements TerminationCriterion{

    @Override
    public boolean isMet(Fleet enemyFleet) {
        return true; // or false? idk
    }

}
