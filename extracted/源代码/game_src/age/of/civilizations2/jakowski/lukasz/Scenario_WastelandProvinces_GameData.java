// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.io.Serializable;

public class Scenario_WastelandProvinces_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<Integer> lWastelandProvincesIDs;
    
    protected Scenario_WastelandProvinces_GameData(final List<Integer> lProvinces) {
        this.lWastelandProvincesIDs = lProvinces;
    }
    
    protected final int getWastelandProvincesSize() {
        return this.lWastelandProvincesIDs.size();
    }
    
    protected final int getWastelandProvinceID(final int i) {
        return this.lWastelandProvincesIDs.get(i);
    }
}
