// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class AI_Style_Tribal extends AI_Style
{
    private int MIGRATE_MAX_NUM_OF_PROVINCES;
    
    protected AI_Style_Tribal() {
        this.MIGRATE_MAX_NUM_OF_PROVINCES = 10;
        this.TAG = "UNCIVILIZED";
        this.MIGRATE_MAX_NUM_OF_PROVINCES = 3 + CFG.oR.nextInt(3);
        this.PERSONALITY_MIN_MILITARY_SPENDINGS_DEFAULT = 0.02f;
        this.PERSONALITY_MIN_MILITARY_SPENDINGS_RANDOM = 9;
        this.PERSONALITY_MIN_HAPPINESS_DEFAULT = 80;
        this.PERSONALITY_MIN_HAPPINESS_RANDOM = 18;
        this.PERSONALITY_FORGIVNESS_DEFAULT = 0.5f;
        this.PERSONALITY_FORGIVNESS_RANDOM = 20;
        this.MIN_TURNS_TO_ABANDON_USELESS_PROVINCE = 10;
    }
    
    @Override
    protected void turnOrders(final int nCivID) {
        if (!CFG.game.getCiv(nCivID).isAtWar() && CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
            if (CFG.oR.nextInt(100) < CFG.game.getCiv(nCivID).getCivPersonality().UNCIVILIZED_MIGRATE) {
                if (CFG.game.getCiv(nCivID).getNumOfProvinces() < this.MIGRATE_MAX_NUM_OF_PROVINCES) {
                    if (!this.migration(nCivID)) {}
                }
                else {
                    this.migration_NotConnected(nCivID);
                    this.migration_NotConnected_OLD(nCivID);
                }
            }
            else {
                this.migration_NotConnected(nCivID);
                this.migration_NotConnected_OLD(nCivID);
            }
        }
        this.civilize(nCivID);
        this.checkBalanceOfProvinces_Tribal(nCivID);
        super.turnOrders(nCivID);
    }
    
    @Override
    protected void armyOverBudget_Disband(final int nCivID) {
        for (int k = CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.size() - 1; k >= 0; --k) {
            if (CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.get(k).MISSION_TYPE == CivArmyMission_Type.EXPAND_NETURAL_PROVINCE) {
                return;
            }
        }
        super.armyOverBudget_Disband(nCivID);
    }
    
    @Override
    protected void buildStartingBuildings(final int nCivID) {
        try {
            if (CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0 && CFG.game.getCiv(nCivID).getTechnologyLevel() >= BuildingsManager.getFarm_TechLevel(1) * 0.88f) {
                CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).setLevelOfFarm(1);
            }
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final boolean migration(final int nCivID) {
        if (this.canCivlize(nCivID)) {
            return false;
        }
        final List<Integer> nMigrateFrom = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            final Game game = CFG.game;
            if (Game.uncivilizedCanMigrate_FromProvince(CFG.game.getCiv(nCivID).getProvinceID(i), nCivID)) {
                nMigrateFrom.add(CFG.game.getCiv(nCivID).getProvinceID(i));
            }
        }
        if (nMigrateFrom.size() > 0) {
            final List<Integer> nNotConnected = new ArrayList<Integer>();
            for (int j = 0; j < nMigrateFrom.size(); ++j) {
                if (nMigrateFrom.get(j) != CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                    final Game game2 = CFG.game;
                    if (!Game.provinceBordersWithProvince_LandByLand(nMigrateFrom.get(j), CFG.game.getCiv(nCivID).getCapitalProvinceID())) {
                        nNotConnected.add(nMigrateFrom.get(j));
                    }
                }
            }
            if (nNotConnected.size() > 0) {
                for (int j = 0; j < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++j) {
                    if (CFG.game.getCiv(nCivID).getProvinceID(j) != CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                        for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvincesSize(); ++k) {
                            final Game game3 = CFG.game;
                            if (Game.provinceBordersWithProvince_LandByLand(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvinces(k), CFG.game.getCiv(nCivID).getCapitalProvinceID())) {
                                CFG.gameAction.migrateToProvince(CFG.game.getCiv(nCivID).getProvinceID(j), CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvinces(k), nCivID, false);
                            }
                        }
                    }
                }
            }
            else {
                final Game game4 = CFG.game;
                if (Game.uncivilizedCanMigrate_FromProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID(), nCivID)) {
                    final List<Integer> nMigrateTo = new ArrayList<Integer>();
                    for (int l = 0; l < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvincesSize(); ++l) {
                        final Game game5 = CFG.game;
                        if (Game.uncivilizedCanMigrate(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(l), nCivID)) {
                            nMigrateTo.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(l));
                        }
                    }
                    if (nMigrateTo.size() > 0) {
                        int nBestID = 0;
                        for (int m = 1; m < nMigrateTo.size(); ++m) {
                            if (this.migrationTo_Score(nMigrateTo.get(nBestID), nCivID) < this.migrationTo_Score(nMigrateTo.get(m), nCivID)) {
                                nBestID = m;
                            }
                        }
                        CFG.gameAction.migrateToProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID(), nMigrateTo.get(nBestID), nCivID, false);
                        if (CFG.game.getCiv(nCivID).getNumOfProvinces() > 1) {
                            try {
                                for (int m = 0; m < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(1)).getNeighboringProvincesSize(); ++m) {
                                    if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(1)).getNeighboringProvinces(m) == CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                                        CFG.gameAction.migrateToProvince(CFG.game.getCiv(nCivID).getProvinceID(1), CFG.game.getCiv(nCivID).getCapitalProvinceID(), nCivID, false);
                                        break;
                                    }
                                }
                            }
                            catch (IndexOutOfBoundsException ex) {}
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    private final void migration_NotConnected_OLD(final int nCivID) {
        final List<Integer> nMigrateFrom = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            final Game game = CFG.game;
            if (Game.uncivilizedCanMigrate_FromProvince(CFG.game.getCiv(nCivID).getProvinceID(i), nCivID)) {
                nMigrateFrom.add(CFG.game.getCiv(nCivID).getProvinceID(i));
            }
        }
        final List<Integer> nNotConnected = new ArrayList<Integer>();
        for (int j = 0; j < nMigrateFrom.size(); ++j) {
            if (nMigrateFrom.get(j) != CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                final Game game2 = CFG.game;
                if (!Game.provinceBordersWithProvince_LandByLand(nMigrateFrom.get(j), CFG.game.getCiv(nCivID).getCapitalProvinceID())) {
                    nNotConnected.add(nMigrateFrom.get(j));
                }
            }
        }
        if (nNotConnected.size() > 0) {
            for (int j = 0; j < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++j) {
                if (CFG.game.getCiv(nCivID).getProvinceID(j) != CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                    for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvincesSize(); ++k) {
                        final Game game3 = CFG.game;
                        if (Game.provinceBordersWithProvince_LandByLand(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvinces(k), CFG.game.getCiv(nCivID).getCapitalProvinceID())) {
                            CFG.gameAction.migrateToProvince(CFG.game.getCiv(nCivID).getProvinceID(j), CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j)).getNeighboringProvinces(k), nCivID, false);
                        }
                    }
                }
            }
        }
    }
    
    private final void migration_NotConnected(final int nCivID) {
        try {
            if (CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
                final List<Integer> nMigrateFrom = new ArrayList<Integer>();
                for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    final Game game = CFG.game;
                    if (Game.uncivilizedCanMigrate_FromProvince(CFG.game.getCiv(nCivID).getProvinceID(i), nCivID) && !CFG.game.getCiv(nCivID).migratesFromProvinceID(CFG.game.getCiv(nCivID).getProvinceID(i))) {
                        nMigrateFrom.add(CFG.game.getCiv(nCivID).getProvinceID(i));
                    }
                }
                if (nMigrateFrom.size() > 0) {
                    final List<Integer> nNotConnected = new ArrayList<Integer>();
                    for (int j = 0; j < nMigrateFrom.size(); ++j) {
                        if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCivRegionID() != CFG.game.getProvince(nMigrateFrom.get(j)).getCivRegionID()) {
                            nNotConnected.add(nMigrateFrom.get(j));
                        }
                    }
                    if (nNotConnected.size() > 0) {
                        final List<Integer> nMigrateTo = new ArrayList<Integer>();
                        for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvincesSize(); ++k) {
                            if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(k)).getCivID() == 0) {
                                nMigrateTo.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(k));
                            }
                        }
                        if (nMigrateTo.size() == 0) {
                            for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvincesSize(); ++k) {
                                for (int l = 0; l < CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(k)).getNeighboringProvincesSize(); ++l) {
                                    if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(k)).getNeighboringProvinces(l)).getCivID() == 0) {
                                        nMigrateTo.add(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getNeighboringProvinces(k)).getNeighboringProvinces(l));
                                    }
                                }
                            }
                        }
                        if (nMigrateTo.size() > 0) {
                            final List<RegroupArmy_Data_Migrate> tMigrate = new ArrayList<RegroupArmy_Data_Migrate>();
                            final int nMigrateNotConnectedID = nNotConnected.size() - 1;
                            for (int m = nMigrateTo.size() - 1; m >= 0; --m) {
                                final RegroupArmy_Data_Migrate tData = new RegroupArmy_Data_Migrate(nCivID, nNotConnected.get(nMigrateNotConnectedID), nMigrateTo.get(m));
                                if (tData.getRouteSize() > 0) {
                                    tMigrate.add(tData);
                                }
                            }
                            if (tMigrate.size() > 0) {
                                int tBestID = 0;
                                for (int i2 = tMigrate.size() - 1; i2 > 0; --i2) {
                                    if (tMigrate.get(tBestID).getRouteSize() > tMigrate.get(i2).getRouteSize()) {
                                        tBestID = i2;
                                    }
                                    else if (tMigrate.get(tBestID).getRouteSize() == tMigrate.get(i2).getRouteSize() && CFG.oR.nextInt(100) < 50) {
                                        tBestID = i2;
                                    }
                                }
                                CFG.gameAction.migrateToProvince(nNotConnected.get(nMigrateNotConnectedID), tMigrate.get(tBestID).getRoute(0), nCivID, false);
                            }
                        }
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
    }
    
    private final int migrationTo_Score(final int nProvinceID, final int nCivID) {
        int out = 0;
        out += (int)(CFG.game.getProvince(nProvinceID).getGrowthRate_Population_WithFarm() * 100.0f);
        if (CFG.game.getProvince(nProvinceID).getCore().getHaveACore(nCivID)) {
            out += 250;
        }
        for (int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
            out += (int)(CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getGrowthRate_Population_WithFarm() * 10.0f);
            if (CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i) == CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                out += 50;
            }
            if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() > 0 && CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() != nCivID) {
                out -= 200;
            }
        }
        return out;
    }
    
    @Override
    protected void buildBuildings(final int nCivID) {
    }
}
