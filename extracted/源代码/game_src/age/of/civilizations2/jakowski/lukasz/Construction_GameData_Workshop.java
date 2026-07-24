// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Construction_GameData_Workshop extends Construction_GameData
{
    protected Construction_GameData_Workshop(final int iProvinceID, final int iNumOfTurnsLeft) {
        super(iProvinceID, iNumOfTurnsLeft);
        this.constructionType = ConstructionType.WORKSHOP;
    }
    
    @Override
    protected void onConstructed(final int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() == nCivID) {
            BuildingsManager.buildWorkshop(this.iProvinceID, nCivID);
        }
    }
}
