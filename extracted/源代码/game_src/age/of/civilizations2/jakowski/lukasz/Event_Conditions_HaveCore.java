// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Event_Conditions_HaveCore extends Event_Conditions
{
    protected int iCivID;
    protected List<Integer> lProvinces;
    protected int iPercentage;
    
    Event_Conditions_HaveCore() {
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
        int numOut = 0;
        try {
            for (int i = 0; i < this.lProvinces.size(); ++i) {
                if (CFG.game.getProvince(this.lProvinces.get(i)).getCore().getHaveACore(this.getCivID())) {
                    ++numOut;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
        return numOut / (float)this.lProvinces.size() <= this.getValue() / 100.0f;
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("HaveACore") + ": " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("HaveACore");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_HAVEARMY);
    }
}
