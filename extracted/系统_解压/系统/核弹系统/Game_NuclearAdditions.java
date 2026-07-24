/**
 * ============================================================
 * [核弹系统新增] Game — 游戏交互层核弹系统集成
 * ============================================================
 * 新增核攻击按钮显示/隐藏逻辑，基于当前选中的省份和科技等级判断。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;

// ===== [核弹系统新增] 省份点击: 控制核攻击按钮显隐 (原文件 L7164-7192) =====
                            CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                        } else if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() == 0 && Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
                            if (CFG.gameAction.canColonizieNeutral_Tech(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                } else {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                }
                            } else {
                                CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                                if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                } else {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                }
                            }
                        } else {
                            CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(1)) {
                                CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(true);
                            }

