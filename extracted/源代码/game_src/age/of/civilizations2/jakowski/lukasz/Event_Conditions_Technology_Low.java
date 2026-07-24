// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Event_Conditions_Technology_Low extends Event_Conditions
{
    protected int iCivID;
    protected int iValue;
    
    Event_Conditions_Technology_Low() {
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
            return CFG.game.getCiv(this.getCivID()).getTechnologyLevel() < this.getValue() / 100.0f;
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("TechnologyLevel") + " < " + this.getValue() / 100.0f + ", " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("TechnologyLevel");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_TECHNOLOGY_LOW);
    }
}
