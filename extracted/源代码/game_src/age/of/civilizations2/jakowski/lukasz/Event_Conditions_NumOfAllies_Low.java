// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Event_Conditions_NumOfAllies_Low extends Event_Conditions
{
    protected int iCivID;
    protected int iValue;
    
    Event_Conditions_NumOfAllies_Low() {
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
            if (CFG.game.getCiv(this.getCivID()).getAllianceID() > 0) {
                return CFG.game.getAlliance(CFG.game.getCiv(this.getCivID()).getAllianceID()).getCivilizationsSize() < this.getValue();
            }
            return 0 < this.getValue();
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("NumberOfAllies") + " < " + this.getValue() + ", " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("NumberOfAllies");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_NUMOFALLIES_LOW);
    }
}
