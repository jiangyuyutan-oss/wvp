// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Build_Option_Invest extends AI_Build_Option
{
    @Override
    protected float getScore(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST * (1.0f - CFG.game.getCiv(nCivID).getInvestsSize() / (float)CFG.game.getCiv(nCivID).getNumOfProvinces());
    }
    
    @Override
    protected AI_Build getData(final int nCivID) {
        return new AI_Build_Invest(nCivID, this.getMoney(nCivID));
    }
}
