// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class WarCiv_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private int iCivID;
    private int iCasualties;
    private int iCivilianDeaths;
    private int iEconomicLosses;
    private int iConqueredProvinces;
    
    protected WarCiv_GameData(final int nCivID) {
        this.iCivID = 0;
        this.iCasualties = 0;
        this.iCivilianDeaths = 0;
        this.iEconomicLosses = 0;
        this.iConqueredProvinces = 0;
        this.iCivID = nCivID;
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final void setCivID(final int iCivID) {
        this.iCivID = iCivID;
    }
    
    protected final int getCasualties() {
        return this.iCasualties;
    }
    
    protected final void addCasualties(final int nCasualties) {
        this.iCasualties += nCasualties;
    }
    
    protected final int getCivilianDeaths() {
        return this.iCivilianDeaths;
    }
    
    protected final void addCivilianDeaths(final int nCivilianDeaths) {
        this.iCivilianDeaths += nCivilianDeaths;
    }
    
    protected final int getEconomicLosses() {
        return this.iEconomicLosses;
    }
    
    protected final void addEconomicLosses(final int nEconomicLosses) {
        this.iEconomicLosses += nEconomicLosses;
    }
    
    protected final int getConqueredProvinces() {
        return this.iConqueredProvinces;
    }
    
    protected final void setConqueredProvinces(final int iConqueredProvinces) {
        this.iConqueredProvinces = iConqueredProvinces;
    }
    
    protected final void addConqueredProvinces() {
        ++this.iConqueredProvinces;
    }
}
