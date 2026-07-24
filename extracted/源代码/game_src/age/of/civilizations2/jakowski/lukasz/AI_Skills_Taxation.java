// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Skills_Taxation extends AI_Skills
{
    protected AI_Skills_Taxation(final int iPoints, final int iPointsMax) {
        super(iPoints, iPointsMax);
    }
    
    @Override
    protected void addPoint_CivID(final int nCivID) {
        SkillsManager.add_IncomeTaxation(nCivID);
        this.iPoints = CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION;
    }
    
    @Override
    protected float getScore_Personality(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.TECH_TAXATION;
    }
}
