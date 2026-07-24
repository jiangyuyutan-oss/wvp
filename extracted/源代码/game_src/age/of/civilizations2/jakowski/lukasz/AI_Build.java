// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Build
{
    protected List<List<Integer>> lProvincesToBuild;
    protected int iProvincesToBuild_NumOfElements;
    protected int iMaxDangerLevel;
    
    protected AI_Build(final int nCivID, final long nMoney) {
        this.lProvincesToBuild = new ArrayList<List<Integer>>();
        this.iProvincesToBuild_NumOfElements = 0;
        this.iMaxDangerLevel = 0;
    }
    
    protected boolean build(final int nCivID, final int iteration, final boolean out) {
        return false;
    }
    
    protected int getNumOfAlreadyBuilt(final int nCivID) {
        return 0;
    }
    
    protected long getMoney(final int nCivID) {
        if (CFG.game.getCiv(nCivID).getMoney() < AI_Style.getMoney_MinReserve(nCivID)) {
            return 0L;
        }
        return CFG.game.getCiv(nCivID).getMoney() - AI_Style.getMoney_MinReserve(nCivID);
    }
}
