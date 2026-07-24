// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_Skills_Administration extends AI_Skills
{
    protected AI_Skills_Administration(final int iPoints, final int iPointsMax) {
        super(iPoints, iPointsMax);
    }
    
    @Override
    protected void addPoint_CivID(final int nCivID) {
        SkillsManager.add_Administration(nCivID);
        this.iPoints = CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION;
    }
    
    @Override
    protected float getScore_Personality(final int nCivID) {
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.TECH_ADMINISTARTION;
    }
}
