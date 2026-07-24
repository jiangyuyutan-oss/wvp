// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Construction_GameData_Fort extends Construction_GameData
{
    protected Construction_GameData_Fort(final int iProvinceID, final int iNumOfTurnsLeft) {
        super(iProvinceID, iNumOfTurnsLeft);
        this.constructionType = ConstructionType.FORT;
    }
    
    @Override
    protected void onConstructed(final int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() == nCivID) {
            BuildingsManager.buildFort(this.iProvinceID, nCivID);
        }
    }
}
