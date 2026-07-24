// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

public class CivArmyMission_RegroupAfterRecruitment_War_Double extends CivArmyMission
{
    protected int iTurnsRequiredToMoveToFrontLine;
    
    protected CivArmyMission_RegroupAfterRecruitment_War_Double(final int nCivID, final int fromProvinceID, final int toProvinceID, final int iArmy) {
        this.iTurnsRequiredToMoveToFrontLine = 1;
        this.iArmy = iArmy;
        this.iProvinceID = fromProvinceID;
        this.toProvinceID = toProvinceID;
        this.MISSION_ID = -1;
        final RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data(nCivID, this.iProvinceID, toProvinceID);
        this.iTurnsRequiredToMoveToFrontLine = tryRegroupArmy.getRouteSize();
        this.MISSION_TYPE = CivArmyMission_Type.REGRUOP_AFTER_RECRUIT;
        this.TURN_ID = Game_Calendar.TURN_ID;
        this.iObsolate = 15;
    }
    
    @Override
    protected boolean canMakeAction(final int nCivID, final int iTurnsLeft) {
        return Game_Calendar.TURN_ID != this.TURN_ID;
    }
    
    @Override
    protected boolean action(final int nCivID) {
        if (this.iProvinceID != this.toProvinceID) {
            final RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data_ToTheFront_Double(nCivID, this.iProvinceID, this.toProvinceID);
            if (tryRegroupArmy.getRouteSize() > 0) {
                if (tryRegroupArmy.getRouteSize() == 1) {
                    return CFG.gameAction.moveArmy(this.iProvinceID, this.toProvinceID, this.iArmy, nCivID, true, false);
                }
                if (CFG.gameAction.moveArmy(this.iProvinceID, tryRegroupArmy.getRoute(0), this.iArmy, nCivID, true, false)) {
                    tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                    tryRegroupArmy.removeRoute(0);
                    tryRegroupArmy.setNumOfUnits(this.iArmy);
                    CFG.game.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
