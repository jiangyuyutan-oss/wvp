// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

public class RegroupArmy_Data_AtPeace extends RegroupArmy_Data
{
    protected RegroupArmy_Data_AtPeace(final int nCivID, final int fromProvinceID, final int toProvinceID) {
        super(nCivID, fromProvinceID, toProvinceID);
    }
    
    @Override
    protected boolean continueMovingArmy(final int nCivID) {
        return !CFG.game.getCiv(nCivID).isAtWar() && super.continueMovingArmy(nCivID);
    }
}
