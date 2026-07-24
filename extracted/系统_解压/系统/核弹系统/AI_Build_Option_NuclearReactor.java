/**
 * ============================================================
 * [核弹系统新增] AI 核反应堆建造选项评分
 * ============================================================
 *
 * 【功能说明】
 * AI 在每回合决定建造优先级时，调用此类的 getScore() 对"建造核反应堆"
 * 这一选项进行评估。评分越高，AI 越倾向于建造核反应堆。
 *
 * 【核弹系统新增点】
 * 1. 整个类 AI_Build_Option_NuclearReactor 为核弹系统全新添加
 * 2. getScore() —— 基于 civPersonality.BUILD_NUCLEAR_REACTOR 性格参数计算优先级
 * 3. 核反应堆密度惩罚：已有数量越多，评分越低
 * 4. getData() —— 返回 AI_Build_NuclearReactor 实例执行实际建造
 *
 * 【评分公式】
 * score = BUILD_NUCLEAR_REACTOR * (1 - iNumOf_NuclearReactors / (numProvinces * maxLevel))
 *   - BUILD_NUCLEAR_REACTOR: AI 性格中的核建造倾向 (越大越激进)
 *   - 当核反应堆已有数量接近上限时，评分趋近于 0
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

class AI_Build_Option_NuclearReactor extends AI_Build_Option {

    AI_Build_Option_NuclearReactor() {
    }

    /**
     * [核弹系统新增] 计算核反应堆建造的 AI 优先级评分
     * 基于文明性格参数 BUILD_NUCLEAR_REACTOR 和已建造密度
     */
    protected float getScore(int nCivID) {
        // [核弹系统新增] BUILD_NUCLEAR_REACTOR 是 CivPersonality 中核建造专用的性格权重
        return CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_NUCLEAR_REACTOR
            * (1.0f - (float) (CFG.game.getCiv(nCivID).iNumOf_NuclearReactors
                / Math.max(CFG.game.getCiv(nCivID).getNumOfProvinces()
                    * BuildingsManager.getNuclearReactor_MaxLevel(), 1)));
    }

    /**
     * [核弹系统新增] 创建核反应堆建造任务实例
     */
    protected AI_Build getData(int nCivID) {
        return new AI_Build_NuclearReactor(nCivID, this.getMoney(nCivID));
    }
}
