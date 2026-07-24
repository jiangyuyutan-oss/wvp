// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Construction_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected ConstructionType constructionType;
    protected int iProvinceID;
    protected int iNumOfTurnsLeft;
    
    protected Construction_GameData(final int iProvinceID, final int iNumOfTurnsLeft) {
        this.constructionType = ConstructionType.PORT;
        this.iProvinceID = iProvinceID;
        this.iNumOfTurnsLeft = iNumOfTurnsLeft;
    }
    
    protected void onConstructed(final int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() == nCivID) {
            BuildingsManager.buildPort(this.iProvinceID, nCivID);
        }
    }
}
