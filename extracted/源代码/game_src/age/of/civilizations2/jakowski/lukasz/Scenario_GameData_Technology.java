// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Scenario_GameData_Technology implements Serializable
{
    private static final long serialVersionUID = 0L;
    private int iContinentID;
    private int iPercentage;
    
    protected Scenario_GameData_Technology(final int iContinentID, final int iPercentage) {
        this.iContinentID = iContinentID;
        this.iPercentage = iPercentage;
    }
    
    protected final int getPercentage() {
        return this.iPercentage;
    }
    
    protected final void setPercentage(final int iPercentage) {
        this.iPercentage = iPercentage;
    }
    
    protected final int getContinentID() {
        return this.iContinentID;
    }
    
    protected final void setContinentID(final int iContinentID) {
        this.iContinentID = iContinentID;
    }
}
