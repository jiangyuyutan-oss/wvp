// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class RegroupArmy_Data_AtWar extends RegroupArmy_Data
{
    protected RegroupArmy_Data_AtWar(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        super(nCivID, fromProvinceID, toProvinceID);
    }
    
    @Override
    protected boolean continueMovingArmy(final int nCivID) {
        return CFG.game.getCiv(nCivID).isAtWar() && !CFG.game.getProvince(this.getFromProvinceID()).getBordersWithEnemy() && super.continueMovingArmy(nCivID);
    }
}
