// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PeaceTreaty_ReleaseableVassals implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected List<Integer> lProvinces;
    protected int iReleasesToCivID;
    
    protected PeaceTreaty_ReleaseableVassals(final int iCivID, final int iProvinceID) {
        this.lProvinces = new ArrayList<Integer>();
        this.iReleasesToCivID = -1;
        this.iCivID = iCivID;
        this.lProvinces.add(iProvinceID);
    }
    
    protected int getScoreValue() {
        int out = 0;
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            out += CFG.game.getProvinceValue(this.lProvinces.get(i));
        }
        return Math.max(out, 1);
    }
    
    protected final void addProvince(final int nProvinceID) {
        for (int i = 0; i < this.lProvinces.size(); ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return;
            }
        }
        this.lProvinces.add(nProvinceID);
    }
}
