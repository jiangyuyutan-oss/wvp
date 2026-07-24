// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Skills
{
    protected int iPoints;
    protected int iPointsMax;
    
    protected AI_Skills(final int iPoints, final int iPointsMax) {
        this.iPoints = iPoints;
        this.iPointsMax = iPointsMax;
    }
    
    protected void addPoint_CivID(final int nCivID) {
        SkillsManager.add_PopGrowth(nCivID);
        this.iPoints = CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH;
    }
    
    protected float getScore_Personality(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.TECH_POP;
    }
    
    protected float getScore(final int nCivID) {
        return this.getScore_Personality(nCivID) * (1.0f - this.iPoints / (float)this.iPointsMax);
    }
}
