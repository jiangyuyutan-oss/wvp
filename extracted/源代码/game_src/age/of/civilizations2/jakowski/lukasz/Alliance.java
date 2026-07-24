// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Alliance implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sAllianceName;
    private Color_GameData allianceColor;
    private List<Integer> lCivilizations;
    private int iCivilizationsSize;
    private int iFormationTurnID;
    
    protected Alliance(final String sAllianceName) {
        this.iFormationTurnID = 1;
        this.sAllianceName = sAllianceName;
        this.lCivilizations = new ArrayList<Integer>();
        this.iCivilizationsSize = 0;
        this.allianceColor = CFG.getRandomColorGameData();
    }
    
    protected final void addCivilization(final int nCivID) {
        for (int i = 0; i < this.iCivilizationsSize; ++i) {
            if (this.lCivilizations.get(i) == nCivID) {
                return;
            }
        }
        this.lCivilizations.add(nCivID);
        this.iCivilizationsSize = this.lCivilizations.size();
        for (int i = 0; i < this.iCivilizationsSize - 1; ++i) {
            CFG.game.setCivRelation_OfCivB(this.lCivilizations.get(i), nCivID, Math.min(CFG.game.getCivRelation_OfCivB(this.lCivilizations.get(i), nCivID), 65.0f));
            CFG.game.setCivRelation_OfCivB(nCivID, this.lCivilizations.get(i), Math.min(CFG.game.getCivRelation_OfCivB(nCivID, this.lCivilizations.get(i)), 65.0f));
        }
        if (CFG.isDesktop() && (CFG.menuManager.getInGameView() || CFG.menuManager.getInNextPlayerTurn()) && CFG.game.getCiv(nCivID).getControlledByPlayer() && AoCGame.steamGame != null) {
            AoCGame.steamGame.uploadAlliance();
        }
    }
    
    protected final void removeCivilization(final int nCivID) {
        for (int i = 0; i < this.iCivilizationsSize; ++i) {
            if (this.lCivilizations.get(i) == nCivID) {
                this.lCivilizations.remove(i);
                this.iCivilizationsSize = this.lCivilizations.size();
                for (int a = 0; a < this.iCivilizationsSize; ++a) {
                    if (CFG.game.getCivRelation_OfCivB(this.lCivilizations.get(a), nCivID) > 0.0f || CFG.game.getCivRelation_OfCivB(nCivID, this.lCivilizations.get(a)) > 0.0f) {
                        CFG.game.setCivRelation_OfCivB(this.lCivilizations.get(a), nCivID, 0.0f);
                        CFG.game.setCivRelation_OfCivB(nCivID, this.lCivilizations.get(a), 0.0f);
                    }
                }
                return;
            }
        }
    }
    
    protected final void updateCivilizationID(final int i, final int nNewCivID) {
        try {
            this.lCivilizations.set(i, nNewCivID);
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final void moveUp(final int iID) {
        if (iID == 0) {
            return;
        }
        final int tempCivID = this.lCivilizations.get(iID - 1);
        this.lCivilizations.set(iID - 1, this.lCivilizations.get(iID));
        this.lCivilizations.set(iID, tempCivID);
    }
    
    protected final void moveDown(final int iID) {
        final int tempCivID = this.lCivilizations.get(iID + 1);
        this.lCivilizations.set(iID + 1, this.lCivilizations.get(iID));
        this.lCivilizations.set(iID, tempCivID);
    }
    
    protected final void updateCivsIDs_AfterRemoveCiv(final int nRemovedCivID) {
        for (int i = 0; i < this.getCivilizationsSize(); ++i) {
            if (this.getCivilization(i) > nRemovedCivID) {
                this.lCivilizations.set(i, this.lCivilizations.get(i) - 1);
            }
        }
    }
    
    protected final String getAllianceName() {
        return this.sAllianceName;
    }
    
    protected final void setAllianceName(final String sAllianceName) {
        this.sAllianceName = sAllianceName;
    }
    
    protected final int getCivilization(final int iID) {
        return this.lCivilizations.get(iID);
    }
    
    protected final int getCivilizationsSize() {
        return this.iCivilizationsSize;
    }
    
    protected final Color_GameData getColorOfAlliance() {
        return this.allianceColor;
    }
    
    protected final void setColorOfAlliance(final Color_GameData allianceColor) {
        this.allianceColor = allianceColor;
    }
    
    protected final int getFormationTurnID() {
        return this.iFormationTurnID;
    }
    
    protected final void setFormationTurnID(final int iFormationTurnID) {
        this.iFormationTurnID = iFormationTurnID;
    }
    
    protected final int countProvinces() {
        int out = 0;
        for (int i = 0; i < this.getCivilizationsSize(); ++i) {
            out += CFG.game.getCiv(this.getCivilization(i)).getNumOfProvinces();
        }
        return out;
    }
    
    protected final int countPopulation() {
        int out = 0;
        for (int i = 0; i < this.getCivilizationsSize(); ++i) {
            out += CFG.game.getCiv(this.getCivilization(i)).countPopulation();
        }
        return out;
    }
    
    protected final int countEconomy() {
        int out = 0;
        for (int i = 0; i < this.getCivilizationsSize(); ++i) {
            out += CFG.game.getCiv(this.getCivilization(i)).countEconomy();
        }
        return out;
    }
}
