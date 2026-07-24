// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Age
{
    private String sName;
    private int iAgeBeginningYear;
    private int iAgeEndYear;
    private float fPopulationGrowthRate;
    private float fEconomyGrowthRate;
    protected float FOG_OF_WAR_DISCOVERY_MET_PROVINCES;
    protected int BASE_MOVEMENT_POINTS;
    protected float DEVELOPMENT_LEVEL_INCREASE;
    protected float BASE_INCOME_TAXATION;
    protected float INCOME_TAXATION_MODIFIER;
    protected float INCOME_PRODUCTION_MODIFIER;
    protected float EXPENSES_ADMINSTRATION_MODIFIER;
    protected float EXPENSES_MILITARY_UPKEEP_MODIFIER;
    protected float MOVEMENT_POINTS_MODIFIER;
    protected int BASE_DIPLOMACY_POINTS;
    protected float EXPENSES_ADMINSTRATION_DISTANCE;
    protected int DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE;
    protected float INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER;
    protected float BASE_MILITARY_UPKEEP;
    protected float GAME_STARTING_DEVELOPMENT;
    protected int GAME_DAYS_PER_TURN;
    protected float BASE_INCOME_PRODUCTION;
    protected float INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER;
    protected float REVOLUTIONARY_RISK_MODIFIER;
    protected float DISEASE_CHANCE;
    protected int COLONIZE_COST_MOVEMENT_POINTS;
    protected int COLONIZE_COST_DIPLOMACY_POINTS;
    protected float COLONIZE_COST_GOLD_PERC;
    
    protected Age(final String sName, final int iAgeBeginningYear, final int iAgeEndYear, final float fPopulationGrowthRate, final float fEconomyGrowthRate) {
        this.FOG_OF_WAR_DISCOVERY_MET_PROVINCES = 1.0f;
        this.BASE_MOVEMENT_POINTS = 20;
        this.DEVELOPMENT_LEVEL_INCREASE = 1.0f;
        this.BASE_INCOME_TAXATION = 0.004654f;
        this.INCOME_TAXATION_MODIFIER = 1.0f;
        this.INCOME_PRODUCTION_MODIFIER = 1.0f;
        this.EXPENSES_ADMINSTRATION_MODIFIER = 1.0f;
        this.EXPENSES_MILITARY_UPKEEP_MODIFIER = 1.0f;
        this.MOVEMENT_POINTS_MODIFIER = 1.0f;
        this.BASE_DIPLOMACY_POINTS = 10;
        this.EXPENSES_ADMINSTRATION_DISTANCE = 3.5f;
        this.DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE = 350;
        this.INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER = 4.1254E-4f;
        this.BASE_MILITARY_UPKEEP = 0.109189f;
        this.GAME_STARTING_DEVELOPMENT = 0.44215f;
        this.GAME_DAYS_PER_TURN = 34;
        this.BASE_INCOME_PRODUCTION = 0.015954f;
        this.INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER = 0.0015456f;
        this.REVOLUTIONARY_RISK_MODIFIER = 1.0f;
        this.DISEASE_CHANCE = 0.05f;
        this.COLONIZE_COST_MOVEMENT_POINTS = 16;
        this.COLONIZE_COST_DIPLOMACY_POINTS = 14;
        this.COLONIZE_COST_GOLD_PERC = 0.1675f;
        this.sName = CFG.langManager.get(sName);
        this.iAgeBeginningYear = iAgeBeginningYear;
        this.iAgeEndYear = iAgeEndYear;
        this.fPopulationGrowthRate = fPopulationGrowthRate;
        this.fEconomyGrowthRate = fEconomyGrowthRate;
    }
    
    protected Age(final String sName, final int iAgeBeginningYear, final int iAgeEndYear, final float fPopulationGrowthRate, final float fEconomyGrowthRate, final float FOG_OF_WAR_DISCOVERY_MET_PROVINCES, final float DEVELOPMENT_LEVEL_INCREASE, final float INCOME_TAXATION_MODIFIER, final float INCOME_PRODUCTION_MODIFIER, final float EXPENSES_ADMINSTRATION_MODIFIER, final float EXPENSES_MILITARY_UPKEEP_MODIFIER, final int BASE_MOVEMENT_POINTS, final float MOVEMENT_POINTS_MODIFIER, final int BASE_DIPLOMACY_POINTS, final float EXPENSES_ADMINSTRATION_DISTANCE, final int DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE, final float BASE_INCOME_TAXATION, final float INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER, final float BASE_MILITARY_UPKEEP, final float GAME_STARTING_DEVELOPMENT, final int GAME_DAYS_PER_TURN, final float BASE_INCOME_PRODUCTION, final float INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER, final float REVOLUTIONARY_RISK_MODIFIER, final float DISEASE_CHANCE, final float COLONIZE_COST_GOLD_PERC, final int COLONIZE_COST_MOVEMENT_POINTS, final int COLONIZE_COST_DIPLOMACY_POINTS) {
        this.FOG_OF_WAR_DISCOVERY_MET_PROVINCES = 1.0f;
        this.BASE_MOVEMENT_POINTS = 20;
        this.DEVELOPMENT_LEVEL_INCREASE = 1.0f;
        this.BASE_INCOME_TAXATION = 0.004654f;
        this.INCOME_TAXATION_MODIFIER = 1.0f;
        this.INCOME_PRODUCTION_MODIFIER = 1.0f;
        this.EXPENSES_ADMINSTRATION_MODIFIER = 1.0f;
        this.EXPENSES_MILITARY_UPKEEP_MODIFIER = 1.0f;
        this.MOVEMENT_POINTS_MODIFIER = 1.0f;
        this.BASE_DIPLOMACY_POINTS = 10;
        this.EXPENSES_ADMINSTRATION_DISTANCE = 3.5f;
        this.DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE = 350;
        this.INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER = 4.1254E-4f;
        this.BASE_MILITARY_UPKEEP = 0.109189f;
        this.GAME_STARTING_DEVELOPMENT = 0.44215f;
        this.GAME_DAYS_PER_TURN = 34;
        this.BASE_INCOME_PRODUCTION = 0.015954f;
        this.INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER = 0.0015456f;
        this.REVOLUTIONARY_RISK_MODIFIER = 1.0f;
        this.DISEASE_CHANCE = 0.05f;
        this.COLONIZE_COST_MOVEMENT_POINTS = 16;
        this.COLONIZE_COST_DIPLOMACY_POINTS = 14;
        this.COLONIZE_COST_GOLD_PERC = 0.1675f;
        this.sName = CFG.langManager.get(sName);
        this.iAgeBeginningYear = iAgeBeginningYear;
        this.iAgeEndYear = iAgeEndYear;
        this.fPopulationGrowthRate = fPopulationGrowthRate;
        this.fEconomyGrowthRate = fEconomyGrowthRate;
        this.FOG_OF_WAR_DISCOVERY_MET_PROVINCES = FOG_OF_WAR_DISCOVERY_MET_PROVINCES;
        this.DEVELOPMENT_LEVEL_INCREASE = DEVELOPMENT_LEVEL_INCREASE;
        this.INCOME_TAXATION_MODIFIER = INCOME_TAXATION_MODIFIER;
        this.INCOME_PRODUCTION_MODIFIER = INCOME_PRODUCTION_MODIFIER;
        this.EXPENSES_ADMINSTRATION_MODIFIER = EXPENSES_ADMINSTRATION_MODIFIER;
        this.EXPENSES_MILITARY_UPKEEP_MODIFIER = EXPENSES_MILITARY_UPKEEP_MODIFIER;
        this.BASE_MOVEMENT_POINTS = BASE_MOVEMENT_POINTS;
        this.MOVEMENT_POINTS_MODIFIER = MOVEMENT_POINTS_MODIFIER;
        this.BASE_DIPLOMACY_POINTS = BASE_DIPLOMACY_POINTS;
        this.EXPENSES_ADMINSTRATION_DISTANCE = EXPENSES_ADMINSTRATION_DISTANCE;
        this.DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE = DIPLOMACY_ALLIANCE_PROPOSAL_NAGATIVE_DISTANCE;
        this.BASE_INCOME_TAXATION = BASE_INCOME_TAXATION;
        this.INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER = INCOME_TAXATION_PER_TECHNOLOGY_MODIFIER;
        this.BASE_MILITARY_UPKEEP = BASE_MILITARY_UPKEEP;
        this.GAME_STARTING_DEVELOPMENT = GAME_STARTING_DEVELOPMENT;
        this.GAME_DAYS_PER_TURN = GAME_DAYS_PER_TURN;
        this.BASE_INCOME_PRODUCTION = BASE_INCOME_PRODUCTION;
        this.INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER = INCOME_PRODUCTIONN_PER_DEVELOPMENT_MODIFIER;
        this.REVOLUTIONARY_RISK_MODIFIER = REVOLUTIONARY_RISK_MODIFIER;
        this.COLONIZE_COST_GOLD_PERC = COLONIZE_COST_GOLD_PERC;
        this.COLONIZE_COST_MOVEMENT_POINTS = COLONIZE_COST_MOVEMENT_POINTS;
        this.COLONIZE_COST_DIPLOMACY_POINTS = COLONIZE_COST_DIPLOMACY_POINTS;
        this.DISEASE_CHANCE = DISEASE_CHANCE;
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = CFG.langManager.get(sName);
    }
    
    protected final int getBeginningYear() {
        return this.iAgeBeginningYear;
    }
    
    protected final int getEndYear() {
        return this.iAgeEndYear;
    }
    
    protected final float getPopulationGrowthRate() {
        return this.fPopulationGrowthRate;
    }
    
    protected final void setPopulationGrowthRate(final float fPopulationGrowthRate) {
        this.fPopulationGrowthRate = fPopulationGrowthRate;
    }
    
    protected final float getEconomyGrowthRate() {
        return this.fEconomyGrowthRate;
    }
    
    protected final void setEconomyGrowthRate(final float fEconomyGrowthRate) {
        this.fEconomyGrowthRate = fEconomyGrowthRate;
    }
}
