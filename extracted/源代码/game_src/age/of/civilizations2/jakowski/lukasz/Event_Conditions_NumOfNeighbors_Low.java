// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

public class Event_Conditions_NumOfNeighbors_Low extends Event_Conditions
{
    protected int iCivID;
    protected int iValue;
    
    public Event_Conditions_NumOfNeighbors_Low() {
        this.iCivID = -1;
        this.iValue = 0;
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
        return this.iValue;
    }
    
    @Override
    protected void setValue(final int nValue) {
        this.iValue = nValue;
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
        try {
            final List<Integer> lNeigh = new ArrayList<Integer>();
            for (int i = 0; i < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++i) {
                for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getNeighboringProvincesSize(); ++j) {
                    if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() > 0 && CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() != this.getCivID()) {
                        boolean tAdd = true;
                        for (int k = 0; k < lNeigh.size(); ++k) {
                            if (lNeigh.get(k) == CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getNeighboringProvinces(j)).getCivID()) {
                                tAdd = false;
                                break;
                            }
                        }
                        if (tAdd) {
                            lNeigh.add(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getNeighboringProvinces(j)).getCivID());
                        }
                    }
                }
            }
            return lNeigh.size() < this.getValue();
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("NumberOfNeighbors") + " < " + this.getValue() + ", " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("NumberOfNeighbors");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_NUMOFNEIGHBORS_LOW);
    }
}
