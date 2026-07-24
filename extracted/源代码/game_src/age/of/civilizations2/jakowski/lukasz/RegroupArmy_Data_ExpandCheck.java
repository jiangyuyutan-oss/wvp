// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class RegroupArmy_Data_ExpandCheck extends RegroupArmy_Data
{
    protected RegroupArmy_Data_ExpandCheck(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        super(nCivID, fromProvinceID, toProvinceID);
    }
    
    @Override
    protected boolean continueMovingArmy(final int nCivID) {
        return (CFG.game.getProvince(this.getToProvinceID()).getCivID() == 0 || CFG.game.getProvince(this.getToProvinceID()).getCivID() == nCivID) && super.continueMovingArmy(nCivID);
    }
}
