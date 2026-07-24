// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Event_Conditions implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected Event_Type conditionType;
    
    Event_Conditions() {
        this.conditionType = Event_Type.AND;
    }
    
    protected int getCivID() {
        return -1;
    }
    
    protected void setCivID(final int nCivID) {
    }
    
    protected int getCivID2() {
        return -1;
    }
    
    protected void setCivID2(final int nCivID) {
    }
    
    protected int getValue() {
        return -1;
    }
    
    protected void setValue(final int nValue) {
    }
    
    protected List<Integer> getProvinces() {
        return new ArrayList<Integer>();
    }
    
    protected void setProvinces(final List<Integer> nProvinces) {
    }
    
    protected boolean updateCivIDAfterRemove(final int nRemovedCivID) {
        return false;
    }
    
    protected String getText() {
        return "";
    }
    
    protected void setText(final String nText) {
    }
    
    protected boolean outCondition() {
        return false;
    }
    
    protected String getConditionText() {
        return "";
    }
    
    protected void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_CIVEXIST);
    }
}
