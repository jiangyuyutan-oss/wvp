/**
 * ============================================================
 * [核弹系统新增] Turn_NewTurn — 新回合处理核弹系统集成
 * ============================================================
 * 新增:
 *   每回合开头隐藏核攻击菜单 (L50)
 *   每回合对所有文明调用 updateNuclearWeapon() (L185)
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// ===== [核弹系统新增] 回合开始隐藏核攻击菜单 (原文件 L50) =====
        CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);


// ===== [核弹系统新增] 每个文明每回合核武生产 (原文件 L185) =====
                CFG.game.getCiv(i).updateNuclearWeapon();

