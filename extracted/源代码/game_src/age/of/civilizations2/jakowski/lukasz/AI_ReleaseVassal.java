// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_ReleaseVassal
{
    protected int iCivID;
    protected List<Integer> lProvinces;
    
    protected AI_ReleaseVassal(final int iCivID, final int nProvinceID) {
        this.lProvinces = new ArrayList<Integer>();
        this.iCivID = iCivID;
        this.addProvince(nProvinceID);
    }
    
    protected final void addProvince(final int nProvinceID) {
        this.lProvinces.add(nProvinceID);
    }
    
    protected final boolean haveProvince(final int nProvinceID) {
        for (int i = this.lProvinces.size() - 1; i >= 0; --i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return true;
            }
        }
        return false;
    }
    
    protected final boolean removeProvinceID(final int nProvinceID) {
        for (int i = this.lProvinces.size() - 1; i >= 0; --i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                this.lProvinces.remove(i);
                return true;
            }
        }
        return false;
    }
}
