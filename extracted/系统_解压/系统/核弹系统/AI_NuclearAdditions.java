/**
 * ============================================================
 * [核弹系统新增] AI — AI回合处理的核弹系统集成
 * ============================================================
 * 新增:
 *   回合开始时扫描所有文明的建造队列，统计在建核反应堆数量
 *   加载存档时从省份数据恢复 iNumOf_NuclearReactors 计数
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] AI回合: 统计建造中的核反应堆 (原文件 L310-311) =====
                if (CFG.game.getCiv((int)i).getConstruction((int)j).constructionType == ConstructionType.NUCLEAR_REACTOR) {
                    ++CFG.game.getCiv((int)i).iNumOf_NuclearReactors;
                    continue;


// ===== [核弹系统新增] 存档恢复: 从省份统计已有核反应堆 (原文件 L394-395) =====
                        if (CFG.game.getProvince(i).getLevelOfNuclearReactor() > 0) {
                            CFG.game.getCiv((int)CFG.game.getProvince((int)i).getCivID()).iNumOf_NuclearReactors += CFG.game.getProvince(i).getLevelOfNuclearReactor();
                            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addSeaAccess_PortProvinces(i);

