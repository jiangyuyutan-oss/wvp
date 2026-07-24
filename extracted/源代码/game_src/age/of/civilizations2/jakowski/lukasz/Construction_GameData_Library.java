// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Construction_GameData_Library extends Construction_GameData
{
    protected Construction_GameData_Library(final int iProvinceID, final int iNumOfTurnsLeft) {
        super(iProvinceID, iNumOfTurnsLeft);
        this.constructionType = ConstructionType.LIBRARY;
    }
    
    @Override
    protected void onConstructed(final int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() == nCivID) {
            BuildingsManager.buildLibrary(this.iProvinceID, nCivID);
        }
    }
}
