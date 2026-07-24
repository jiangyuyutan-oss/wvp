/**
 * ============================================================
 * [核弹系统新增] DiplomacyManager — 核攻击外交成本
 * ============================================================
 * 新增方法: getNuclearAttackCost(provinceID, civID)
 * 计算对目标省份发动核攻击所需的外交/金币成本
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// ===== [核弹系统新增] 核攻击成本计算 (原文件 L2484) =====
    public static int getNuclearAttackCost(int iProvinceID, int civID) {
        return 50000 + DiplomacyManager.getColonizeCost(iProvinceID, civID) / 2;
    }
}
