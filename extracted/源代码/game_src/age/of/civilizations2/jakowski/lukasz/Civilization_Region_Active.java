// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Civilization_Region_Active
{
    private int iCivID;
    private List<Integer> lActiveRegions;
    private List<Integer> lRegionStyle;
    
    protected Civilization_Region_Active(final int iCivID, final int iRegionID, final int iRegionStyle) {
        this.iCivID = iCivID;
        (this.lActiveRegions = new ArrayList<Integer>()).add(iRegionID);
        (this.lRegionStyle = new ArrayList<Integer>()).add(iRegionStyle);
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final boolean isActive_RegionID(final int nCivRegionID) {
        for (int i = 0; i < this.lActiveRegions.size(); ++i) {
            if (this.lActiveRegions.get(i) == nCivRegionID) {
                return true;
            }
        }
        return false;
    }
    
    protected final void addRegion(final int nCivRegionID, final int nRegionStyle) {
        for (int i = 0; i < this.lActiveRegions.size(); ++i) {
            if (this.lActiveRegions.get(i) == nCivRegionID) {
                return;
            }
        }
        this.lActiveRegions.add(nCivRegionID);
        this.lRegionStyle.add(nRegionStyle);
    }
    
    protected final void removeRegion(final int nCivRegionID) {
        for (int i = 0; i < this.lActiveRegions.size(); ++i) {
            if (this.lActiveRegions.get(i) == nCivRegionID) {
                this.lActiveRegions.remove(i);
                this.lRegionStyle.remove(i);
                return;
            }
        }
    }
    
    protected final int getActiveRegionsSize() {
        return this.lActiveRegions.size();
    }
    
    protected final int getRegionStyleID(final int nCivRegionID) {
        for (int i = 0; i < this.lActiveRegions.size(); ++i) {
            if (this.lActiveRegions.get(i) == nCivRegionID) {
                return this.lRegionStyle.get(i);
            }
        }
        return this.lRegionStyle.get(0);
    }
}
