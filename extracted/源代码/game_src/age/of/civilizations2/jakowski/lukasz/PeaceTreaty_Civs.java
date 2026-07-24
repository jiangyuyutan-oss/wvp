// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class PeaceTreaty_Civs implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iCivID;
    protected List<Integer> lProvincesLost;
    protected boolean showProvinces;
    
    protected PeaceTreaty_Civs(final int iCivID) {
        this.lProvincesLost = new ArrayList<Integer>();
        this.showProvinces = false;
        this.iCivID = iCivID;
    }
    
    protected final int getVictoryPointsTotal() {
        int out = 0;
        for (int i = 0; i < this.lProvincesLost.size(); ++i) {
            out += CFG.game.getProvinceValue(this.lProvincesLost.get(i));
        }
        return out;
    }
}
