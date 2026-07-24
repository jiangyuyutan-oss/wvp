// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Frontline
{
    protected List<Integer> lProvinces;
    protected int iRegionID;
    protected int iWithCivID;
    protected boolean bordersWithEnemy;
    
    protected AI_Frontline(final int nProvinceID, final int iRegionID, final int iWithCivID, final boolean bordersWithEnemy) {
        this.lProvinces = new ArrayList<Integer>();
        this.iRegionID = -1;
        this.iWithCivID = 0;
        this.bordersWithEnemy = false;
        this.lProvinces.add(nProvinceID);
        this.iRegionID = iRegionID;
        this.iWithCivID = iWithCivID;
        this.bordersWithEnemy = bordersWithEnemy;
    }
    
    protected boolean containsProvince(final int nProvinceID) {
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    protected int getFrontLineArmy(final int nCivID) {
        int out = 0;
        for (int i = this.lProvinces.size() - 1; i >= 0; --i) {
            out += CFG.game.getProvince(this.lProvinces.get(i)).getArmyCivID(nCivID);
        }
        return out;
    }
}
