// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Scenario_GameData_Province2 implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<Integer> lProvinceOwners;
    
    Scenario_GameData_Province2() {
        this.lProvinceOwners = null;
    }
    
    protected final void buildProvinceOwners() {
        this.lProvinceOwners = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            this.lProvinceOwners.add(CFG.game.getProvince(i).getCivID());
        }
    }
    
    protected final List<Integer> getProvinceOwners() {
        return this.lProvinceOwners;
    }
}
