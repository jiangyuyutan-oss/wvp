// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Event_Conditions_ControlsProvinces extends Event_Conditions
{
    protected int iCivID;
    protected List<Integer> lProvinces;
    protected int iPercentage;
    
    Event_Conditions_ControlsProvinces() {
        this.iCivID = -1;
        this.lProvinces = new ArrayList<Integer>();
        this.iPercentage = 100;
    }
    
    @Override
    protected int getCivID() {
        return this.iCivID;
    }
    
    @Override
    protected void setCivID(final int nCivID) {
        this.iCivID = nCivID;
    }
    
    @Override
    protected int getValue() {
        return this.iPercentage;
    }
    
    @Override
    protected void setValue(final int nValue) {
        this.iPercentage = nValue;
    }
    
    @Override
    protected List<Integer> getProvinces() {
        return this.lProvinces;
    }
    
    @Override
    protected void setProvinces(final List<Integer> nProvinces) {
        this.lProvinces.clear();
        for (int i = 0; i < nProvinces.size(); ++i) {
            this.lProvinces.add(nProvinces.get(i));
        }
    }
    
    @Override
    protected boolean updateCivIDAfterRemove(final int nRemovedCivID) {
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            return true;
        }
        if (nRemovedCivID < this.iCivID) {
            --this.iCivID;
        }
        return false;
    }
    
    @Override
    protected boolean outCondition() {
        int numOfControlledProvinces = 0;
        try {
            for (int i = 0; i < this.lProvinces.size(); ++i) {
                if (CFG.game.getProvince(this.lProvinces.get(i)).getCivID() == this.getCivID() && CFG.game.getProvince(this.lProvinces.get(i)).getTrueOwnerOfProvince() == this.getCivID()) {
                    ++numOfControlledProvinces;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
        return numOfControlledProvinces / (float)this.lProvinces.size() <= this.getValue() / 100.0f;
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("ControlsProvinces") + ": " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("ControlsProvinces");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_CONTROLS_PROVINCES);
    }
}
