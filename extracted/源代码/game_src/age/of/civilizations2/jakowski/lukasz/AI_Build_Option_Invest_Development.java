// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Build_Option_Invest_Development extends AI_Build_Option
{
    @Override
    protected float getScore(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_DEVELOPMENT * (1.0f - CFG.game.getCiv(nCivID).getInvestsSize_Development() * 2 / (float)CFG.game.getCiv(nCivID).getNumOfProvinces()) * (0.65f + 0.45f * (1.0f - CFG.game.getCiv(nCivID).fAverageDevelopment / CFG.game.getCiv(nCivID).getTechnologyLevel()));
    }
    
    @Override
    protected AI_Build getData(final int nCivID) {
        return new AI_Build_Invest_Development(nCivID, this.getMoney(nCivID));
    }
}
