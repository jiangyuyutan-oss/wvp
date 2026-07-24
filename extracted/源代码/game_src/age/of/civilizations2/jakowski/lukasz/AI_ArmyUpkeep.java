// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class AI_ArmyUpkeep
{
    protected int iProvinceID;
    protected int iCost;
    protected float fScore;
    
    protected AI_ArmyUpkeep(final int nCivID, final int nProvinceID) {
        this.fScore = 0.0f;
        this.iProvinceID = nProvinceID;
        this.iCost = (int)CFG.game_NextTurnUpdate.getMilitaryUpkeep(nProvinceID, nCivID);
    }
}
