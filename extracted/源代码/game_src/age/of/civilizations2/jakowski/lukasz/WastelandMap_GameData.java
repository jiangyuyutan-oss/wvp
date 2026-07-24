// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class WastelandMap_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private List<Integer> lWastelandProvincesIDs;
    
    protected WastelandMap_GameData() {
        this.sName = "";
        this.lWastelandProvincesIDs = new ArrayList<Integer>();
    }
    
    protected final void generateData() {
        if (this.lWastelandProvincesIDs != null) {
            this.lWastelandProvincesIDs.clear();
        }
        else {
            this.lWastelandProvincesIDs = new ArrayList<Integer>();
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getWasteland() >= 0) {
                this.lWastelandProvincesIDs.add(i);
            }
        }
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
    }
    
    protected final int getWastelandProvincesSize() {
        return this.lWastelandProvincesIDs.size();
    }
    
    protected final int getWastelandProvinceID(final int i) {
        return this.lWastelandProvincesIDs.get(i);
    }
}
