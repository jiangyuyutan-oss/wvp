// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Save_Provinces_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected List<Province_Army> lArmies;
    protected int iCivsSize;
    protected int iTrueOwnerOfProvince;
    protected boolean isCapital;
    protected boolean isPartOfHolyRomaEmpire;
    protected PlagueProvince_GameData provincePlague;
    protected int iNumOfPlaguesTotal;
    protected int iPlaguesDeaths;
    protected int iLastPlagueTurnID;
    protected int iNumOfTurnsWithBalanceOnMinus;
    protected int iNewColonyBonus;
    protected List<Province_SupportRebels> lSupportRebels;
    protected int iSupportRebelsSize;
    protected int iReactor;
    protected int iBunker;
    protected int turnChange_Population;
    protected int turnChange_Economy;
    protected float turnChange_Development;
    protected float turnChange_Happiness;
    protected float turnChange_Stability;
    protected float turnChange_RevRisk;
    protected int iNumOfRevolutions;
    protected Province_Population oPopulation;
    protected int iEconomy;
    protected float fDevelopmentLevel;
    protected float fHappiness;
    protected float fRevolutionaryRisk;
    protected Province_Core oProvinceCore;
    protected int isNotSuppliedForXTurns;
    protected int iDefensivePosition;
    protected int iWatchTower;
    protected int iFort;
    protected int iPort;
    protected int iFarm;
    protected int iLibrary;
    protected int iArmoury;
    protected int iWorkshop;
    protected int iSupply;
    protected byte wasConquered;
    protected byte wasAttacked;
    protected byte neighbooringProvinceOfCivWasLost;
    protected int wastelandLevel;
    
    Save_Provinces_GameData() {
        this.lArmies = new ArrayList<Province_Army>();
        this.iTrueOwnerOfProvince = 0;
        this.isCapital = false;
        this.isPartOfHolyRomaEmpire = false;
        this.provincePlague = null;
        this.iNumOfPlaguesTotal = 0;
        this.iPlaguesDeaths = 0;
        this.iLastPlagueTurnID = 0;
        this.iNumOfTurnsWithBalanceOnMinus = 0;
        this.iNewColonyBonus = 0;
        this.lSupportRebels = new ArrayList<Province_SupportRebels>();
        this.iSupportRebelsSize = 0;
        this.turnChange_Population = 0;
        this.turnChange_Economy = 0;
        this.turnChange_Development = 0.0f;
        this.turnChange_Happiness = 0.0f;
        this.turnChange_Stability = 0.0f;
        this.turnChange_RevRisk = 0.0f;
        this.iNumOfRevolutions = 0;
        this.fHappiness = 0.85f;
        this.fRevolutionaryRisk = 0.0f;
        this.oProvinceCore = null;
        this.isNotSuppliedForXTurns = -1;
        this.iDefensivePosition = 0;
        this.wasConquered = 0;
        this.wasAttacked = 0;
        this.neighbooringProvinceOfCivWasLost = 0;
        this.wastelandLevel = -1;
    }
    
    protected final void resetData() {
        this.iLastPlagueTurnID = -19;
        this.iPlaguesDeaths = 0;
        this.iNumOfPlaguesTotal = 0;
        this.provincePlague = null;
        this.turnChange_Population = 0;
        this.turnChange_Economy = 0;
        this.turnChange_Development = 0.0f;
        this.turnChange_Happiness = 0.0f;
        this.turnChange_Stability = 0.0f;
        this.turnChange_RevRisk = 0.0f;
        this.iNewColonyBonus = 0;
        this.iNumOfTurnsWithBalanceOnMinus = 0;
        this.iNumOfRevolutions = 0;
        this.lSupportRebels = new ArrayList<Province_SupportRebels>();
        this.iSupportRebelsSize = 0;
    }
}
