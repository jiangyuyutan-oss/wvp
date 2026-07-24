/**
 * ============================================================
 * [核弹系统新增] AI 核反应堆建造决策类
 * ============================================================
 *
 * 从 Age of Civilizations 2 反编译还原 (CFR 0.152)
 * 作者: Łukasz Jakowski
 * 包名: age.of.civilizations2.jakowski.lukasz
 *
 * 【功能说明】
 * AI 在每回合评估是否建造核反应堆。继承自 AI_Build 基类，
 * 实现了核反应堆特有的建造成本计算、省份筛选和优先级评分。
 *
 * 【核弹系统新增点】
 * 1. 整个类 AI_Build_NuclearReactor 为核弹系统全新添加
 * 2. lBuildCost —— 根据当前核反应堆等级动态计算各等级建造成本
 * 3. 筛选条件新增：
 *    - canBuildNuclearReactor() —— BuildingsManager 中的核专项检查
 *    - isInConstruction(NUCLEAR_REACTOR) —— 避免重复建造
 *    - BUILD_NUCLEAR_REACTOR_RECRUITABLE_SCORE —— 核反应堆专用评分权重
 * 4. constructNuclearReactor() —— 触发核反应堆建造入口
 *
 * 【依赖的核系统接口 (在 BuildingsManager 中新增)】
 * - getNuclearReactor_MaxLevel()
 * - getNuclearReactor_BuildCost(level, provinceID)
 * - canBuildNuclearReactor(provinceID)
 * - getLevelOfNuclearReactor()
 * - constructNuclearReactor(provinceID, civID)
 *
 * 【依赖的核系统接口 (在 Civilization 中新增)】
 * - iNumOf_NuclearReactors —— 已有核反应堆数量
 *
 * 【依赖的核系统接口 (在 CivPersonality 中新增)】
 * - BUILD_NUCLEAR_REACTOR —— AI 建造核反应堆的倾向权重
 * - BUILD_NUCLEAR_REACTOR_RECRUITABLE_SCORE —— 征兵人口评分权重
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Build_NuclearReactor extends AI_Build {

    /**
     * [核弹系统新增] 各等级核反应堆的建造成本列表
     */
    private List<Integer> lBuildCost = new ArrayList<Integer>();

    protected AI_Build_NuclearReactor(int nCivID, long nMoney) {
        super(nCivID, nMoney);
        try {
            int i;
            // [核弹系统新增] 按核反应堆各等级初始化建造成本
            for (i = 0; i < BuildingsManager.getNuclearReactor_MaxLevel(); ++i) {
                this.lBuildCost.add(BuildingsManager.getNuclearReactor_BuildCost(
                    i + 1,
                    CFG.game.getCiv(nCivID).getProvinceID(0)));
                this.lProvincesToBuild.add(new ArrayList());
            }
            if (nMoney >= (long) this.lBuildCost.get(0).intValue()) {
                for (i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    int provID = CFG.game.getCiv(nCivID).getProvinceID(i);
                    // [核弹系统新增] 核反应堆建造前的多重条件检查
                    if (CFG.game.getProvince(provID).isOccupied()
                        || !(CFG.game.getProvince(provID).getProvinceStability()
                             > CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MIN_STABILITY)
                        || !(CFG.game.getProvince(provID).getRevolutionaryRisk()
                             <= CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MAX_REV_RISK)
                        // [核弹系统新增] 检查省份是否允许建造核反应堆
                        || !BuildingsManager.canBuildNuclearReactor(provID)
                        // [核弹系统新增] 检查是否已在建造核反应堆 (使用 NUCLEAR_REACTOR 枚举)
                        || CFG.game.getCiv(nCivID).isInConstruction(provID, ConstructionType.NUCLEAR_REACTOR) != 0)
                        continue;
                    try {
                        if (nMoney < (long) this.lBuildCost.get(
                                CFG.game.getProvince(provID).getLevelOfNuclearReactor()).intValue())
                            continue;
                        ((List) this.lProvincesToBuild.get(
                                CFG.game.getProvince(provID).getLevelOfNuclearReactor()))
                            .add(provID);
                        ++this.iProvincesToBuild_NumOfElements;
                        this.iMaxDangerLevel = Math.max(this.iMaxDangerLevel,
                                CFG.game.getProvince(provID).getDangerLevel());
                        continue;
                    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        // empty catch block
                    }
                }
            }
        } catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack((Throwable) ex);
        }
    }

    /**
     * [核弹系统新增] 获取已建造核反应堆数量
     */
    protected int getNumOfAlreadyBuilt(int nCivID) {
        return CFG.game.getCiv(nCivID).iNumOf_NuclearReactors;
    }

    protected boolean build(int nCivID, int iteration, boolean out) {
        int j;
        int i;
        int iBestProvinceID = -1;
        float iBestProvinceID_Score = 0.0f;
        int maxRecruitablePopulation = 1;
        for (i = this.lProvincesToBuild.size() - 1; i >= 0; --i) {
            for (j = ((List) this.lProvincesToBuild.get(i)).size() - 1; j >= 0; --j) {
                if (CFG.gameAction.getRecruitableArmy(
                        ((Integer) ((List) this.lProvincesToBuild.get(i)).get(j)).intValue(),
                        nCivID) <= maxRecruitablePopulation)
                    continue;
                maxRecruitablePopulation = CFG.gameAction.getRecruitableArmy(
                        ((Integer) ((List) this.lProvincesToBuild.get(i)).get(j)).intValue(),
                        nCivID);
            }
        }
        for (i = this.lProvincesToBuild.size() - 1; i >= 0; --i) {
            for (j = ((List) this.lProvincesToBuild.get(i)).size() - 1; j >= 0; --j) {
                if (iBestProvinceID < 0) {
                    iBestProvinceID = (Integer) ((List) this.lProvincesToBuild.get(i)).get(j);
                    iBestProvinceID_Score = this.getProvinceBuildScore(
                            nCivID, iBestProvinceID, maxRecruitablePopulation);
                    continue;
                }
                if (!(this.getProvinceBuildScore(nCivID,
                        (Integer) ((List) this.lProvincesToBuild.get(i)).get(j),
                        maxRecruitablePopulation) > iBestProvinceID_Score))
                    continue;
                iBestProvinceID = (Integer) ((List) this.lProvincesToBuild.get(i)).get(j);
                iBestProvinceID_Score = this.getProvinceBuildScore(
                        nCivID, iBestProvinceID, maxRecruitablePopulation);
            }
        }
        // [核弹系统新增] 选出最优省份后执行核反应堆建造
        if (iBestProvinceID >= 0
            && BuildingsManager.constructNuclearReactor(iBestProvinceID, nCivID)) {
            out = true;
        }
        return out;
    }

    /**
     * [核弹系统新增] 核反应堆建造优先级评分算法
     * 综合考虑人口、稳定性、危险等级、征兵人口等因素
     */
    protected float getProvinceBuildScore(int nCivID, int nProvinceID, int maxRecruitablePopulation) {
        // [核弹系统新增] BUILD_NUCLEAR_REACTOR_RECRUITABLE_SCORE 是核反应堆专用的征兵权重
        return (float) CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation()
            * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE
                + CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE
                    * CFG.game.getProvince(nProvinceID).getProvinceStability())
            * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_DANGER_SCORE
                * (float) CFG.game.getProvince(nProvinceID).getDangerLevel()
                / (float) this.iMaxDangerLevel)
            * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_NUCLEAR_REACTOR_RECRUITABLE_SCORE
                + CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_NUCLEAR_REACTOR_RECRUITABLE_SCORE
                    * (float) CFG.gameAction.getRecruitableArmy(nProvinceID, nCivID)
                    / (float) maxRecruitablePopulation)
            * (1.0f - CFG.game.getProvince(nProvinceID).getRevolutionaryRisk());
    }
}
