// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Build_Option_Tower extends AI_Build_Option
{
    @Override
    protected float getScore(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_TOWER * (1.0f - CFG.game.getCiv(nCivID).iNumOf_Towers / Math.max(CFG.game.getCiv(nCivID).getNumOfProvinces() * BuildingsManager.getTower_MaxLevel(), 1));
    }
    
    @Override
    protected AI_Build getData(final int nCivID) {
        return new AI_Build_Tower(nCivID, this.getMoney(nCivID));
    }
}
