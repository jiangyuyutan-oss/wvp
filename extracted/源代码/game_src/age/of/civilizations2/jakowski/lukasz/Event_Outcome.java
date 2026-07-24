// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Event_Outcome implements Serializable
{
    private static final long serialVersionUID = 0L;
    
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
    
    protected String getText() {
        return "";
    }
    
    protected void setText(final String nText) {
    }
    
    protected boolean updateCivIDAfterRemove(final int nRemovedCivID) {
        return false;
    }
    
    protected void outcomeAction() {
    }
    
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        final List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<MenuElement_Hover_v2_Element2>();
        return tElements;
    }
    
    protected String getConditionText() {
        return "";
    }
    
    protected void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_OUT_CHANGE_OWNER);
    }
}
