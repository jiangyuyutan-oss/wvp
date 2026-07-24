// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civ_Mission_ChangeTypeOfGoverment implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iToIdeologyID;
    protected int iCost;
    
    protected Civ_Mission_ChangeTypeOfGoverment(final int iToIdeologyID, final int nCivID) {
        this.iToIdeologyID = iToIdeologyID;
        final Ideologies_Manager ideologiesManager = CFG.ideologiesManager;
        this.iCost = Ideologies_Manager.getChangeGovernmentCost(nCivID);
        this.action(nCivID);
    }
    
    protected final boolean action(final int nCivID) {
        if (CFG.game.getCiv(nCivID).getMoney() < this.iCost) {
            if (DiplomacyManager.canTakeMoreLoans(nCivID) && CFG.game.getCiv(nCivID).getMoney() + DiplomacyManager.takeLoan_MaxValue(nCivID) >= this.iCost) {
                DiplomacyManager.takeLoan(nCivID, (int)(this.iCost - CFG.game.getCiv(nCivID).getMoney()), 5);
                if (!CFG.ideologiesManager.canBeAdded(nCivID, this.iToIdeologyID)) {
                    return true;
                }
                if (DiplomacyManager.changeGovernmentType(nCivID, this.iToIdeologyID)) {
                    return true;
                }
            }
            return false;
        }
        if (!CFG.ideologiesManager.canBeAdded(nCivID, this.iToIdeologyID)) {
            return true;
        }
        if (DiplomacyManager.changeGovernmentType(nCivID, this.iToIdeologyID)) {
            return true;
        }
        final Ideologies_Manager ideologiesManager = CFG.ideologiesManager;
        this.iCost = Ideologies_Manager.getChangeGovernmentCost(nCivID);
        return false;
    }
}
