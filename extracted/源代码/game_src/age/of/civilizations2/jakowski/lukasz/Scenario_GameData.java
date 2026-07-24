// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Scenario_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private List<String> lCivsTags;
    private List<Integer> lCivsCapitals;
    private List<Float> lTechnologyLevels;
    private List<List<Scenario_GameData_Technology>> lTechnologyByContinents;
    private List<Integer> lHappiness;
    private List<Integer> lStartingMoney;
    private int iStartingArmyInCapitals;
    private int iNeutralArmy;
    private int iStartingPopulation;
    private int iStartingEconomy;
    private int iStartingMoney;
    private float iPopulationGrowthRate_Modifier;
    private float iEconomyGrowthRate_Modifier;
    private float iDiseasesDeathRate_Modifier;
    private boolean COLONIZATION;
    protected boolean ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
    protected float COLONIZATION_TECH_LEVEL;
    private String ACTIVE_PALLET_OF_COLORS_TAG;
    protected boolean isPartOfCampaign;
    protected List<Integer> lCampaingCivsIDs;
    
    Scenario_GameData() {
        this.iStartingArmyInCapitals = 500;
        this.iNeutralArmy = 500;
        this.iStartingPopulation = 500;
        this.iStartingEconomy = 500;
        this.iStartingMoney = 500;
        this.iPopulationGrowthRate_Modifier = 0.0f;
        this.iEconomyGrowthRate_Modifier = 0.0f;
        this.iDiseasesDeathRate_Modifier = 0.0f;
        this.COLONIZATION = true;
        this.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = false;
        this.COLONIZATION_TECH_LEVEL = 0.8f;
        this.ACTIVE_PALLET_OF_COLORS_TAG = null;
        this.isPartOfCampaign = false;
        this.lCampaingCivsIDs = new ArrayList<Integer>();
    }
    
    protected final void buildData() {
        this.lCivsTags = new ArrayList<String>();
        this.lCivsCapitals = new ArrayList<Integer>();
        this.lTechnologyLevels = new ArrayList<Float>();
        this.lStartingMoney = new ArrayList<Integer>();
        this.lHappiness = new ArrayList<Integer>();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            this.lCivsTags.add(CFG.game.getCiv(i).getCivTag());
            this.lCivsCapitals.add(CFG.game.getCiv(i).getCapitalProvinceID());
            this.lTechnologyLevels.add(CFG.game.getCiv(i).getTechnologyLevel());
            this.lStartingMoney.add((int)CFG.game.getCiv(i).getMoney());
            this.lHappiness.add(CFG.game.getCiv(i).getHappiness());
        }
        this.lTechnologyByContinents = new ArrayList<List<Scenario_GameData_Technology>>();
        for (int i = 0; i < CFG.lCreateScenario_TechnologyBContinents.size(); ++i) {
            if (CFG.lCreateScenario_TechnologyBContinents.get(i).size() > 0) {
                for (int j = 0; j < CFG.lCreateScenario_TechnologyBContinents.get(i).size(); ++j) {
                    if (CFG.lCreateScenario_TechnologyBContinents.get(i).get(j).getPercentage() != 100) {
                        if (this.lTechnologyByContinents.size() <= i) {
                            this.lTechnologyByContinents.add(new ArrayList<Scenario_GameData_Technology>());
                        }
                        this.lTechnologyByContinents.get(i).add(new Scenario_GameData_Technology(CFG.lCreateScenario_TechnologyBContinents.get(i).get(j).getContinentID(), CFG.lCreateScenario_TechnologyBContinents.get(i).get(j).getPercentage()));
                    }
                }
                if (this.lTechnologyByContinents.size() <= i) {
                    this.lTechnologyByContinents.add(null);
                }
            }
            else {
                this.lTechnologyByContinents.add(null);
            }
        }
        this.iStartingArmyInCapitals = CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals();
        this.iNeutralArmy = CFG.game.getGameScenarios().getScenario_NeutralArmy();
        this.iStartingPopulation = CFG.game.getGameScenarios().getScenario_StartingPopulation();
        this.iStartingEconomy = CFG.game.getGameScenarios().getScenario_StartingEconomy();
        this.iStartingMoney = CFG.game.getGameScenarios().getScenario_StartingMoney();
        this.iPopulationGrowthRate_Modifier = CFG.game.getGameScenarios().getScenario_PopulationGrowthRate_Modifier();
        this.iEconomyGrowthRate_Modifier = CFG.game.getGameScenarios().getScenario_EconomyGrowthRate_Modifier();
        this.iDiseasesDeathRate_Modifier = CFG.game.getGameScenarios().getScenario_DiseasesDeathRate_Modifier();
        this.COLONIZATION = Game_Calendar.ENABLE_COLONIZATION;
        this.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
        this.COLONIZATION_TECH_LEVEL = Game_Calendar.COLONIZATION_TECH_LEVEL;
        this.ACTIVE_PALLET_OF_COLORS_TAG = ((CFG.palletManager.getActivePalletID() == 0) ? null : CFG.palletManager.getPalletTag(CFG.palletManager.getActivePalletID() - 1));
    }
    
    protected final int getCivSize() {
        return this.lCivsTags.size();
    }
    
    protected final String getCivTag(final int i) {
        return this.lCivsTags.get(i);
    }
    
    protected final int getCivCapital(final int i) {
        return this.lCivsCapitals.get(i);
    }
    
    protected final float getTechnologyLevel(final int i) {
        return this.lTechnologyLevels.get(i);
    }
    
    protected final int getHappiness(final int i) {
        return this.lHappiness.get(i);
    }
    
    protected final int getStartingMoneyCiv(final int i) {
        return this.lStartingMoney.get(i);
    }
    
    protected final int getStartingArmyInCapitals() {
        return this.iStartingArmyInCapitals;
    }
    
    protected final void setStartingArmyInCapitals(final int iStartingArmyInCapitals) {
        this.iStartingArmyInCapitals = iStartingArmyInCapitals;
    }
    
    protected final int getStartingPopulation() {
        return this.iStartingPopulation;
    }
    
    protected final void setStartingPopulation(final int iStartingPopulation) {
        this.iStartingPopulation = iStartingPopulation;
    }
    
    protected final int getStartingEconomy() {
        return this.iStartingEconomy;
    }
    
    protected final void setStartingEconomy(final int iStartingEconomy) {
        this.iStartingEconomy = iStartingEconomy;
    }
    
    protected final int getStartingMoney() {
        return this.iStartingMoney;
    }
    
    protected final void setStartingMoney(final int iStartingMoney) {
        this.iStartingMoney = iStartingMoney;
    }
    
    protected final String getActivePalletOfColors_TAG() {
        return this.ACTIVE_PALLET_OF_COLORS_TAG;
    }
    
    protected final void setActivePalletOfColors_TAG(final String aCTIVE_PALLET_OF_COLORS_TAG) {
        this.ACTIVE_PALLET_OF_COLORS_TAG = aCTIVE_PALLET_OF_COLORS_TAG;
    }
    
    protected final boolean getColonization() {
        return this.COLONIZATION;
    }
    
    protected final void setColonization(final boolean COLONIZATION) {
        this.COLONIZATION = COLONIZATION;
    }
    
    protected final List<Scenario_GameData_Technology> getTechnologyByContinents(final int i) {
        return this.lTechnologyByContinents.get(i);
    }
    
    protected final int getNeutralArmy() {
        return this.iNeutralArmy;
    }
    
    protected final void setNeutralArmy(final int iNeutralArmy) {
        this.iNeutralArmy = iNeutralArmy;
    }
    
    protected final float getPopulationGrowthRate_Modifier() {
        return this.iPopulationGrowthRate_Modifier;
    }
    
    protected final float getEconomyGrowthRate_Modifier() {
        return this.iEconomyGrowthRate_Modifier;
    }
    
    protected final float getDiseasesDeathRate_Modifier() {
        return this.iDiseasesDeathRate_Modifier;
    }
    
    protected final void addCampaingCivsIDs(final int nID) {
        for (int i = 0; i < this.lCampaingCivsIDs.size(); ++i) {
            if (this.lCampaingCivsIDs.get(i) == nID) {
                return;
            }
        }
        this.lCampaingCivsIDs.add(nID);
    }
}
