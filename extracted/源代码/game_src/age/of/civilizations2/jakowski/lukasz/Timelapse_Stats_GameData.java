// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Timelapse_Stats_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<List<Integer>> lProvinces;
    protected List<List<Integer>> lPopulation;
    protected List<List<Integer>> lRank;
    protected List<List<Integer>> lTechnologyLevel;
    protected List<List<Integer>> lPlayers_Income;
    protected List<List<Integer>> lPlayers_MilitarySpendings;
    protected List<List<Integer>> lPlayers_Balance;
    protected List<List<HistoryLog>> lHistory;
    
    Timelapse_Stats_GameData() {
        this.lProvinces = new ArrayList<List<Integer>>();
        this.lPopulation = new ArrayList<List<Integer>>();
        this.lRank = new ArrayList<List<Integer>>();
        this.lTechnologyLevel = new ArrayList<List<Integer>>();
        this.lPlayers_Income = new ArrayList<List<Integer>>();
        this.lPlayers_MilitarySpendings = new ArrayList<List<Integer>>();
        this.lPlayers_Balance = new ArrayList<List<Integer>>();
        this.lHistory = new ArrayList<List<HistoryLog>>();
    }
    
    protected final void addProvinces(final List<Integer> tData) {
        this.lProvinces.add(tData);
        if (CFG.settingsManager.GRAPH_DATA_LIMIT_PROVINCES > 0 && this.lProvinces.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_PROVINCES) {
            this.lProvinces.remove(0);
        }
    }
    
    protected final void addPopulation(final List<Integer> tData) {
        this.lPopulation.add(tData);
        if (CFG.settingsManager.GRAPH_DATA_LIMIT_POPULATION > 0 && this.lPopulation.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_POPULATION) {
            this.lPopulation.remove(0);
        }
    }
    
    protected final void addRank(final List<Integer> tData) {
        this.lRank.add(tData);
        if (CFG.settingsManager.GRAPH_DATA_LIMIT_RANK > 0 && this.lRank.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_RANK) {
            this.lRank.remove(0);
        }
    }
    
    protected final void addTechLevel(final List<Integer> tData) {
        this.lTechnologyLevel.add(tData);
        if (CFG.settingsManager.GRAPH_DATA_LIMIT_TECH_LEVEL > 0 && this.lTechnologyLevel.size() > CFG.settingsManager.GRAPH_DATA_LIMIT_TECH_LEVEL) {
            this.lTechnologyLevel.remove(0);
        }
    }
}
