/**
 * ============================================================
 * [核弹系统新增] Commands — 核弹系统控制台作弊命令
 * ============================================================
 * 新增命令:
 *   nuclearweapon — 为当前文明增加500枚核武器
 *   setnuclearweapon [数量] — 设置目标省份所属文明的核武器数量
 *   nuclearinfo — 打印当前选中省份所属文明的核武器与资源信息
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// ===== [核弹系统新增] 核弹作弊命令组 (原文件 L592-611) =====
                if (tempCommand[0].equals("nuclearweapon")) {
                    CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setNuclearWeapons(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNuclearWeapons() + 500);
                    Commands.addMessage(Commands.cheatMess() + CFG.langManager.get("NuclearWeapon") + ": +" + 500);
                    Commands.addMessage("");
                    CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                    CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    return;
                }
                if (tempCommand[0].equals("setnuclearweapon")) {
                    CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).setNuclearWeapons(Integer.parseInt(tempCommand[1]));
                    Commands.addMessage(Commands.cheatMess() + CFG.langManager.get("NuclearWeapon") + ": " + tempCommand[1]);
                    Commands.addMessage("");
                    CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                    CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    return;
                }
                if (tempCommand[0].equals("nuclearinfo")) {
                    Commands.addMessage(Commands.cheatMess() + "NuclearWeapon: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getNuclearWeapons() + " Gold: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getMoney() + " MovePoints: " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getMovePoints());
                    Commands.addMessage("");
                    CFG.toast.setInView(Commands.cheatMess() + CFG.langManager.get("nuclearweapon"));
                    return;

