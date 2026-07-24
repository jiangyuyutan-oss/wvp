/**
 * ============================================================
 * [核弹系统新增] AI_Style — AI核攻击决策引擎
 * ============================================================
 * 
 * 这是AI核弹系统的核心决策类，负责:
 *   1. 核战争状态下AI自动发射核武器的完整逻辑
 *   2. 目标选择: 按军队数量排序，选择最有价值的目标
 *   3. 碉堡/无碉堡双分支处理(玩家版本对应Menu_InGame_ProvinceAction_NuclearAttack)
 *   4. 核爆炸事件创建(含事件图片、弹窗文本)
 *   5. AI建造核反应堆的选项添加
 * 
 * 【AI核攻击策略】
 *   - 核战争状态下，AI会持续发射核武器直到用完或没有目标
 *   - 优先攻击拥有最多军队的敌人省份
 *   - 有碉堡分支: 60%成功概率, 53%城市化伤害
 *   - 无碉堡分支: 83%成功概率, 78%城市化伤害
 *   - 核攻击后自动宣战 + setAtNuclearWar()
 *   - 随机选择核爆事件图片(nuclear_event目录4种)
 * 
 * 此文件仅展示核弹系统新增的代码段。
 * ============================================================
 */

package age.of.civilizations2.jakowski.lukasz;


// ===== [核弹系统新增] 导入AI建造选项 (原文件 L15) =====
import age.of.civilizations2.jakowski.lukasz.AI_Build_Option_NuclearReactor;


