// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;

class CivArmyMission_PrepareForWar extends CivArmyMission
{
    protected int iTurnsRequiredToMoveToFrontLine;
    
    protected CivArmyMission_PrepareForWar(final int nCivID, final int fromProvinceID, final int toProvinceID, final int iArmy, final int MISSION_ID) {
        this.iTurnsRequiredToMoveToFrontLine = 1;
        this.iArmy = iArmy;
        this.iProvinceID = fromProvinceID;
        this.toProvinceID = toProvinceID;
        this.MISSION_ID = MISSION_ID;
        RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data(nCivID, this.iProvinceID, toProvinceID);
        this.iTurnsRequiredToMoveToFrontLine = tryRegroupArmy.getRouteSize();
        Gdx.app.log("AoC", "CivArmyMission_PrepareForWar -> INIT: " + CFG.game.getCiv(nCivID).getCivName() + ", LEFT: " + this.iTurnsRequiredToMoveToFrontLine);
        tryRegroupArmy = null;
    }
    
    @Override
    protected boolean canMakeAction(final int nCivID, final int iTurnsLeft) {
        return true;
    }
    
    @Override
    protected boolean action(final int nCivID) {
        if (this.iProvinceID != this.toProvinceID) {
            final RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data(nCivID, this.iProvinceID, this.toProvinceID);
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
