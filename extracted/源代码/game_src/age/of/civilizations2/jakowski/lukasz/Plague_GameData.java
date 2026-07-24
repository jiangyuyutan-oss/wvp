// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Plague_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private int iPlagueID_InGame;
    protected List<Integer> lProvinces;
    protected int iProvincesSize;
    protected List<Integer> lProvinces_Active;
    protected float fDeathRate;
    protected int iDurationTurnsLeft;
    private int iDeaths;
    protected int iDurationTurnsLeft_BEGINNING;
    protected float fR;
    protected float fG;
    protected float fB;
    protected float EXPANSION_MODIFIER;
    protected float EXPANSION_SCORE;
    
    protected Plague_GameData(final int outbreakProvince, final String sName, final float fR, final float fG, final float fB, final int nPlagueID_InGame, final float fDeathRate, final int iDurationTurnsLeft, final float EXPANSION_MODIFIER) {
        this.iPlagueID_InGame = 0;
        this.lProvinces = new ArrayList<Integer>();
        this.iProvincesSize = 0;
        this.lProvinces_Active = new ArrayList<Integer>();
        this.fDeathRate = 0.0f;
        this.iDurationTurnsLeft = 0;
        this.iDeaths = 0;
        this.iDurationTurnsLeft_BEGINNING = 0;
        this.sName = sName;
        this.iPlagueID_InGame = nPlagueID_InGame;
        this.fR = fR;
        this.fG = fG;
        this.fB = fB;
        this.fDeathRate = fDeathRate;
        this.iDurationTurnsLeft = iDurationTurnsLeft;
        this.iDurationTurnsLeft_BEGINNING = iDurationTurnsLeft;
        this.EXPANSION_MODIFIER = EXPANSION_MODIFIER;
        this.addProvince(outbreakProvince);
    }
    
    protected final void runDisease() {
        for (int i = this.lProvinces_Active.size() - 1; i >= 0; --i) {
            if (CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague != null && CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague.iPlagueID_InGame == this.getPlagueID_InGame()) {
                int nPopBefore = CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getPopulation();
                final int nDeaths = (int)Math.ceil(nPopBefore * (this.fDeathRate * (1.0f + CFG.game.getGameScenarios().getScenario_DiseasesDeathRate_Modifier()) * (0.225f + 0.325f * this.getDurationPercLEFT() + 0.55f * CFG.oR.nextInt(100) / 100.0f)));
                for (int k = CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getNationalitiesSize() - 1; k >= 0; --k) {
                    CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getCivID(k), (int)(CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getPopulationID(k) - Math.floor(nDeaths * (CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getPopulationID(k) / (float)nPopBefore))));
                }
                nPopBefore -= CFG.game.getProvince(this.lProvinces_Active.get(i)).getPopulationData().getPopulation();
                final PlagueProvince_GameData provincePlague = CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague;
                provincePlague.iDeaths += nPopBefore;
                final Save_Provinces_GameData saveProvinceData = CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData;
                saveProvinceData.iPlaguesDeaths += nPopBefore;
                this.iDeaths += nPopBefore;
                final PlagueProvince_GameData provincePlague2 = CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague;
                provincePlague2.iDurationTurnsLeft -= 0.875f - 0.065f * CFG.game.getProvince(this.lProvinces_Active.get(i)).getGrowthRate_Population_WithFarm() + CFG.oR.nextInt(825) / 1000.0f;
                if (CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague.iDurationTurnsLeft <= 0.0f) {
                    CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.iLastPlagueTurnID = Game_Calendar.TURN_ID;
                    CFG.game.getProvince(this.lProvinces_Active.get(i)).saveProvinceData.provincePlague = null;
                    this.lProvinces_Active.remove(i);
                }
            }
        }
        this.fDeathRate = this.fDeathRate * (1.0f + CFG.game.getGameScenarios().getScenario_DiseasesDeathRate_Modifier()) * (0.965f - CFG.oR.nextInt(875) / 10000.0f);
    }
    
    protected final void spreadDisease() {
        if (this.iDurationTurnsLeft > 0 && this.lProvinces_Active.size() > 0) {
            if (this.lProvinces.size() / (float)CFG.game.getProvincesSize() > 0.35f) {
                return;
            }
            this.EXPANSION_SCORE += this.lProvinces_Active.size() * 0.425f * this.EXPANSION_MODIFIER * (0.1f + 0.9f * this.getDurationPercLEFT());
            this.EXPANSION_MODIFIER *= 0.925f - CFG.oR.nextInt(17850) / 100000.0f;
            if (this.EXPANSION_SCORE >= 1.0f) {
                final int nRand = CFG.oR.nextInt((int)this.EXPANSION_SCORE);
                if (nRand > 0) {
                    this.EXPANSION_SCORE -= nRand;
                    this.spreadDisease(nRand);
                }
            }
        }
    }
    
    protected final void spreadDisease(int nNumOfProvinces) {
        try {
            nNumOfProvinces = (int)Math.min((float)nNumOfProvinces, Math.max(CFG.game.getProvincesSize() * 0.01425f, 16.0f));
            final List<Integer> tPossibleSpreadProvinces = new ArrayList<Integer>();
            final List<Integer> tPossibleSpreadProvinces_Scores = new ArrayList<Integer>();
            for (int i = 0; i < this.lProvinces_Active.size(); ++i) {
                if (CFG.game.getProvince(this.lProvinces_Active.get(i)).getSeaProvince()) {
                    for (int k = 0; k < CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvincesSize(); ++k) {
                        if (CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k)).saveProvinceData.provincePlague == null && Game_Calendar.TURN_ID - CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k)).saveProvinceData.iLastPlagueTurnID > 38) {
                            tPossibleSpreadProvinces.add(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k));
                        }
                    }
                }
                else {
                    for (int k = 0; k < CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvincesSize(); ++k) {
                        if (CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k)).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k)).saveProvinceData.provincePlague == null && Game_Calendar.TURN_ID - CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k)).saveProvinceData.iLastPlagueTurnID > 38) {
                            tPossibleSpreadProvinces.add(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvinces(k));
                        }
                    }
                    if (CFG.game.getProvince(this.lProvinces_Active.get(i)).getLevelOfPort() > 0 || CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringProvincesSize() < 2) {
                        for (int k = 0; k < CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringSeaProvincesSize(); ++k) {
                            if (CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringSeaProvinces(k)).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringSeaProvinces(k)).saveProvinceData.provincePlague == null && Game_Calendar.TURN_ID - CFG.game.getProvince(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringSeaProvinces(k)).saveProvinceData.iLastPlagueTurnID > 38) {
                                tPossibleSpreadProvinces.add(CFG.game.getProvince(this.lProvinces_Active.get(i)).getNeighboringSeaProvinces(k));
                            }
                        }
                    }
                }
            }
            if (tPossibleSpreadProvinces.size() > 0) {
                int tTotalScore = 0;
                for (int j = tPossibleSpreadProvinces.size() - 1; j >= 0; --j) {
                    final int tempScore = this.getSpreadScore(tPossibleSpreadProvinces.get(j)) * 3 + 1;
                    tPossibleSpreadProvinces_Scores.add(tempScore);
                    tTotalScore += tempScore;
                }
                if (tTotalScore > 0) {
                    while (tPossibleSpreadProvinces_Scores.size() > 0 && nNumOfProvinces > 0) {
                        final int tRandScore = CFG.oR.nextInt(tTotalScore);
                        int l = 0;
                        int tCurrentScore = 0;
                        while (l < tPossibleSpreadProvinces_Scores.size()) {
                            tCurrentScore += tPossibleSpreadProvinces_Scores.get(l);
                            if (tCurrentScore > tRandScore) {
                                this.addProvince(tPossibleSpreadProvinces.get(l));
                                tTotalScore -= tPossibleSpreadProvinces_Scores.get(l);
                                tPossibleSpreadProvinces_Scores.remove(l);
                                tPossibleSpreadProvinces.remove(l);
                                --nNumOfProvinces;
                                break;
                            }
                            ++l;
                        }
                    }
                    if (nNumOfProvinces > 0) {
                        this.spreadDisease(nNumOfProvinces);
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        catch (IllegalArgumentException ex2) {
            CFG.exceptionStack(ex2);
        }
    }
    
    protected final int getSpreadScore(final int nProvinceID) {
        int tempScore = 0;
        for (int k = 0; k < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++k) {
            if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(k)).saveProvinceData.provincePlague == null) {
                tempScore += (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(k)).getSeaProvince() ? 1 : 2);
            }
        }
        for (int k = 0; k < CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++k) {
            if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringSeaProvinces(k)).saveProvinceData.provincePlague == null) {
                tempScore += (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringSeaProvinces(k)).getSeaProvince() ? 1 : 2);
            }
        }
        return tempScore;
    }
    
    protected final void addProvince(final int nProvinceID) {
        for (int i = 0; i < this.iProvincesSize; ++i) {
            if (this.lProvinces.get(i) == nProvinceID) {
                return;
            }
        }
        CFG.game.getProvince(nProvinceID).saveProvinceData.iLastPlagueTurnID = Game_Calendar.TURN_ID;
        if (CFG.game.getProvince(nProvinceID).saveProvinceData.provincePlague != null) {
            return;
        }
        CFG.game.getProvince(nProvinceID).saveProvinceData.provincePlague = new PlagueProvince_GameData(this.iPlagueID_InGame, Game_Calendar.TURN_ID, this.iDurationTurnsLeft * (0.625f + CFG.oR.nextInt(6000) / 10000.0f), 0);
        if (CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getControlledByPlayer()) {
            CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Disease(CFG.game.getProvince(nProvinceID).getCivID(), nProvinceID));
        }
        final Save_Provinces_GameData saveProvinceData = CFG.game.getProvince(nProvinceID).saveProvinceData;
        ++saveProvinceData.iNumOfPlaguesTotal;
        this.lProvinces.add(nProvinceID);
        this.lProvinces_Active.add(nProvinceID);
        this.iProvincesSize = this.lProvinces.size();
    }
    
    protected final String getPlagueName() {
        try {
            return this.sName;
        }
        catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get("Plague");
        }
    }
    
    protected final void setPlagueID_InGame(final int iPlagueID_InGame) {
        this.iPlagueID_InGame = iPlagueID_InGame;
    }
    
    protected final int getPlagueID_InGame() {
        return this.iPlagueID_InGame;
    }
    
    protected final float getDurationPercLEFT() {
        return this.iDurationTurnsLeft / (float)this.iDurationTurnsLeft_BEGINNING;
    }
    
    protected final float getDurationPercLEFT(final int nNumOfTurns) {
        return nNumOfTurns / (float)this.iDurationTurnsLeft_BEGINNING;
    }
    
    protected final int getOutbreakProvinceID() {
        try {
            return this.lProvinces.get(0);
        }
        catch (IndexOutOfBoundsException ex) {
            return -1;
        }
    }
    
    protected final int getDeaths() {
        return this.iDeaths;
    }
    
    protected final int getNumOfProvinces_Total() {
        return this.lProvinces.size();
    }
    
    protected final int getNumOfProvinces_Active() {
        return this.lProvinces_Active.size();
    }
}
