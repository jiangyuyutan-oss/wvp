// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class BuildingsManager
{
    protected static Buildings ACTIVE_BUILDING;
    protected static int iBuildInProvinceID;
    protected static final int BONUS_CAPITAL_DEFENSE = 15;
    protected static final int BONUS_CAPITAL_ATTACK_FROM_CAPITAL = 10;
    protected static final int DESTROY_MOVEMENT_COST = 4;
    private static final String[] FORT_NAMES;
    private static final float[] FORT_BUILD_COST;
    private static final int[] FORT_BUILD_MOVEMENT_COST;
    private static final int[] FORT_DEFENSE_BONUS;
    private static final int[] FORT_MAINTENANCE_COST;
    private static final float[] FORT_TECH_LEVEL;
    private static final int[] FORT_CONSTRUCTION;
    private static final String[] TOWER_NAMES;
    private static final float[] TOWER_BUILD_COST;
    private static final int[] TOWER_BUILD_MOVEMENT_COST;
    private static final int[] TOWER_DEFENSE_BONUS;
    private static final int[] TOWER_MAINTENANCE_COST;
    private static final float[] TOWER_TECHNOLOGY_LEVEL;
    private static final int[] TOWER_CONSTRUCTION;
    private static final String[] PORT_NAMES;
    private static final float[] PORT_BUILD_COST;
    private static final int[] PORT_BUILD_MOVEMENT_COST;
    private static final int[] PORT_MAINTENANCE_COST;
    private static final float[] PORT_TECHNOLOGY_LEVEL;
    private static final float[] PORT_INCOME_PRODUCTION;
    private static final int[] PORT_CONSTRUCTION;
    private static final String[] FARM_NAMES;
    private static final float[] FARM_BUILD_COST;
    private static final int[] FARM_BUILD_MOVEMENT_COST;
    private static final float[] FARM_GROWTH_RATE_BONUS;
    private static final int[] FARM_MAINTENANCE_COST;
    private static final float[] FARM_TECHNOLOGY_LEVEL;
    private static final int[] FARM_CONSTRUCTION;
    private static final String[] LIBRARY_NAMES;
    private static final float[] LIBRARY_BUILD_COST;
    private static final int[] LIBRARY_BUILD_MOVEMENT_COST;
    private static final int[] LIBRARY_RESEARCH_PER_POPULATION;
    private static final float[] LIBRARY_TECH_LEVEL;
    private static final int[] LIBRARY_CONSTRUCTION;
    private static final String[] ARMOURY_NAMES;
    private static final float[] ARMOURY_BUILD_COST;
    private static final int[] ARMOURY_BUILD_MOVEMENT_COST;
    private static final float[] ARMOURY_TECH_LEVEL;
    private static final int[] ARMOURY_CONSTRUCTION;
    private static final String[] WORKSHOP_NAMES;
    private static final float[] WORKSHOP_BUILD_COST;
    private static final int[] WORKSHOP_BUILD_MOVEMENT_COST;
    private static final float[] WORKSHOP_INCOME_PRODUCTION;
    private static final int[] WORKSHOP_MAINTENANCE_COST;
    private static final float[] WORKSHOP_TECHNOLOGY_LEVEL;
    private static final int[] WORKSHOP_CONSTRUCTION;
    private static final String[] SUPPLY_NAMES;
    private static final float[] SUPPLY_BUILD_COST;
    private static final int[] SUPPLY_BUILD_MOVEMENT_COST;
    private static final float[] SUPPLY_TECH_LEVEL;
    private static final int[] SUPPLY_CONSTRUCTION;
    private static final float[] SUPPLY_BONUS;
    
    protected static final int getFort_MaxLevel() {
        return BuildingsManager.FORT_NAMES.length - 1;
    }
    
    protected static final int getFort_MaxLevel_CanBuild(final int nCivID) {
        for (int i = 0; i < BuildingsManager.FORT_TECH_LEVEL.length; ++i) {
            if (BuildingsManager.FORT_TECH_LEVEL[i] > CFG.game.getCiv(nCivID).getTechnologyLevel()) {
                return i - 1;
            }
        }
        return getFort_MaxLevel();
    }
    
    protected static final String getFort_Name(final int nLevel) {
        try {
            return BuildingsManager.FORT_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.FORT_NAMES[BuildingsManager.FORT_NAMES.length - 1];
        }
    }
    
    protected static final int getFort_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfFort() > 0) {
                    iNumOfBuildigns += CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfFort();
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.FORT_BUILD_COST[nLevel] + 0.004721f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.0275f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getFort_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.FORT_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getFort_DefenseBonus(final int nLevel) {
        try {
            return BuildingsManager.FORT_DEFENSE_BONUS[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getFort_MaitenanceCost(final int nLevel) {
        try {
            return BuildingsManager.FORT_MAINTENANCE_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getFort_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.FORT_TECH_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final int getFort_Construction(final int nLevel) {
        try {
            return BuildingsManager.FORT_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean canBuildFort(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfFort() < getFort_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getFort_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getFort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1);
    }
    
    protected static final boolean constructFort(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfFort() >= getFort_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getFort_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getFort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getFort_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getFort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getFort_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Fort(nProvinceID, getFort_Construction(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildFort(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfFort() < getFort_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfFort(CFG.game.getProvince(nProvinceID).getLevelOfFort() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNumOfProvinces() > 0) {
                    CFG.game.getProvince(nProvinceID).updateFogOfWar(i);
                }
            }
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Fort(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyFort(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfFort() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfFort(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyTower(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfWatchTower(0);
            if (CFG.game.getCiv(nCivID).getControlledByPlayer()) {
                CFG.game.getProvince(nProvinceID).updateFogOfWar(CFG.game.getPlayerID_ByCivID(nCivID));
            }
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyPort(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfPort() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfPort(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyFarm(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfFarm() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfFarm(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyWorkshop(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfWorkshop(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyLibrary(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfLibrary() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfLibrary(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroyArmoury(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfArmoury() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfArmoury(0);
            return true;
        }
        return false;
    }
    
    protected static final boolean destroySupply(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfSupply() <= 0) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
            CFG.game.getProvince(nProvinceID).setLevelOfSupply(0);
            return true;
        }
        return false;
    }
    
    protected static final int getTower_MaxLevel() {
        return BuildingsManager.TOWER_NAMES.length - 1;
    }
    
    protected static final int getTower_MaxLevel_CanBuild(final int nCivID) {
        for (int i = 0; i < BuildingsManager.TOWER_TECHNOLOGY_LEVEL.length; ++i) {
            if (BuildingsManager.TOWER_TECHNOLOGY_LEVEL[i] > CFG.game.getCiv(nCivID).getTechnologyLevel()) {
                return i - 1;
            }
        }
        return getTower_MaxLevel();
    }
    
    protected static final String getTower_Name(final int nLevel) {
        try {
            return BuildingsManager.TOWER_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.TOWER_NAMES[BuildingsManager.TOWER_NAMES.length - 1];
        }
    }
    
    protected static final int getTower_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfWatchTower() > 0) {
                    ++iNumOfBuildigns;
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.TOWER_BUILD_COST[nLevel] + 0.005314f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.01f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getTower_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.TOWER_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getTower_MaitenanceCost(final int nLevel) {
        try {
            return BuildingsManager.TOWER_MAINTENANCE_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getTower_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.TOWER_TECHNOLOGY_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final int getTower_DefenseBonus(final int nLevel) {
        try {
            return BuildingsManager.TOWER_DEFENSE_BONUS[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getTower_Construction(final int nLevel) {
        try {
            return BuildingsManager.TOWER_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean canBuildTower(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() < getTower_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getTower_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getTower_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1);
    }
    
    protected static final boolean constructTower(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() >= getTower_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getTower_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getTower_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getTower_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getTower_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getTower_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Tower(nProvinceID, getTower_Construction(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildTower(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() < getTower_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfWatchTower(CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNumOfProvinces() > 0) {
                    for (int j = 0; j < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++j) {
                        CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(j)).updateFogOfWar(i);
                    }
                }
            }
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Tower(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final int getPort_MaxLevel() {
        return BuildingsManager.PORT_NAMES.length - 1;
    }
    
    protected static final String getPort_Name(final int nLevel) {
        try {
            return BuildingsManager.PORT_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.PORT_NAMES[BuildingsManager.PORT_NAMES.length - 1];
        }
    }
    
    protected static final int getPort_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfPort() > 0) {
                    ++iNumOfBuildigns;
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.PORT_BUILD_COST[nLevel] + 0.00325f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.015f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getPort_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.PORT_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getPort_MaitenanceCost(final int nLevel) {
        try {
            return BuildingsManager.PORT_MAINTENANCE_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getPort_Construction(final int nLevel) {
        try {
            return BuildingsManager.PORT_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getPort_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.PORT_TECHNOLOGY_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final float getPort_IncomeProduction(final int nLevel) {
        try {
            return BuildingsManager.PORT_INCOME_PRODUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            return 0.0f;
        }
    }
    
    protected static final boolean canBuildPort(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfPort() < getPort_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getPort_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getPort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1) && CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize() > 0;
    }
    
    protected static final boolean constructPort(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getLevelOfPort() < 0 || CFG.game.getProvince(nProvinceID).getLevelOfPort() >= getPort_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getPort_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getPort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getPort_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getPort_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getPort_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData(nProvinceID, getPort_Construction(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildPort(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getLevelOfPort() >= 0 && CFG.game.getProvince(nProvinceID).getLevelOfPort() < getPort_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfPort(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Port(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final int getFarm_MaxLevel() {
        return BuildingsManager.FARM_NAMES.length - 1;
    }
    
    protected static final int getFarm_MaxLevel_CanBuild(final int nCivID) {
        for (int i = 0; i < BuildingsManager.FARM_TECHNOLOGY_LEVEL.length; ++i) {
            if (BuildingsManager.FARM_TECHNOLOGY_LEVEL[i] > CFG.game.getCiv(nCivID).getTechnologyLevel()) {
                return i - 1;
            }
        }
        return getFarm_MaxLevel();
    }
    
    protected static final String getFarm_Name(final int nLevel) {
        try {
            return BuildingsManager.FARM_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.FARM_NAMES[BuildingsManager.FARM_NAMES.length - 1];
        }
    }
    
    protected static final int getFarm_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfFarm() > 0) {
                    iNumOfBuildigns += CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfFarm();
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.FARM_BUILD_COST[nLevel] + 0.00215f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.015f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getFarm_Construction(final int nLevel) {
        try {
            return BuildingsManager.FARM_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getFarm_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.FARM_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getFarm_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.FARM_TECHNOLOGY_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final float getFarm_GrowthRateBonus(final int nLevel) {
        try {
            return BuildingsManager.FARM_GROWTH_RATE_BONUS[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.FARM_GROWTH_RATE_BONUS[BuildingsManager.FARM_GROWTH_RATE_BONUS.length - 1];
        }
    }
    
    protected static final int getFarm_MaitenanceCost(final int nLevel) {
        try {
            return BuildingsManager.FARM_MAINTENANCE_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean constructFarm(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfFarm() >= getFarm_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getFarm_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getFarm_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getFarm_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getFarm_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getFarm_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Farm(nProvinceID, getFarm_Construction(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildFarm(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfFarm() < getFarm_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfFarm(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Farm(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final boolean canBuildFarm_Terrain(final int nProvinceID) {
        return CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(nProvinceID).getTerrainTypeID()) >= 0.0f;
    }
    
    protected static final boolean canBuildFarm(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfFarm() < getFarm_MaxLevel() && canBuildFarm_Terrain(nProvinceID) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getFarm_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getFarm_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfFarm() + 1);
    }
    
    protected static final int getLibrary_MaxLevel() {
        return BuildingsManager.LIBRARY_NAMES.length - 1;
    }
    
    protected static final int getLibrary_MaxLevel_CanBuild(final int nCivID) {
        for (int i = 0; i < BuildingsManager.LIBRARY_TECH_LEVEL.length; ++i) {
            if (BuildingsManager.LIBRARY_TECH_LEVEL[i] > CFG.game.getCiv(nCivID).getTechnologyLevel()) {
                return i - 1;
            }
        }
        return getLibrary_MaxLevel();
    }
    
    protected static final String getLibrary_Name(final int nLevel) {
        try {
            return BuildingsManager.LIBRARY_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.LIBRARY_NAMES[BuildingsManager.LIBRARY_NAMES.length - 1];
        }
    }
    
    protected static final int getLibrary_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfLibrary() > 0) {
                    iNumOfBuildigns += CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfLibrary();
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.LIBRARY_BUILD_COST[nLevel] + 0.00425f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.135f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getLibrary_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.LIBRARY_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getLibrary_ResearchPerPopulation(final int nLevel) {
        try {
            return BuildingsManager.LIBRARY_RESEARCH_PER_POPULATION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getLibrary_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.LIBRARY_TECH_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final int getLibrary_Construction(final int nLevel) {
        try {
            return BuildingsManager.LIBRARY_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean constructLibrary(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfLibrary() >= getLibrary_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getLibrary_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getLibrary_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getLibrary_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getLibrary_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getLibrary_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Library(nProvinceID, getLibrary_Construction(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildLibrary(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfLibrary() < getLibrary_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfLibrary(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Library(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final boolean canBuildLibrary(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfLibrary() < getLibrary_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getLibrary_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getLibrary_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfLibrary() + 1);
    }
    
    protected static final int getArmoury_MaxLevel() {
        return BuildingsManager.ARMOURY_NAMES.length - 1;
    }
    
    protected static final String getArmoury_Name(final int nLevel) {
        try {
            return BuildingsManager.ARMOURY_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.ARMOURY_NAMES[BuildingsManager.ARMOURY_NAMES.length - 1];
        }
    }
    
    protected static final int getArmoury_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfArmouries = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfArmoury() > 0) {
                    ++iNumOfArmouries;
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.ARMOURY_BUILD_COST[nLevel] + 0.0235f * iNumOfArmouries) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.3f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getArmoury_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.ARMOURY_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getArmoury_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.ARMOURY_TECH_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final int getArmoury_Construction(final int nLevel) {
        try {
            return BuildingsManager.ARMOURY_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean constructArmoury(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfArmoury() >= getArmoury_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getArmoury_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getArmoury_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getArmoury_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getArmoury_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getArmoury_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Armoury(nProvinceID, getArmoury_Construction(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildArmoury(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfArmoury() < getArmoury_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfArmoury(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Armoury(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final boolean canBuildArmoury(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfArmoury() < getArmoury_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getArmoury_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getArmoury_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfArmoury() + 1);
    }
    
    protected static final int getWorkshop_MaxLevel() {
        return BuildingsManager.WORKSHOP_NAMES.length - 1;
    }
    
    protected static final int getWorkshop_MaxLevel_CanBuild(final int nCivID) {
        for (int i = 0; i < BuildingsManager.WORKSHOP_TECHNOLOGY_LEVEL.length; ++i) {
            if (BuildingsManager.WORKSHOP_TECHNOLOGY_LEVEL[i] > CFG.game.getCiv(nCivID).getTechnologyLevel()) {
                return i - 1;
            }
        }
        return getWorkshop_MaxLevel();
    }
    
    protected static final String getWorkshop_Name(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.WORKSHOP_NAMES[BuildingsManager.WORKSHOP_NAMES.length - 1];
        }
    }
    
    protected static final int getWorkshop_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfWorkshop() > 0) {
                    iNumOfBuildigns += CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfWorkshop();
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.WORKSHOP_BUILD_COST[nLevel] + 0.002675f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.025f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getWorkshop_Construction(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final int getWorkshop_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getWorkshop_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_TECHNOLOGY_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final float getWorkshop_IncomeProduction(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_INCOME_PRODUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.WORKSHOP_INCOME_PRODUCTION[BuildingsManager.WORKSHOP_INCOME_PRODUCTION.length - 1];
        }
    }
    
    protected static final int getWorkshop_MaitenanceCost(final int nLevel) {
        try {
            return BuildingsManager.WORKSHOP_MAINTENANCE_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean constructWorkshop(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() >= getWorkshop_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getWorkshop_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getWorkshop_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getWorkshop_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getWorkshop_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getWorkshop_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Workshop(nProvinceID, getWorkshop_Construction(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean buildWorkshop(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() < getWorkshop_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfWorkshop(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Workshop(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    protected static final boolean canBuildWorkshop(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() < getWorkshop_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getWorkshop_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getWorkshop_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() + 1);
    }
    
    protected static final int getSupply_MaxLevel() {
        return BuildingsManager.SUPPLY_NAMES.length - 1;
    }
    
    protected static final String getSupply_Name(final int nLevel) {
        try {
            return BuildingsManager.SUPPLY_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.SUPPLY_NAMES[BuildingsManager.SUPPLY_NAMES.length - 1];
        }
    }
    
    protected static final int getSupply_BuildCost(final int nLevel, final int nProvinceID) {
        try {
            int iNumOfBuildigns = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfSupply() > 0) {
                    ++iNumOfBuildigns;
                }
            }
            return (int)((CFG.game.getGameScenarios().getScenario_StartingPopulation() * (BuildingsManager.SUPPLY_BUILD_COST[nLevel] + 0.0115f * iNumOfBuildigns) + CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.3f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getSupply_Bonus(final int nLevel) {
        try {
            return BuildingsManager.SUPPLY_BONUS[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return BuildingsManager.SUPPLY_BONUS[BuildingsManager.SUPPLY_BONUS.length - 1];
        }
    }
    
    protected static final int getSupply_BuildMovementCost(final int nLevel) {
        try {
            return BuildingsManager.SUPPLY_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final float getSupply_TechLevel(final int nLevel) {
        try {
            return BuildingsManager.SUPPLY_TECH_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0.0f;
        }
    }
    
    protected static final int getSupply_Construction(final int nLevel) {
        try {
            return BuildingsManager.SUPPLY_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
            return 0;
        }
    }
    
    protected static final boolean constructSupply(final int nProvinceID, final int nCivID) {
        if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getLevelOfSupply() >= getSupply_MaxLevel() || CFG.game.getCiv(nCivID).getTechnologyLevel() < getSupply_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMovePoints() >= getSupply_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1) && CFG.game.getCiv(nCivID).getMoney() >= getSupply_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1, nProvinceID)) {
            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - getSupply_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1));
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - getSupply_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1, nProvinceID));
            CFG.game.getCiv(nCivID).addNewConstruction(new Construction_GameData_Supply(nProvinceID, getSupply_Construction(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1)));
            return true;
        }
        return false;
    }
    
    protected static final boolean canBuildSupply(final int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfSupply() < getSupply_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= getSupply_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= getSupply_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1);
    }
    
    protected static final boolean buildSupply(final int nProvinceID, final int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfSupply() < getSupply_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfSupply(CFG.game.getProvince(nProvinceID).getLevelOfSupply() + 1);
            final Save_Civ_GameData civGameData = CFG.game.getCiv(nCivID).civGameData;
            ++civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv(nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Bulit_Supply(nCivID, nProvinceID));
            return true;
        }
        return false;
    }
    
    static {
        BuildingsManager.ACTIVE_BUILDING = Buildings.FORT;
        BuildingsManager.iBuildInProvinceID = 0;
        FORT_NAMES = new String[] { "", "Castle", "Fortress" };
        FORT_BUILD_COST = new float[] { 0.0f, 0.05f, 0.0865f };
        FORT_BUILD_MOVEMENT_COST = new int[] { 0, 12, 14 };
        FORT_DEFENSE_BONUS = new int[] { 0, 10, 20 };
        FORT_MAINTENANCE_COST = new int[] { 0, 60, 125 };
        FORT_TECH_LEVEL = new float[] { 0.0f, 0.25f, 0.5f };
        FORT_CONSTRUCTION = new int[] { 0, 2, 3 };
        TOWER_NAMES = new String[] { "", "WatchTower" };
        TOWER_BUILD_COST = new float[] { 0.0f, 0.0425f };
        TOWER_BUILD_MOVEMENT_COST = new int[] { 0, 16 };
        TOWER_DEFENSE_BONUS = new int[] { 0, 4 };
        TOWER_MAINTENANCE_COST = new int[] { 0, 35 };
        TOWER_TECHNOLOGY_LEVEL = new float[] { 0.0f, 0.2f };
        TOWER_CONSTRUCTION = new int[] { 0, 1 };
        PORT_NAMES = new String[] { "", "Port" };
        PORT_BUILD_COST = new float[] { 0.0f, 0.0685f };
        PORT_BUILD_MOVEMENT_COST = new int[] { 0, 16 };
        PORT_MAINTENANCE_COST = new int[] { 0, 35 };
        PORT_TECHNOLOGY_LEVEL = new float[] { 0.0f, 0.25f };
        PORT_INCOME_PRODUCTION = new float[] { 0.0f, 0.02f };
        PORT_CONSTRUCTION = new int[] { 0, 1 };
        FARM_NAMES = new String[] { "", "Farm", "Farm", "Farm", "Farm", "Farm" };
        FARM_BUILD_COST = new float[] { 0.0f, 0.0625f, 0.0765f, 0.1115f, 0.165f, 0.215f };
        FARM_BUILD_MOVEMENT_COST = new int[] { 0, 14, 16, 18, 24, 26 };
        FARM_GROWTH_RATE_BONUS = new float[] { 0.0f, 0.05f, 0.1f, 0.15f, 0.2f, 0.25f };
        FARM_MAINTENANCE_COST = new int[] { 0, 35, 50, 55, 65, 75 };
        FARM_TECHNOLOGY_LEVEL = new float[] { 0.0f, 0.15f, 0.3f, 0.4f, 0.55f, 0.7f };
        FARM_CONSTRUCTION = new int[] { 0, 1, 2, 3, 4, 5 };
        LIBRARY_NAMES = new String[] { "", "Library", "University", "ResearchLab" };
        LIBRARY_BUILD_COST = new float[] { 0.0f, 0.08f, 0.1425f, 0.2125f };
        LIBRARY_BUILD_MOVEMENT_COST = new int[] { 0, 10, 16, 20 };
        LIBRARY_RESEARCH_PER_POPULATION = new int[] { 0, 725, 425, 225 };
        LIBRARY_TECH_LEVEL = new float[] { 0.0f, 0.25f, 0.5f, 0.85f };
        LIBRARY_CONSTRUCTION = new int[] { 0, 2, 3, 4 };
        ARMOURY_NAMES = new String[] { "", "Armoury" };
        ARMOURY_BUILD_COST = new float[] { 0.0f, 0.095f };
        ARMOURY_BUILD_MOVEMENT_COST = new int[] { 0, 28 };
        ARMOURY_TECH_LEVEL = new float[] { 0.0f, 0.4f };
        ARMOURY_CONSTRUCTION = new int[] { 0, 4 };
        WORKSHOP_NAMES = new String[] { "", "Workshop", "Workshop", "Workshop" };
        WORKSHOP_BUILD_COST = new float[] { 0.0f, 0.06f, 0.1f, 0.15f };
        WORKSHOP_BUILD_MOVEMENT_COST = new int[] { 0, 18, 24, 30 };
        WORKSHOP_INCOME_PRODUCTION = new float[] { 0.0f, 0.05f, 0.1f, 0.15f };
        WORKSHOP_MAINTENANCE_COST = new int[] { 0, 35, 50, 70 };
        WORKSHOP_TECHNOLOGY_LEVEL = new float[] { 0.0f, 0.4f, 0.65f, 0.8f };
        WORKSHOP_CONSTRUCTION = new int[] { 0, 2, 3, 3 };
        SUPPLY_NAMES = new String[] { "", "SupplyCamp" };
        SUPPLY_BUILD_COST = new float[] { 0.0f, 0.01675f };
        SUPPLY_BUILD_MOVEMENT_COST = new int[] { 0, 14 };
        SUPPLY_TECH_LEVEL = new float[] { 0.0f, 0.3f };
        SUPPLY_CONSTRUCTION = new int[] { 0, 3 };
        SUPPLY_BONUS = new float[] { 0.0f, 0.2f };
    }

    private static final String[] NUCLEAR_REACTOR_NAMES = new String[]{"", "NuclearReactor"};
    private static final float[] NUCLEAR_REACTOR_BUILD_COST = new float[]{0.0f, 0.095f};
    private static final int[] NUCLEAR_REACTOR_BUILD_MOVEMENT_COST = new int[]{0, 38};
    private static final float[] NUCLEAR_REACTOR_TECH_LEVEL = new float[]{0.0f, 0.65f};
    private static final int[] NUCLEAR_REACTOR_CONSTRUCTION = new int[]{0, 12};

    protected static final boolean destroyNuclearReactor(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() > 0) {
            if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
                CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
                CFG.game.getProvince(nProvinceID).setLevelOfNuclearReactor(0);
                return true;
            }
            return false;
        }
        return false;
    }

    protected static final int getNuclearReactor_MaxLevel() {
        return NUCLEAR_REACTOR_NAMES.length - 1;
    }

    protected static final String getNuclearReactor_Name(int nLevel) {
        try {
            return NUCLEAR_REACTOR_NAMES[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return NUCLEAR_REACTOR_NAMES[NUCLEAR_REACTOR_NAMES.length - 1];
        }
    }

    protected static final int getNuclearReactor_BuildCost(int nLevel, int nProvinceID) {
        try {
            int iNumOfNuclearReactors = 0;
            for (int i = 0; i < CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getProvinceID(i)).getLevelOfNuclearReactor() <= 0) continue;
                ++iNumOfNuclearReactors;
            }
            return (int)(((float)CFG.game.getGameScenarios().getScenario_StartingPopulation() * (NUCLEAR_REACTOR_BUILD_COST[nLevel] + 0.0235f * (float)iNumOfNuclearReactors) + (float)CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.3f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID()))) * 2;
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final int getNuclearReactor_BuildMovementCost(int nLevel) {
        try {
            return NUCLEAR_REACTOR_BUILD_MOVEMENT_COST[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final float getNuclearReactor_TechLevel(int nLevel) {
        try {
            return NUCLEAR_REACTOR_TECH_LEVEL[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0.0f;
        }
    }

    protected static final int getNuclearReactor_Construction(int nLevel) {
        try {
            return NUCLEAR_REACTOR_CONSTRUCTION[nLevel];
        }
        catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final boolean constructNuclearReactor(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() < BuildingsManager.getNuclearReactor_MaxLevel() && CFG.game.getCiv(nCivID).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1)) {
            if (CFG.game.getCiv(nCivID).getMovePoints() >= BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1) && CFG.game.getCiv(nCivID).getMoney() >= (long)BuildingsManager.getNuclearReactor_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1, nProvinceID)) {
                CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1));
                CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - (long)BuildingsManager.getNuclearReactor_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1, nProvinceID));
                CFG.game.getCiv(nCivID).addNewConstruction((Construction_GameData)new Construction_GameData_NuclearReactor(nProvinceID, BuildingsManager.getNuclearReactor_Construction(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1)));
                return true;
            }
            return false;
        }
        return false;
    }

    protected static final boolean buildNuclearReactor(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() < BuildingsManager.getNuclearReactor_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfNuclearReactor(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1);
            ++CFG.game.getCiv((int)nCivID).civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv((int)nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage((Message)new Message_Bulit_NuclearReactor(nCivID, nProvinceID));
            return true;
        }
        return false;
    }

    protected static final boolean canBuildNuclearReactor(int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() < BuildingsManager.getNuclearReactor_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= BuildingsManager.getNuclearReactor_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() + 1);
    }

    private static final String[] BUNKER_NAMES = new String[]{"", "Bunker"};
    private static final float[] BUNKER_BUILD_COST = new float[]{0.0f, 0.0475f};
    private static final int[] BUNKER_BUILD_MOVEMENT_COST = new int[]{0, 19};
    private static final float[] BUNKER_TECH_LEVEL = new float[]{0.0f, 0.55f};
    private static final int[] BUNKER_CONSTRUCTION = new int[]{0, 8};

    protected static final int getBunker_MaxLevel() {
        return BUNKER_NAMES.length - 1;
    }

    protected static final String getBunker_Name(int nLevel) {
        try {
            return BUNKER_NAMES[nLevel];
        } catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return BUNKER_NAMES[BUNKER_NAMES.length - 1];
        }
    }

    protected static final int getBunker_BuildCost(int nLevel, int nProvinceID) {
        try {
            return (int)(((float)CFG.game.getGameScenarios().getScenario_StartingPopulation() * BUNKER_BUILD_COST[nLevel] + (float)CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.3f * (1.0f - CFG.game.getProvince(nProvinceID).getDevelopmentLevel()))) * (1.0f + CFG.terrainTypesManager.getBuildCost(CFG.game.getProvince(nProvinceID).getTerrainTypeID())));
        } catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final int getBunker_BuildMovementCost(int nLevel) {
        try {
            return BUNKER_BUILD_MOVEMENT_COST[nLevel];
        } catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final float getBunker_TechLevel(int nLevel) {
        try {
            return BUNKER_TECH_LEVEL[nLevel];
        } catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0.0f;
        }
    }

    protected static final int getBunker_Construction(int nLevel) {
        try {
            return BUNKER_CONSTRUCTION[nLevel];
        } catch (IndexOutOfBoundsException e) {
            if (CFG.LOGS) {
                CFG.exceptionStack((Throwable)e);
            }
            return 0;
        }
    }

    protected static final boolean constructBunker(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfBunker() < BuildingsManager.getBunker_MaxLevel() && CFG.game.getCiv(nCivID).getTechnologyLevel() >= BuildingsManager.getBunker_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1)) {
            if (CFG.game.getCiv(nCivID).getMovePoints() >= BuildingsManager.getBunker_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1) && CFG.game.getCiv(nCivID).getMoney() >= (long)BuildingsManager.getBunker_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1, nProvinceID)) {
                CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - BuildingsManager.getBunker_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1));
                CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - (long)BuildingsManager.getBunker_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1, nProvinceID));
                CFG.game.getCiv(nCivID).addNewConstruction((Construction_GameData)new Construction_GameData_NuclearReactor(nProvinceID, BuildingsManager.getBunker_Construction(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1)));
                return true;
            }
            return false;
        }
        return false;
    }

    protected static final boolean buildBunker(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfBunker() < BuildingsManager.getBunker_MaxLevel()) {
            CFG.game.getProvince(nProvinceID).setLevelOfBunker(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1);
            ++CFG.game.getCiv((int)nCivID).civGameData.iNumOfBuildingsConstructed;
            CFG.game.getCiv((int)nCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage((Message)new Message_Bulit_Bunker(nCivID, nProvinceID));
            return true;
        }
        return false;
    }

    protected static final boolean canBuildBunker(int nProvinceID) {
        return CFG.game.getProvince(nProvinceID).getLevelOfBunker() < BuildingsManager.getBunker_MaxLevel() && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getTechnologyLevel() >= BuildingsManager.getBunker_TechLevel(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1) && CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getMovePoints() >= BuildingsManager.getBunker_BuildMovementCost(CFG.game.getProvince(nProvinceID).getLevelOfBunker() + 1);
    }

    protected static final boolean destroyBunker(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfBunker() > 0) {
            if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
                CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
                CFG.game.getProvince(nProvinceID).setLevelOfBunker(0);
                return true;
            }
            return false;
        }
        return false;
    }
}
