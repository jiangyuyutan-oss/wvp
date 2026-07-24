// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Construction_GameData_Supply extends Construction_GameData
{
    protected Construction_GameData_Supply(final int iProvinceID, final int iNumOfTurnsLeft) {
        super(iProvinceID, iNumOfTurnsLeft);
        this.constructionType = ConstructionType.SUPPLY;
    }
    
    @Override
    protected void onConstructed(final int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() == nCivID) {
            BuildingsManager.buildSupply(this.iProvinceID, nCivID);
        }
    }
}
