/**
 * ============================================================
 * [核弹系统新增] 核反应堆建造数据结构
 * ============================================================
 *
 * 【功能说明】
 * 继承自 Construction_GameData 基类，表示一条建造队列中的
 * 核反应堆建造任务。当建造计时器归零时，onConstructed() 被调用，
 * 触发实际的 buildNuclearReactor()。
 *
 * 【核弹系统新增点】
 * 1. 整个类为核弹系统全新添加
 * 2. 构造函数中 this.constructionType = ConstructionType.NUCLEAR_REACTOR
 * 3. onConstructed() → BuildingsManager.buildNuclearReactor()
 *
 * 【建造流程】
 * 玩家/AI 发起建造 → constructNuclearReactor()
 *   → 创建 Construction_GameData_NuclearReactor 加入建造队列
 *   → 每回合倒计时 nTurns
 *   → 归零时调用 onConstructed()
 *     → BuildingsManager.buildNuclearReactor()
 *       → setLevelOfNuclearReactor(level+1)
 *       → 发送 Message_Bulit_NuclearReactor 通知
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

class Construction_GameData_NuclearReactor extends Construction_GameData {

    protected Construction_GameData_NuclearReactor(int iProvinceID, int iNumOfTurnsLeft) {
        super(iProvinceID, iNumOfTurnsLeft);
        // [核弹系统新增] 标记此建造任务为核反应堆类型
        this.constructionType = ConstructionType.NUCLEAR_REACTOR;
    }

    /**
     * [核弹系统新增] 建造完成回调
     * 校验省份所属文明后，调用 BuildingsManager.buildNuclearReactor() 完成建造
     */
    protected void onConstructed(int nCivID) {
        if (CFG.game.getProvince(this.iProvinceID).getCivID() >= nCivID) {
            // [核弹系统新增] 实际执行核反应堆建造
            BuildingsManager.buildNuclearReactor(this.iProvinceID, nCivID);
        }
    }
}
