// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Event_Conditions_IsPartOfHRE extends Event_Conditions
{
    protected int iCivID;
    
    Event_Conditions_IsPartOfHRE() {
        this.iCivID = -1;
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
            return CFG.game.getCiv(this.getCivID()).getIsPartOfHolyRomanEmpire();
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("IsPartOfHRE") + ": " + CFG.game.getCiv(this.getCivID()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("IsPartOfHRE");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_ISPARTOFHRE);
    }
}
