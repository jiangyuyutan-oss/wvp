// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class TimelapseManager
{
    protected Timelapse_GameData timelapseGameData;
    protected Timelapse_Owners_GameData timelapseOwnersGameData;
    protected Timelapse_TurnChanges_GameData timelapseTurnChanges;
    protected Timelapse_Stats_GameData timelapseStatsGD;
    protected static int SOURCE;
    protected static final int[] TIME_REQUIRED_TO_ACTION;
    protected static final int MAX_SPEED = 6;
    protected static int SPEED;
    protected static boolean PAUSE;
    protected static long TIME_PAST;
    protected static long TIME_LAST_UPDATE;
    protected List<Integer> timelineOwners;
    protected List<Boolean> timelineOwners_IsOccupied;
    protected List<Integer> timelineOwners_Capitals;
    protected Timelapse_TurnChanges_GameData timelineOwners_Changes;
    protected int iTimelineTurnID;
    
    TimelapseManager() {
        this.timelapseGameData = new Timelapse_GameData();
        this.timelapseOwnersGameData = new Timelapse_Owners_GameData();
        this.timelapseTurnChanges = new Timelapse_TurnChanges_GameData();
        this.timelapseStatsGD = new Timelapse_Stats_GameData();
        this.timelineOwners = new ArrayList<Integer>();
        this.timelineOwners_IsOccupied = new ArrayList<Boolean>();
        this.timelineOwners_Capitals = new ArrayList<Integer>();
        this.timelineOwners_Changes = new Timelapse_TurnChanges_GameData();
        this.iTimelineTurnID = 0;
    }
    
    protected final void updateTime() {
        try {
            TimelapseManager.TIME_PAST += System.currentTimeMillis() - TimelapseManager.TIME_LAST_UPDATE;
            TimelapseManager.TIME_LAST_UPDATE = System.currentTimeMillis();
            if (this.timePasted()) {
                TimelapseManager.TIME_PAST = 0L;
                this.loadNextTurn();
            }
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
    }
    
    private final boolean timePasted() {
        return TimelapseManager.TIME_PAST > this.getRequiredTime();
    }
    
    protected final int getRequiredTime() {
        return TimelapseManager.TIME_REQUIRED_TO_ACTION[TimelapseManager.SPEED];
    }
    
    protected final float getTimePerc() {
        return Math.min(TimelapseManager.TIME_PAST / (float)this.getRequiredTime(), 1.0f);
    }
    
    protected final void resetTime() {
        TimelapseManager.TIME_PAST = 0L;
        TimelapseManager.TIME_LAST_UPDATE = System.currentTimeMillis();
    }
    
    protected void pauseUnpause() {
        if (!(TimelapseManager.PAUSE = !TimelapseManager.PAUSE)) {
            if (this.iTimelineTurnID >= this.timelineOwners_Changes.lTurnChanges.size() - 1) {
                this.buildTimeline();
                TimelapseManager.PAUSE = false;
                if (CFG.menuManager.getInGame_Timeline()) {
                    CFG.menuManager.getInGame_Timeline_UpdateLanguage();
                }
                else if (CFG.menuManager.getInVictory()) {
                    CFG.menuManager.getInGame_Victory_UpdateLanguage();
                }
            }
            TimelapseManager.TIME_LAST_UPDATE = System.currentTimeMillis();
        }
    }
    
    protected void updateSpeed(final int nDiff) {
        final float tempTimePastPerc = this.getTimePerc();
        TimelapseManager.SPEED += nDiff;
        if (TimelapseManager.SPEED < 1) {
            TimelapseManager.SPEED = 1;
        }
        else if (TimelapseManager.SPEED > 6) {
            TimelapseManager.SPEED = 6;
        }
        TimelapseManager.TIME_PAST = (long)(TimelapseManager.TIME_REQUIRED_TO_ACTION[TimelapseManager.SPEED] * tempTimePastPerc);
    }
    
    protected final void buildTimeline() {
        this.clearTimeline();
        this.iTimelineTurnID = 0;
        this.resetTime();
        TimelapseManager.PAUSE = true;
        if (CFG.FOG_OF_WAR == 2) {
            for (int i = 0; i < this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.size(); ++i) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(i)) {
                    this.timelineOwners.add(this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.get(i));
                }
                else {
                    this.timelineOwners.add(0);
                }
                this.timelineOwners_IsOccupied.add(false);
            }
            for (int i = 0; i < this.timelapseGameData.lCivsCapitals.size(); ++i) {
                final int tempCapital = this.timelapseGameData.lCivsCapitals.get(i).getCapitalID(this.iTimelineTurnID + 1);
                if (tempCapital >= 0 && this.timelineOwners.get(tempCapital) == i + 1 && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i + 1)) {
                    this.timelineOwners_Capitals.add(tempCapital);
                }
                else {
                    this.timelineOwners_Capitals.add(-1);
                }
            }
        }
        else {
            for (int i = 0; i < this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.size(); ++i) {
                this.timelineOwners.add(this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.get(i));
                this.timelineOwners_IsOccupied.add(false);
            }
            for (int i = 0; i < this.timelapseGameData.lCivsCapitals.size(); ++i) {
                final int tempCapital = this.timelapseGameData.lCivsCapitals.get(i).getCapitalID(this.iTimelineTurnID + 1);
                if (tempCapital >= 0 && this.timelineOwners.get(tempCapital) == i + 1) {
                    this.timelineOwners_Capitals.add(tempCapital);
                }
                else {
                    this.timelineOwners_Capitals.add(-1);
                }
            }
        }
        if (SaveManager.saveTag != null) {
            int turnSavesID = 0;
            try {
                FileHandle fileReadData3 = null;
                if (CFG.readLocalFiles()) {
                    fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                else {
                    fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + "Age_of_Civilizations");
                }
                final String tRead = fileReadData3.readString();
                turnSavesID = Integer.parseInt(tRead) + 1;
                for (int j = 0; j < turnSavesID; ++j) {
                    FileHandle fileReadData4 = null;
                    if (CFG.readLocalFiles()) {
                        fileReadData4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + SaveManager.saveTag + "_C" + "_" + j);
                    }
                    else {
                        fileReadData4 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + SaveManager.saveTag + "/" + "TS/" + "TURN/" + SaveManager.saveTag + "_C" + "_" + j);
                    }
                    final Timelapse_TurnChanges_GameData tempChangesData = (Timelapse_TurnChanges_GameData)CFG.deserialize(fileReadData4.readBytes());
                    for (int k = 0; k < tempChangesData.lTurnChanges.size(); ++k) {
                        this.timelineOwners_Changes.lTurnChanges.add(tempChangesData.lTurnChanges.get(k));
                    }
                }
            }
            catch (GdxRuntimeException ex) {
                CFG.exceptionStack(ex);
            }
            catch (ClassNotFoundException e) {
                CFG.exceptionStack(e);
            }
            catch (IOException e2) {
                CFG.exceptionStack(e2);
            }
        }
        for (int l = 0; l < this.timelapseTurnChanges.lTurnChanges.size(); ++l) {
            this.timelineOwners_Changes.lTurnChanges.add(this.timelapseTurnChanges.lTurnChanges.get(l));
        }
    }
    
    protected final void clearTimeline() {
        this.timelineOwners.clear();
        this.timelineOwners_IsOccupied.clear();
        this.timelineOwners_Capitals.clear();
        this.timelineOwners_Changes.lTurnChanges.clear();
    }
    
    protected final void clearTimeline_Statistics() {
        this.timelapseStatsGD.lProvinces.clear();
        this.timelapseStatsGD.lPopulation.clear();
        this.timelapseStatsGD.lRank.clear();
        this.timelapseStatsGD.lTechnologyLevel.clear();
        this.timelapseStatsGD.lPlayers_Income.clear();
        this.timelapseStatsGD.lPlayers_Balance.clear();
        this.timelapseStatsGD.lPlayers_MilitarySpendings.clear();
        this.timelapseStatsGD.lHistory = new ArrayList<List<HistoryLog>>();
    }
    
    protected final void loadNextTurn() {
        if (this.iTimelineTurnID < this.timelineOwners_Changes.lTurnChanges.size() - 1) {
            this.timelineOwners_Capitals.clear();
            if (CFG.FOG_OF_WAR == 2) {
                for (int i = 0; i < this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).size(); ++i) {
                    if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iProvinceID)) {
                        this.timelineOwners.set(this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iProvinceID, this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iToCivID);
                        this.timelineOwners_IsOccupied.set(this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iProvinceID, this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).isOccupied);
                    }
                }
                for (int i = 0; i < this.timelapseGameData.lCivsCapitals.size(); ++i) {
                    final int tempCapital = this.timelapseGameData.lCivsCapitals.get(i).getCapitalID(this.iTimelineTurnID + 1);
                    if (tempCapital >= 0 && this.timelineOwners.get(tempCapital) == i + 1 && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(i + 1)) {
                        this.timelineOwners_Capitals.add(tempCapital);
                    }
                    else {
                        this.timelineOwners_Capitals.add(-1);
                    }
                }
            }
            else {
                for (int i = 0; i < this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).size(); ++i) {
                    this.timelineOwners.set(this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iProvinceID, this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iToCivID);
                    this.timelineOwners_IsOccupied.set(this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).iProvinceID, this.timelineOwners_Changes.lTurnChanges.get(this.iTimelineTurnID).get(i).isOccupied);
                }
                for (int i = 0; i < this.timelapseGameData.lCivsCapitals.size(); ++i) {
                    final int tempCapital = this.timelapseGameData.lCivsCapitals.get(i).getCapitalID(this.iTimelineTurnID + 1);
                    if (tempCapital >= 0 && this.timelineOwners.get(tempCapital) == i + 1) {
                        this.timelineOwners_Capitals.add(tempCapital);
                    }
                    else {
                        this.timelineOwners_Capitals.add(-1);
                    }
                }
            }
            ++this.iTimelineTurnID;
            if (CFG.menuManager.getInGame_Timeline()) {
                CFG.menuManager.getInGame_Timeline_UpdateLanguage();
            }
            else if (CFG.menuManager.getInVictory()) {
                CFG.menuManager.getInGame_Victory_UpdateLanguage();
                CFG.map.getMapCoordinates().centerToCivilizationBox_Timeline(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), true);
            }
        }
        else {
            TimelapseManager.PAUSE = true;
        }
    }
    
    protected final void newGame() {
        this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.clear();
        this.timelapseGameData.lCivsCapitals.clear();
        this.timelapseTurnChanges.lTurnChanges.clear();
        this.clearTimeline();
        this.clearTimeline_Statistics();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getSeaProvince()) {
                this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.add(0);
            }
            else if (CFG.game.getProvince(i).getWasteland() >= 0) {
                this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.add(-1);
            }
            else {
                this.timelapseOwnersGameData.lProvinceOwnersAtBeginning.add(CFG.game.getProvince(i).getCivID());
            }
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            this.timelapseGameData.lCivsCapitals.add(new Timelapse_Capitals(CFG.game.getCiv(i).getCapitalProvinceID(), 1));
        }
        this.timelapseTurnChanges.lTurnChanges.add(new ArrayList<Timelapse_TurnChanges>());
        final List<Integer> tempProvinces = new ArrayList<Integer>();
        final List<Integer> tempPopulation = new ArrayList<Integer>();
        final List<Integer> tempRank = new ArrayList<Integer>();
        final List<Integer> tempTechnology = new ArrayList<Integer>();
        for (int j = 0; j < CFG.game.getCivsSize(); ++j) {
            tempProvinces.add(CFG.game.getCiv(j).getNumOfProvinces());
            tempPopulation.add(CFG.game.getCiv(j).countPopulation() + CFG.game.getCiv(j).getNumOfUnits());
            tempRank.add(CFG.game.getCiv(j).getRankScore());
            tempTechnology.add((int)(CFG.game.getCiv(j).getTechnologyLevel() * 100.0f));
        }
        this.timelapseStatsGD.addProvinces(tempProvinces);
        this.timelapseStatsGD.addPopulation(tempPopulation);
        this.timelapseStatsGD.addRank(tempRank);
        this.timelapseStatsGD.addTechLevel(tempTechnology);
    }
    
    protected final void newTurn() {
        this.timelapseTurnChanges.lTurnChanges.add(new ArrayList<Timelapse_TurnChanges>());
        this.updateTurnStatistics();
    }
    
    protected final void addChange(final int nProvinceID, final int toCivID, final boolean isOccupied) {
        final int iSize = this.timelapseTurnChanges.lTurnChanges.size() - 1;
        for (int i = 0; i < this.timelapseTurnChanges.lTurnChanges.get(iSize).size(); ++i) {
            if (this.timelapseTurnChanges.lTurnChanges.get(iSize).get(i).iProvinceID == nProvinceID) {
                this.timelapseTurnChanges.lTurnChanges.get(iSize).get(i).iToCivID = toCivID;
                this.timelapseTurnChanges.lTurnChanges.get(iSize).get(i).isOccupied = isOccupied;
                return;
            }
        }
        this.timelapseTurnChanges.lTurnChanges.get(iSize).add(new Timelapse_TurnChanges(nProvinceID, toCivID, isOccupied));
    }
    
    protected final void updateTurnStatistics() {
        try {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                this.timelapseGameData.lCivsCapitals.get(i - 1).updateCapital(CFG.game.getCiv(i).getCapitalProvinceID(), Game_Calendar.TURN_ID);
            }
        }
        catch (IndexOutOfBoundsException ex) {
            for (int j = this.timelapseGameData.lCivsCapitals.size() + 1; j < CFG.game.getCivsSize(); ++j) {
                this.timelapseGameData.lCivsCapitals.add(new Timelapse_Capitals(CFG.game.getCiv(j).getCapitalProvinceID(), Game_Calendar.TURN_ID));
            }
        }
        final List<Integer> tempProvinces = new ArrayList<Integer>();
        final List<Integer> tempPopulation = new ArrayList<Integer>();
        final List<Integer> tempRank = new ArrayList<Integer>();
        final List<Integer> tempTechnology = new ArrayList<Integer>();
        for (int k = 0; k < CFG.game.getCivsSize(); ++k) {
            tempProvinces.add(CFG.game.getCiv(k).getNumOfProvinces());
            tempPopulation.add(CFG.game.getCiv(k).countPopulation() + CFG.game.getCiv(k).getNumOfUnits());
            tempRank.add(CFG.game.getCiv(k).getRankScore());
            tempTechnology.add((int)(CFG.game.getCiv(k).getTechnologyLevel() * 100.0f));
        }
        this.timelapseStatsGD.addProvinces(tempProvinces);
        this.timelapseStatsGD.addPopulation(tempPopulation);
        this.timelapseStatsGD.addRank(tempRank);
        this.timelapseStatsGD.addTechLevel(tempTechnology);
        final List<Integer> tempIncome = new ArrayList<Integer>();
        final List<Integer> tempBalance = new ArrayList<Integer>();
        final List<Integer> tempMilitarySpendings = new ArrayList<Integer>();
        for (int l = 0; l < CFG.game.getPlayersSize(); ++l) {
            tempIncome.add(CFG.game.getCiv(CFG.game.getPlayer(l).getCivID()).iIncomeTaxation + CFG.game.getCiv(CFG.game.getPlayer(l).getCivID()).iIncomeProduction);
            tempMilitarySpendings.add((int)CFG.game_NextTurnUpdate.getMilitaryUpkeep_Total(CFG.game.getPlayer(l).getCivID()));
            tempBalance.add((int)CFG.game_NextTurnUpdate.getIncome(CFG.game.getPlayer(l).getCivID()) - (int)CFG.game_NextTurnUpdate.getExpenses(CFG.game.getPlayer(l).getCivID()));
        }
        this.timelapseStatsGD.lPlayers_Income.add(tempIncome);
        this.timelapseStatsGD.lPlayers_Balance.add(tempBalance);
        this.timelapseStatsGD.lPlayers_MilitarySpendings.add(tempMilitarySpendings);
        if (this.timelapseStatsGD.lPlayers_Income.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_PLAYER_DATA) {
            this.timelapseStatsGD.lPlayers_Income.remove(0);
        }
        if (this.timelapseStatsGD.lPlayers_Balance.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_PLAYER_DATA) {
            this.timelapseStatsGD.lPlayers_Balance.remove(0);
        }
        if (this.timelapseStatsGD.lPlayers_MilitarySpendings.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_PLAYER_DATA) {
            this.timelapseStatsGD.lPlayers_MilitarySpendings.remove(0);
        }
    }
    
    protected final int getNumOfProvinces(final int nCivID) {
        int out = 0;
        try {
            for (int i = this.timelineOwners.size() - 1; i >= 0; --i) {
                if (this.timelineOwners.get(i) == nCivID) {
                    ++out;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
        return out;
    }
    
    protected final int getPlayerIncome(final int iPlayerID, final int iTurnID) {
        try {
            return this.timelapseStatsGD.lPlayers_Income.get(iTurnID).get(iPlayerID);
        }
        catch (IndexOutOfBoundsException ex) {
            try {
                if (iTurnID >= this.timelapseStatsGD.lPlayers_Income.size()) {
                    return this.timelapseStatsGD.lPlayers_Income.get(this.timelapseStatsGD.lPlayers_Income.size() - 1).get(iPlayerID);
                }
            }
            catch (IndexOutOfBoundsException ex2) {}
            return 0;
        }
    }
    
    static {
        TimelapseManager.SOURCE = 0;
        TIME_REQUIRED_TO_ACTION = new int[] { 1, 2000, 1500, 1000, 750, 500, 250 };
        TimelapseManager.SPEED = 1;
        TimelapseManager.PAUSE = true;
        TimelapseManager.TIME_PAST = 0L;
        TimelapseManager.TIME_LAST_UPDATE = 0L;
    }
}
