/**
 * ============================================================
 * [核弹系统新增] Province — 核弹系统新增字段与方法
 * ============================================================
 * 
 * 【新增字段】
 *   drawNuclearExplosion — 是否绘制核爆动画
 * 
 * 【新增方法】
 *   setDrawNuclearExplosion(boolean) / getDrawNuclearExplosion()
 *   getLevelOfNuclearReactor() / setLevelOfNuclearReactor(int)
 * 
 * 此文件仅展示核弹系统新增的代码段。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] 核爆动画字段 (原文件 L169) =====
private boolean drawNuclearExplosion;


// ===== [核弹系统新增] 核爆动画getter/setter (原文件 L1699-1704) =====
    protected void setDrawNuclearExplosion(boolean drawNE) {
        this.drawNuclearExplosion = drawNE;
    }

    protected boolean getDrawNuclearExplosion() {
        return this.drawNuclearExplosion;
    }


// ===== [核弹系统新增] 核反应堆等级getter/setter (原文件 L2169-2173) =====
    protected final int getLevelOfNuclearReactor() {
        return this.saveProvinceData.iReactor;
    }

    protected final void setLevelOfNuclearReactor(int iReactor) {
        this.saveProvinceData.iReactor = iReactor;

