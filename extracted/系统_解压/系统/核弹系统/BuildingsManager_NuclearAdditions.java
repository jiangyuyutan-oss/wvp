/**
 * ============================================================
 * [核弹系统新增] BuildingsManager — 核反应堆建造/摧毁/查询接口
 * ============================================================
 * 
 * 【新增静态配置字段】
 *   NUCLEAR_REACTOR_NAMES[] — 核反应堆各等级名称
 *   NUCLEAR_REACTOR_BUILD_COST[] — 各等级建造成本系数
 *   NUCLEAR_REACTOR_BUILD_MOVEMENT_COST[] — 各等级建造移动力消耗
 *   NUCLEAR_REACTOR_TECH_LEVEL[] — 各等级科技需求
 *   NUCLEAR_REACTOR_CONSTRUCTION[] — 各等级建造回合数
 * 
 * 【新增方法 (共14个)】
 *   getNuclearReactor_MaxLevel() — 返回最大等级
 *   getNuclearReactor_Name(level) — 返回等级名称
 *   getNuclearReactor_BuildCost(level, provinceID) — 计算建造成本(含已有数量惩罚)
 *   getNuclearReactor_BuildMovementCost(level) — 建造移动力消耗
 *   getNuclearReactor_TechLevel(level) — 科技需求
 *   getNuclearReactor_Construction(level) — 建造回合数
 *   canBuildNuclearReactor(provinceID) — 检查是否可建造
 *   constructNuclearReactor(provinceID, civID) — 发起建造(扣资源+入队列)
 *   buildNuclearReactor(provinceID, civID) — 完成建造(升级+发通知)
 *   destroyNuclearReactor(provinceID, civID) — 摧毁核反应堆
 * 
 * 此文件仅展示核弹系统新增的代码段，标注了在原类中的行号位置。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// === 核弹系统新增: 静态配置常量 (原文件第100-104行附近) ===
// private static final String[] NUCLEAR_REACTOR_NAMES = new String[]{"", "NuclearReactor"};
// private static final float[] NUCLEAR_REACTOR_BUILD_COST = new float[]{0.0f, 0.095f};
// private static final int[] NUCLEAR_REACTOR_BUILD_MOVEMENT_COST = new int[]{0, 38};
// private static final float[] NUCLEAR_REACTOR_TECH_LEVEL = new float[]{0.0f, 0.65f};
// private static final int[] NUCLEAR_REACTOR_CONSTRUCTION = new int[]{0, 12};


// ===== [核弹系统新增] 静态配置 (原文件 L100-104) =====
    private static final String[] NUCLEAR_REACTOR_NAMES = new String[]{"", "NuclearReactor"};
    private static final float[] NUCLEAR_REACTOR_BUILD_COST = new float[]{0.0f, 0.095f};
    private static final int[] NUCLEAR_REACTOR_BUILD_MOVEMENT_COST = new int[]{0, 38};
    private static final float[] NUCLEAR_REACTOR_TECH_LEVEL = new float[]{0.0f, 0.65f};
    private static final int[] NUCLEAR_REACTOR_CONSTRUCTION = new int[]{0, 12};


// ===== [核弹系统新增] destroyNuclearReactor (原文件 L492-497) =====
    protected static final boolean destroyNuclearReactor(int nProvinceID, int nCivID) {
        if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfNuclearReactor() > 0) {
            if (CFG.game.getCiv(nCivID).getMovePoints() >= 4) {
                CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - 4);
                CFG.game.getProvince(nProvinceID).setLevelOfNuclearReactor(0);
                return true;


// ===== [核弹系统新增] 查询方法组 (原文件 L1111-1204) =====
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

