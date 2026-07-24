// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Statistics_Civ_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String sTag;
    private int iGamesWon;
    private int iConqueredProvinces;
    private int iTurns;
    private int iRecruitedArmy;
    private int iLargestArmy;
    private int iLargestPopulation;
    private int iBiggestEconomy;
    private int iBuiltForts;
    private int iBuiltTowers;
    private int iBuiltPorts;
    private int iBuiltLibraries;
    private int iBuiltSupplies;
    private int iBuiltArmories;
    private int iBuiltFarms;
    private int iBuiltWorkshops;
    
    protected Statistics_Civ_GameData(final String nTag) {
        this.sTag = "";
        this.iGamesWon = 0;
        this.iConqueredProvinces = 0;
        this.iTurns = 0;
        this.iRecruitedArmy = 0;
        this.iLargestArmy = 0;
        this.iLargestPopulation = 0;
        this.iBiggestEconomy = 0;
        this.iBuiltForts = 0;
        this.iBuiltTowers = 0;
        this.iBuiltPorts = 0;
        this.iBuiltLibraries = 0;
        this.iBuiltSupplies = 0;
        this.iBuiltArmories = 0;
        this.iBuiltFarms = 0;
        this.iBuiltWorkshops = 0;
        this.sTag = nTag;
    }
    
    protected final int getConqueredProvinces() {
        return this.iConqueredProvinces;
    }
    
    protected final void setConqueredProvinces(final int iConqueredProvinces) {
        this.iConqueredProvinces = iConqueredProvinces;
    }
    
    protected final int getTurns() {
        return this.iTurns;
    }
    
    protected final void setTurns(final int iTurns) {
        this.iTurns = iTurns;
    }
    
    protected final int getRecruitedArmy() {
        return this.iRecruitedArmy;
    }
    
    protected final void setRecruitedArmy(final int iRecruitedArmy) {
        this.iRecruitedArmy = iRecruitedArmy;
    }
    
    protected final int getGamesWon() {
        return this.iGamesWon;
    }
    
    protected final void setGamesWon(final int iGamesWon) {
        this.iGamesWon = iGamesWon;
    }
    
    protected final int getBiggestEconomy() {
        return this.iBiggestEconomy;
    }
    
    protected final void setBiggestEconomy(final int iBiggestEconomy) {
        this.iBiggestEconomy = iBiggestEconomy;
    }
    
    protected final int getLargestPopulation() {
        return this.iLargestPopulation;
    }
    
    protected final void setLargestPopulation(final int iLargestPopulation) {
        this.iLargestPopulation = iLargestPopulation;
    }
    
    protected final int getLargestArmy() {
        return this.iLargestArmy;
    }
    
    protected final void setLargestArmy(final int iLargestArmy) {
        this.iLargestArmy = iLargestArmy;
    }
    
    protected final int getiBuiltArmories() {
        return this.iBuiltArmories;
    }
    
    protected final void setiBuiltArmories(final int iBuiltArmories) {
        this.iBuiltArmories = iBuiltArmories;
    }
    
    protected final int getiBuiltFarms() {
        return this.iBuiltFarms;
    }
    
    protected final void setiBuiltFarms(final int iBuiltFarms) {
        this.iBuiltFarms = iBuiltFarms;
    }
    
    protected final int getiBuiltWorkshops() {
        return this.iBuiltWorkshops;
    }
    
    protected final void setiBuiltWorkshops(final int iBuiltWorkshops) {
        this.iBuiltWorkshops = iBuiltWorkshops;
    }
    
    protected final int getiBuiltSupplies() {
        return this.iBuiltSupplies;
    }
    
    protected final void setiBuiltSupplies(final int iBuiltSupplies) {
        this.iBuiltSupplies = iBuiltSupplies;
    }
    
    protected final int getiBuiltPorts() {
        return this.iBuiltPorts;
    }
    
    protected final void setiBuiltPorts(final int iBuiltPorts) {
        this.iBuiltPorts = iBuiltPorts;
    }
    
    protected final int getiBuiltTowers() {
        return this.iBuiltTowers;
    }
    
    protected final void setiBuiltTowers(final int iBuiltTowers) {
        this.iBuiltTowers = iBuiltTowers;
    }
    
    protected final int getiBuiltForts() {
        return this.iBuiltForts;
    }
    
    protected final void setiBuiltForts(final int iBuiltForts) {
        this.iBuiltForts = iBuiltForts;
    }
    
    protected final int getiBuiltLibraries() {
        return this.iBuiltLibraries;
    }
    
    protected final void setiBuiltLibraries(final int iBuiltLibraries) {
        this.iBuiltLibraries = iBuiltLibraries;
    }
}
