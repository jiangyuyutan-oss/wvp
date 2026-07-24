// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class CivArmyMission_ColonizeProvince_Just extends CivArmyMission
{
    private int iCivID;
    private int iColonizeProvinceID;
    
    protected CivArmyMission_ColonizeProvince_Just(final int nCivID, final int colonizeProvinceID) {
        this.toProvinceID = colonizeProvinceID;
        this.iColonizeProvinceID = colonizeProvinceID;
        this.MISSION_ID = -1;
        this.iCivID = nCivID;
        this.MISSION_TYPE = CivArmyMission_Type.COLONIZE_PROVINCE;
        this.TURN_ID = Game_Calendar.TURN_ID;
        this.iObsolate = (int)Math.max(CFG.game.getProvincesSize() * 0.01f, 30.0f);
        this.iArmy = 0;
        this.generateColonizeData();
    }
    
    protected final boolean generateColonizeData() {
        this.iProvinceID = -1;
        if (CFG.game.getCiv(this.iCivID).iBudget < 0) {
            this.iObsolate = 0;
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return false;
        }
        for (int i = 0; i < CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringProvincesSize(); ++i) {
            if (this.iCivID == CFG.game.getProvince(CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringProvinces(i)).getCivID()) {
                this.iProvinceID = CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringProvinces(i);
                break;
            }
        }
        this.lockTreasury();
        if (this.iProvinceID < 0) {
            this.iObsolate = 0;
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean canMakeAction(final int nCivID, final int iTurnsLeft) {
        return true;
    }
    
    @Override
    protected boolean action(final int nCivID) {
        if (CFG.game.getProvince(this.iColonizeProvinceID).getCivID() != 0) {
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return true;
        }
        if (DiplomacyManager.colonizeWastelandProvince(this.iColonizeProvinceID, this.iCivID)) {
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            CFG.game.getCiv(this.iCivID).buildCivPersonality_Colonization();
            return true;
        }
        this.lockTreasury();
        return false;
    }
    
    protected final void lockTreasury() {
        final int colonizeCost = (int)(DiplomacyManager.getColonizeCost(this.iColonizeProvinceID, this.iCivID) * 1.05f);
        CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = Math.max(CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury, colonizeCost);
        if (CFG.game.getCiv(this.iCivID).iBudget > 0) {
            if (CFG.game.getCiv(this.iCivID).getMoney() > 0L && CFG.game.getCiv(this.iCivID).getMoney() < colonizeCost) {
                this.iObsolate = Math.max(this.iObsolate, Math.max(2, (int)Math.ceil(CFG.game.getCiv(this.iCivID).getMoney() / (float)colonizeCost)));
            }
            else {
                this.iObsolate = Math.max(2, this.iObsolate);
            }
        }
    }
}
