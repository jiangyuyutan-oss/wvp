// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Civilization_Region_Style
{
    protected void updatePB(final int nProvinceID, final int withProvinceID) {
        CFG.game.getProvince(nProvinceID).getProvinceBordersLandByLand(withProvinceID).updateDrawProvinceBorder_CivilizationRegion();
    }
}
