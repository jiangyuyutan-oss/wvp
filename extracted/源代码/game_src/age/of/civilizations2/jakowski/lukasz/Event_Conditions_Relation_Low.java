// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Event_Conditions_Relation_Low extends Event_Conditions
{
    protected int iCivID;
    protected int iCivID2;
    protected int iValue;
    
    Event_Conditions_Relation_Low() {
        this.iCivID = -1;
        this.iCivID2 = -1;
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
    protected int getCivID2() {
        return this.iCivID2;
    }
    
    @Override
    protected void setCivID2(final int nCivID) {
        this.iCivID2 = nCivID;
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
        boolean out = false;
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            out = true;
        }
        else if (nRemovedCivID < this.iCivID) {
            --this.iCivID;
        }
        if (this.iCivID2 == nRemovedCivID) {
            this.iCivID2 = -1;
            out = true;
        }
        else if (nRemovedCivID < this.iCivID2) {
            --this.iCivID2;
        }
        return out;
    }
    
    @Override
    protected boolean outCondition() {
        try {
            return CFG.game.getCivRelation_OfCivB(this.getCivID(), this.getCivID2()) < this.getValue();
        }
        catch (IndexOutOfBoundsException ex) {
            return false;
        }
    }
    
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("Relation") + " < " + this.getValue() + ", " + CFG.game.getCiv(this.getCivID()).getCivName() + " - " + CFG.game.getCiv(this.getCivID2()).getCivName();
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("Relation");
        }
    }
    
    @Override
    protected final void editViewID() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_COND_RELATION_LOW);
    }
}
