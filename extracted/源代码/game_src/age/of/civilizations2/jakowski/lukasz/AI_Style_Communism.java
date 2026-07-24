// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Style_Communism extends AI_Style
{
    protected AI_Style_Communism() {
        this.TAG = "COMMUNISM";
        this.PERSONALITY_MIN_MILITARY_SPENDINGS_DEFAULT = 0.14f;
        this.PERSONALITY_MIN_MILITARY_SPENDINGS_RANDOM = 15;
        this.PERSONALITY_MIN_HAPPINESS_DEFAULT = 56;
        this.PERSONALITY_MIN_HAPPINESS_RANDOM = 18;
        this.PERSONALITY_FORGIVNESS_DEFAULT = 0.6f;
        this.PERSONALITY_FORGIVNESS_RANDOM = 80;
    }
    
    @Override
    protected void buildStartingBuildings(final int nCivID) {
        super.buildStartingBuildings(nCivID);
        try {
            if (CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0 && CFG.game.getCiv(nCivID).getTechnologyLevel() >= BuildingsManager.getWorkshop_TechLevel(1) * 0.92f) {
                CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).setLevelOfWorkshop(Math.max(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getLevelOfWorkshop(), 1));
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
}
