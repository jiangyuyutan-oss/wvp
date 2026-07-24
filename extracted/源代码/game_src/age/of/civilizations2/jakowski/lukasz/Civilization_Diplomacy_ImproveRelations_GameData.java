// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Civilization_Diplomacy_ImproveRelations_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iWithCivID;
    protected int iNumOfTurns;
    
    protected Civilization_Diplomacy_ImproveRelations_GameData(final int iWithCivID, final int iNumOfTurns, final int byCivID) {
        this.iWithCivID = 0;
        this.iNumOfTurns = 0;
        this.iWithCivID = iWithCivID;
        this.iNumOfTurns = iNumOfTurns;
        CFG.game.getCiv(iWithCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Relations_Increase(byCivID));
    }
    
    protected final boolean action(final int iCivA) {
        final boolean out = !DiplomacyManager.improveRelation(iCivA, this.iWithCivID) || --this.iNumOfTurns <= 0;
        if (CFG.game.getCiv(iCivA).getDiplomacyPoints() >= 5) {
            CFG.game.getCiv(iCivA).setDiplomacyPoints(CFG.game.getCiv(iCivA).getDiplomacyPoints() - 5);
        }
        return out;
    }
}
