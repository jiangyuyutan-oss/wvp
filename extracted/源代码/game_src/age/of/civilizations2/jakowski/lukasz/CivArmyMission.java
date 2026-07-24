// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class CivArmyMission implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected CivArmyMission_Type MISSION_TYPE;
    protected int iProvinceID;
    protected int toProvinceID;
    protected int iArmy;
    protected int MISSION_ID;
    protected int iObsolate;
    protected int TURN_ID;
    
    CivArmyMission() {
        this.MISSION_TYPE = CivArmyMission_Type.PREAPARE_FOR_WAR;
        this.iArmy = 0;
        this.MISSION_ID = 0;
        this.iObsolate = 10;
        this.TURN_ID = 0;
    }
    
    protected boolean canMakeAction(final int nCivID, final int iTurnsLeft) {
        return true;
    }
    
    protected boolean action(final int nCivID) {
        return true;
    }
    
    protected boolean prepareData() {
        return true;
    }
    
    protected void onRemove() {
    }
}