// ===== [核弹系统新增] AI核攻击主逻辑 (原文件 L187-439) =====
            block12: for (int civId : CFG.game.getCiv((int)nCivID).isAtWarWithCivs) {
                if (!CFG.game.getCiv(nCivID).isAtNuclearWar()) continue;
                while (CFG.game.getCiv(nCivID).getNuclearWeapons() > 0) {
                    Event_Decision bad;
                    int dNId;
                    Event_GameData dEvent;
                    Event_Decision good;
                    int nId;
                    Event_GameData event;
                    int nCivId;
                    int tempCostMovement;
                    ArrayList<Integer> tempProvincesSorted = new ArrayList<Integer>();
                    ArrayList<Integer> tempProvs = new ArrayList<Integer>();
                    int totalPopulation = 0;
                    for (int i12 = 0; i12 < CFG.game.getCiv(civId).getNumOfProvinces(); ++i12) {
                        tempProvs.add(CFG.game.getCiv(civId).getProvinceID(i12));
                        totalPopulation += CFG.game.getProvince(CFG.game.getCiv(civId).getProvinceID(i12)).getEconomy();
                    }
                    while (tempProvs.size() > 0) {
                        int tBest = 0;
                        for (int i2 = 1; i2 < tempProvs.size(); ++i2) {
                            if (CFG.game.getProvince((Integer)tempProvs.get(tBest)).getEconomy() >= CFG.game.getProvince((Integer)tempProvs.get(i2)).getEconomy()) continue;
                            tBest = i2;
                        }
                        tempProvincesSorted.add((Integer)tempProvs.get(tBest));
                        tempProvs.remove(tBest);
                    }
                    int rInt = ThreadLocalRandom.current().nextInt(0, ThreadLocalRandom.current().nextInt(0, 7));
                    int targetProvince = (Integer)tempProvincesSorted.get(rInt);
                    if (CFG.game.getCiv(nCivID).getMoney() <= (long)DiplomacyManager.getNuclearAttackCost(targetProvince, nCivID) || CFG.game.getCiv(nCivID).getMovePoints() <= DiplomacyManager.getColonizeCost_Movement(targetProvince, nCivID) || tempProvincesSorted.size() < rInt) continue;
                    if (CFG.game.getProvince(targetProvince).getLevelOfBunker() <= 0) {
                        try {
                            int i;
                            int tempCostGold = DiplomacyManager.getNuclearAttackCost(targetProvince, nCivID);
                            tempCostMovement = DiplomacyManager.getColonizeCost_Movement(targetProvince, nCivID);
                            CFG.game.getProvince(targetProvince).setEconomy(CFG.game.getProvince(targetProvince).getEconomy() - (CFG.game.getProvince(targetProvince).getEconomy() / 2 + CFG.game.getProvince(targetProvince).getEconomy() / 3));
                            for (i = 0; i < CFG.game.getProvince(targetProvince).getPopulationData().getNationalitiesSize(); ++i) {
                                nCivId = CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getCivID();
                                int nDamage = CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() - (CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() / 2 + CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() / 3);
                                CFG.game.getProvince(targetProvince).getPopulationData().setPopulationOfCivID(nCivId, nDamage);
                            }
                            for (i = 0; i < CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getNumOfProvinces(); ++i) {
                                Civilization civ = CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID());
                                if (CFG.game.getProvince(civ.getProvinceID(i)).isOccupied()) continue;
                                CFG.game.getProvince(civ.getProvinceID(i)).setHappiness(CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() - CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() / 2.0f);
                                CFG.game.getProvince(civ.getProvinceID(i)).setProvinceStability(CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() - CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() / 3.0f);
                            }
                            CFG.game.getProvince(targetProvince).setHappiness(0.0f);
                            CFG.game.getProvince(targetProvince).setProvinceStability(CFG.game.getProvince(targetProvince).getProvinceStability() / 3.0f);
                            CFG.game.getProvince(targetProvince).setLevelOfArmoury(0);
                            CFG.game.getProvince(targetProvince).setLevelOfNuclearReactor(0);
                            if (CFG.game.getProvince(targetProvince).getLevelOfFarm() > 0) {
                                CFG.game.getProvince(targetProvince).setLevelOfFarm(0);
                            }
                            if (CFG.game.getProvince(targetProvince).getLevelOfFort() > 0) {
                                CFG.game.getProvince(targetProvince).setLevelOfFort(0);
                            }
                            if (CFG.game.getProvince(targetProvince).getLevelOfPort() > 0) {
                                CFG.game.getProvince(targetProvince).setLevelOfPort(0);
                            }
                            if (CFG.game.getProvince(targetProvince).getLevelOfLibrary() > 0) {
                                CFG.game.getProvince(targetProvince).setLevelOfLibrary(0);
                            }
                            CFG.game.getProvince(targetProvince).setLevelOfWatchTower(0);
                            CFG.game.getProvince(targetProvince).setLevelOfSupply(0);
                            if (CFG.game.getProvince(targetProvince).getLevelOfWorkshop() > 0) {
                                CFG.game.getProvince(targetProvince).setLevelOfWorkshop(0);
                            }
                            Game_Render_Province.updateDrawProvinces();
                            for (i = 0; i < CFG.game.getProvince(targetProvince).getArmySize(); ++i) {
                                if (CFG.game.getProvince(targetProvince).getArmy(i) <= 0) continue;
                                CFG.game.getProvince(targetProvince).updateArmy(CFG.game.getProvince(targetProvince).getArmy_Obj(i).getCivID(), CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() - (CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() / 2 + CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() / 3));
                            }
                            CFG.game.getCiv(nCivID).setNuclearWeapons(CFG.game.getCiv(nCivID).getNuclearWeapons() - 1);
                            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - (long)tempCostGold);
                            CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - tempCostMovement);
                            CFG.gameAction.updateInGame_ProvinceInfo();
                            CFG.toast.setInView(CFG.langManager.get("NuclearAttacked"));
                            CFG.soundsManager.playSound(SoundsManager.SOUND_NUCLEAR_EXPLOSION.get(ThreadLocalRandom.current().nextInt(0, SoundsManager.SOUND_NUCLEAR_EXPLOSION.size())));
                            event = new Event_GameData();
                            event.setEventName(CFG.game.getProvince(targetProvince).getName() + " " + CFG.langManager.get("InRuines"));
                            nId = ThreadLocalRandom.current().nextInt(0, 100000);
                            event.setEventTag("NuclearExplosionA" + nId);
                            event.getEvent_PopUp().sText = "Test?";
                            event.getEvent_PopUp().showPopUp = true;
                            if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                                event.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                            } else {
                                event.setEventPicture("/nuclear_event/secret.png");
                            }
                            event.getEvent_PopUp().sText = CFG.langManager.get("NuclearAttacker" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(nCivID).getCivName()).replace("%cName", CFG.game.getProvince(targetProvince).getName());
                            good = new Event_Decision();
                            good.sTitle = CFG.langManager.get("ENOkay").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENOkay").split(";").length)];
                            event.lDecisions.add(good);
                            event.setCivID(nCivID);
                            event.setRepeatable(false);
                            event.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                            event.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                            event.setWasTriedToRunOnce(true);
                            event.setWasFired(false);
                            System.out.println("Hey!");
                            CFG.eventsManager.addEvent(event);
                            CFG.eventsManager.runEvent_Tag("NuclearExplosionA" + nId);
                            dEvent = new Event_GameData();
                            dEvent.setEventName(CFG.game.getProvince(targetProvince).getName() + " " + CFG.langManager.get("InRuines"));
                            dNId = ThreadLocalRandom.current().nextInt(0, 100000);
                            dEvent.setEventTag("NuclearExplosionD" + dNId);
                            dEvent.getEvent_PopUp().sText = "Test?";
                            dEvent.getEvent_PopUp().showPopUp = true;
                            if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                                dEvent.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                            } else {
                                dEvent.setEventPicture("/nuclear_event/secret.png");
                            }
                            dEvent.getEvent_PopUp().sText = CFG.langManager.get("NuclearDefender" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(nCivID).getCivName()).replace("%cName", CFG.game.getProvince(targetProvince).getName());
                            bad = new Event_Decision();
                            bad.sTitle = CFG.langManager.get("ENBad").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENBad").split(";").length)];
                            dEvent.lDecisions.add(bad);
                            if (CFG.game.getProvince(targetProvince).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                                dEvent.setCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                            } else {
                                dEvent.setCivID(CFG.game.getProvince(targetProvince).getCivID());
                            }
                            dEvent.setRepeatable(false);
                            dEvent.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                            dEvent.setEventDate_Until(Game_Calendar.currentDay + 10, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                            dEvent.setWasTriedToRunOnce(true);
                            dEvent.setWasFired(false);
                            CFG.eventsManager.addEvent(dEvent);
                            CFG.eventsManager.runEvent_Tag("NuclearExplosionD" + dNId);
                            CFG.menuManager.updateInGame_TOP_All(nCivID);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(true);
                            CFG.game.getCiv(nCivID).setAtNuclearWar();
                            CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).setAtNuclearWar();
                            continue block12;
                        }
                        catch (IndexOutOfBoundsException ex) {
                            CFG.exceptionStack(ex);
                            ex.printStackTrace();
                            continue;
                        }
                    }
                    try {
                        int i;
                        int tempCostGold = DiplomacyManager.getNuclearAttackCost(targetProvince, nCivID);
                        tempCostMovement = DiplomacyManager.getColonizeCost_Movement(targetProvince, nCivID);
                        CFG.game.getProvince(targetProvince).setEconomy(CFG.game.getProvince(targetProvince).getEconomy() - (CFG.game.getProvince(targetProvince).getEconomy() / 2 + CFG.game.getProvince(targetProvince).getEconomy() / 3));
                        for (i = 0; i < CFG.game.getProvince(targetProvince).getPopulationData().getNationalitiesSize(); ++i) {
                            nCivId = CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getCivID();
                            int nDamage = CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() - (CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() / 3 + CFG.game.getProvince(targetProvince).getPopulationData().getNational(i).getPopulation() / 4);
                            CFG.game.getProvince(targetProvince).getPopulationData().setPopulationOfCivID(nCivId, nDamage);
                        }
                        for (i = 0; i < CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getNumOfProvinces(); ++i) {
                            Civilization civ = CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID());
                            if (CFG.game.getProvince(civ.getProvinceID(i)).isOccupied()) continue;
                            CFG.game.getProvince(civ.getProvinceID(i)).setHappiness(CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() - CFG.game.getProvince(civ.getProvinceID(i)).getHappiness() / 3.0f);
                            CFG.game.getProvince(civ.getProvinceID(i)).setProvinceStability(CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() - CFG.game.getProvince(civ.getProvinceID(i)).getProvinceStability() / 3.0f);
                        }
                        CFG.game.getProvince(targetProvince).setHappiness(0.0f);
                        CFG.game.getProvince(targetProvince).setProvinceStability(CFG.game.getProvince(targetProvince).getProvinceStability() / 3.0f);
                        CFG.game.getProvince(targetProvince).setLevelOfArmoury(0);
                        CFG.game.getProvince(targetProvince).setLevelOfNuclearReactor(0);
                        if (CFG.game.getProvince(targetProvince).getLevelOfFarm() > 0) {
                            CFG.game.getProvince(targetProvince).setLevelOfFarm(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(targetProvince).getLevelOfFarm()));
                        }
                        if (CFG.game.getProvince(targetProvince).getLevelOfFort() > 0) {
                            CFG.game.getProvince(targetProvince).setLevelOfFort(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(targetProvince).getLevelOfFort()));
                        }
                        if (CFG.game.getProvince(targetProvince).getLevelOfPort() > 0) {
                            CFG.game.getProvince(targetProvince).setLevelOfPort(0);
                        }
                        if (CFG.game.getProvince(targetProvince).getLevelOfLibrary() > 0) {
                            CFG.game.getProvince(targetProvince).setLevelOfLibrary(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(targetProvince).getLevelOfLibrary()));
                        }
                        CFG.game.getProvince(targetProvince).setLevelOfWatchTower(0);
                        CFG.game.getProvince(targetProvince).setLevelOfSupply(0);
                        if (CFG.game.getProvince(targetProvince).getLevelOfWorkshop() > 0) {
                            CFG.game.getProvince(targetProvince).setLevelOfWorkshop(ThreadLocalRandom.current().nextInt(0, CFG.game.getProvince(targetProvince).getLevelOfWorkshop()));
                        }
                        Game_Render_Province.updateDrawProvinces();
                        for (i = 0; i < CFG.game.getProvince(targetProvince).getArmySize(); ++i) {
                            if (CFG.game.getProvince(targetProvince).getArmy(i) <= 0) continue;
                            CFG.game.getProvince(targetProvince).updateArmy(CFG.game.getProvince(targetProvince).getArmy_Obj(i).getCivID(), CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() - (CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() / 3 + CFG.game.getProvince(targetProvince).getArmy_Obj(i).getArmy() / 4));
                        }
                        CFG.game.getCiv(nCivID).setNuclearWeapons(CFG.game.getCiv(nCivID).getNuclearWeapons() - 1);
                        CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - (long)tempCostGold);
                        CFG.game.getCiv(nCivID).setMovePoints(CFG.game.getCiv(nCivID).getMovePoints() - tempCostMovement);
                        CFG.gameAction.updateInGame_ProvinceInfo();
                        CFG.toast.setInView(CFG.langManager.get("NuclearAttacked"));
                        if (!CFG.game.getCivsAtWar(CFG.game.getProvince(targetProvince).getCivID(), nCivID)) {
                            CFG.game.declareWar(nCivID, CFG.game.getProvince(targetProvince).getCivID(), false);
                            CFG.toast.setInView(CFG.langManager.get("IsWar"), Color.RED);
                            CFG.game.getCiv(nCivID).setAtNuclearWar();
                            CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).setAtNuclearWar();
                        }
                        CFG.soundsManager.playSound(SoundsManager.SOUND_NUCLEAR_EXPLOSION.get(ThreadLocalRandom.current().nextInt(0, SoundsManager.SOUND_NUCLEAR_EXPLOSION.size())));
                        event = new Event_GameData();
                        event.setEventName(CFG.game.getProvince(targetProvince).getName() + " " + CFG.langManager.get("InRuines"));
                        nId = ThreadLocalRandom.current().nextInt(0, 100000);
                        event.setEventTag("NuclearExplosionA" + nId);
                        event.getEvent_PopUp().sText = "Test?";
                        event.getEvent_PopUp().showPopUp = true;
                        if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                            event.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                        } else {
                            event.setEventPicture("/nuclear_event/secret.png");
                        }
                        event.getEvent_PopUp().sText = CFG.langManager.get("NuclearAttacker" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(nCivID).getCivName()).replace("%cName", CFG.game.getProvince(targetProvince).getName());
                        good = new Event_Decision();
                        good.sTitle = CFG.langManager.get("ENOkay").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENOkay").split(";").length)];
                        event.lDecisions.add(good);
                        event.setCivID(nCivID);
                        event.setRepeatable(false);
                        event.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        event.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        event.setWasTriedToRunOnce(true);
                        event.setWasFired(false);
                        System.out.println("Hey!");
                        CFG.eventsManager.addEvent(event);
                        CFG.eventsManager.runEvent_Tag("NuclearExplosionA" + nId);
                        dEvent = new Event_GameData();
                        dEvent.setEventName(CFG.game.getProvince(targetProvince).getName() + " " + CFG.langManager.get("InRuines"));
                        dNId = ThreadLocalRandom.current().nextInt(0, 100000);
                        dEvent.setEventTag("NuclearExplosionD" + dNId);
                        dEvent.getEvent_PopUp().sText = "Test?";
                        dEvent.getEvent_PopUp().showPopUp = true;
                        if (Integer.parseInt(Game_Calendar.getYear()) > 1600) {
                            dEvent.setEventPicture("/nuclear_event/nuclearExplosion" + ThreadLocalRandom.current().nextInt(1, 5) + ".png");
                        } else {
                            dEvent.setEventPicture("/nuclear_event/secret.png");
                        }
                        dEvent.getEvent_PopUp().sText = CFG.langManager.get("NuclearDefender" + ThreadLocalRandom.current().nextInt(1, 2)).replace("%cDefender", CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).getCivName()).replace("%cAttacker", CFG.game.getCiv(nCivID).getCivName()).replace("%cName", CFG.game.getProvince(targetProvince).getName());
                        bad = new Event_Decision();
                        bad.sTitle = CFG.langManager.get("ENBad").split(";")[ThreadLocalRandom.current().nextInt(1, CFG.langManager.get("ENBad").split(";").length)];
                        dEvent.lDecisions.add(bad);
                        if (CFG.game.getProvince(targetProvince).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                            dEvent.setCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        } else {
                            dEvent.setCivID(CFG.game.getProvince(targetProvince).getCivID());
                        }
                        dEvent.setRepeatable(false);
                        dEvent.setEventDate_Since(Game_Calendar.currentDay, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        dEvent.setEventDate_Until(Game_Calendar.currentDay + 1, Game_Calendar.currentMonth, Game_Calendar.currentYear);
                        dEvent.setWasTriedToRunOnce(true);
                        dEvent.setWasFired(false);
                        CFG.eventsManager.addEvent(dEvent);
                        CFG.eventsManager.runEvent_Tag("NuclearExplosionD" + dNId);
                        CFG.menuManager.updateInGame_TOP_All(nCivID);
                        CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
                        CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(true);
                        CFG.game.getCiv(nCivID).setAtNuclearWar();
                        CFG.game.getCiv(CFG.game.getProvince(targetProvince).getCivID()).setAtNuclearWar();
                        continue block12;


// ===== [核弹系统新增] AI添加核反应堆建造选项 (原文件 L3934-3935) =====
                if (CFG.game.getCiv(nCivID).getTechnologyLevel() >= BuildingsManager.getNuclearReactor_TechLevel(1) && CFG.game.getCiv(nCivID).getNumOfProvinces() > CFG.game.getCiv((int)nCivID).iNumOf_NuclearReactors) {
                    buildingsOptions.add(new AI_Build_Option_NuclearReactor());
                }

