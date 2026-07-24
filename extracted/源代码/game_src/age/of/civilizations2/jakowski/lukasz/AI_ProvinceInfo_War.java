// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_ProvinceInfo_War
{
    protected int iProvinceID;
    protected float iValue;
    protected boolean ownFrontProvince;
    protected List<Integer> lProvinces_Enemy;
    
    protected AI_ProvinceInfo_War(final int iProvinceID, final int iValue, final boolean ownFrontProvince) {
        this.ownFrontProvince = false;
        this.lProvinces_Enemy = new ArrayList<Integer>();
        this.iProvinceID = iProvinceID;
        this.iValue = (float)iValue;
        this.ownFrontProvince = ownFrontProvince;
    }
    
    protected final void buildEnemyProvinces(final int nCivID) {
        for (int i = 0; i < CFG.game.getProvince(this.iProvinceID).getNeighboringProvincesSize(); ++i) {
            if (CFG.game.getCivsAtWar(nCivID, CFG.game.getProvince(CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i)).getCivID())) {
                this.lProvinces_Enemy.add(CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i));
            }
        }
    }
    
    protected final boolean enemyProvinceBordersWithOurTrueProvince(final int nCivID) {
        for (int i = 0; i < this.lProvinces_Enemy.size(); ++i) {
            for (int j = 0; j < CFG.game.getProvince(this.lProvinces_Enemy.get(i)).getNeighboringProvincesSize(); ++j) {
                if (CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Enemy.get(i)).getNeighboringProvinces(j)).getCivID() == nCivID) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected final boolean isOccupied() {
        return CFG.game.getProvince(this.iProvinceID).isOccupied();
    }
    
    protected final int getArmy(final int nCivID) {
        return CFG.game.getProvince(this.iProvinceID).getArmyCivID(nCivID);
    }
    
    protected final int getRecruitableArmy(final int nCivID) {
        return CFG.gameAction.getRecruitableArmy(this.iProvinceID, nCivID);
    }
}
