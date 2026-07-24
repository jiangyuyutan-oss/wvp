// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import com.badlogic.gdx.Gdx;
import java.util.List;

class Turn_NewTurn extends Thread
{
    private static long tempTime;
    private static long tempTimeTotal;
    protected static float ageRiskModifier;
    protected static float ageDevMod;
    protected static List<PopulationGrowth> tempCivs;
    protected static List<Float> happinessChange_ByTaxation;
    protected static List<Float> happinessChange_ByTaxation_Occupied;
    protected static List<Float> goodsUpdate;
    protected static List<Float> devUpdate;
    protected static List<Float> ecoUpdate;
    
    @Override
    public void run() {
        Gdx.app.log("Turn_NewTurn", "Turn_NewTurn...");
        doAction();
        Gdx.app.log("Turn_NewTurn", "Turn_NewTurn END");
    }
    
    protected static final void checkOccupiedProvincesIfAreAtWar() {
        if (Game_Calendar.TURN_ID % 10 == 0) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (!CFG.game.getProvince(i).getSeaProvince() && CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getProvince(i).isOccupied() && CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getIdeologyID() != CFG.ideologiesManager.REBELS_ID && !CFG.game.getCivsAtWar(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(i).getTrueOwnerOfProvince())) {
                    CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_ProvincesOccupiedNotAtWar_LostControl(CFG.game.getProvince(i).getTrueOwnerOfProvince(), i));
                    final int tempArmy0 = CFG.game.getProvince(i).getArmy(0);
                    final int tempCiv0 = CFG.game.getProvince(i).getCivID();
                    final int tempArmyNewOwner = CFG.game.getProvince(i).getArmyCivID(CFG.game.getProvince(i).getTrueOwnerOfProvince());
                    CFG.game.getProvince(i).updateArmy(0);
                    CFG.game.getProvince(i).setCivID(CFG.game.getProvince(i).getTrueOwnerOfProvince(), false);
                    CFG.game.getProvince(i).updateArmy(tempCiv0, tempArmy0);
                    CFG.game.getProvince(i).updateArmy(CFG.game.getProvince(i).getTrueOwnerOfProvince(), tempArmyNewOwner);
                    final List<Integer> tempCivsLostAccess = new ArrayList<Integer>();
                    for (int j = 0; j < CFG.game.getProvince(i).getCivsSize(); ++j) {
                        tempCivsLostAccess.add(CFG.game.getProvince(i).getCivID(j));
                    }
                    for (int j = 0; j < tempCivsLostAccess.size(); ++j) {
                        if (CFG.game.getCiv(tempCivsLostAccess.get(j)).getPuppetOfCivID() != CFG.game.getProvince(i).getTrueOwnerOfProvince() && CFG.game.getCiv(CFG.game.getProvince(i).getTrueOwnerOfProvince()).getPuppetOfCivID() != tempCivsLostAccess.get(j) && (CFG.game.getCiv(tempCivsLostAccess.get(j)).getAllianceID() <= 0 || CFG.game.getCiv(tempCivsLostAccess.get(j)).getAllianceID() != CFG.game.getCiv(CFG.game.getProvince(i).getTrueOwnerOfProvince()).getAllianceID()) && CFG.game.getMilitaryAccess(tempCivsLostAccess.get(j), CFG.game.getProvince(i).getTrueOwnerOfProvince()) <= 0) {
                            CFG.gameAction.accessLost_MoveArmyToClosetsProvince(tempCivsLostAccess.get(j), i);
                        }
                    }
                }
            }
        }
    }
    
    protected static final void doAction() {
        try {
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            CFG.menuManager.setVisible_InGame_ProvinceAction_NuclearAttack(false);
            CFG.game_NextTurnUpdate.updateCivs_Money();
            Gdx.app.log("AoC", "STA41MON: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA41MON: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).runFestivals();
                CFG.game.getCiv(i).runInvests_Development();
                CFG.game.getCiv(i).runInvests();
                CFG.game.getCiv(i).runAssimilates();
                CFG.game.getCiv(i).runWarReparations();
            }
            Gdx.app.log("AoC", "STA1: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA1: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            CFG.plagueManager.runPlagues();
            checkOccupiedProvincesIfAreAtWar();
            Gdx.app.log("AoC", "PLAGUES: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("PLAGUES: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            Gdx.app.log("AoC", "STA1: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA1: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            updateGameData();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.updateNextTurn(i);
            }
            Gdx.app.log("AoC", "STA3: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA3: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            CFG.gameAction.updateCivsMovementPoints();
            Gdx.app.log("AoC", "STA41MOVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA41MOVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            // [预备役系统新增] 每回合更新预备役
            CFG.game_NextTurnUpdate.updateCivs_Reserves();
            CFG.gameAction.updateCivsDiplomacyPoints();
            Gdx.app.log("AoC", "STA41: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA41: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                for (int j = CFG.game.getCiv(i).lOpt_DefensivePact.size() - 1; j >= 0; --j) {
                    CFG.game.getCiv(i).setDiplomacyPoints(CFG.game.getCiv(i).getDiplomacyPoints() - 3);
                    CFG.game.getCiv(CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1).setDiplomacyPoints(CFG.game.getCiv(CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1).getDiplomacyPoints() - 3);
                    if (CFG.game.getDefensivePact(i, CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1) == 1) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_DefensivePact_Expired(CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1));
                        CFG.game.getCiv(CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_DefensivePact_Expired(i));
                    }
                    CFG.game.setDefensivePact(i, CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1, CFG.game.getDefensivePact(i, CFG.game.getCiv(i).lOpt_DefensivePact.get(j) + i + 1) - 1);
                }
                for (int j = CFG.game.getCiv(i).lOpt_NonAggressionPact.size() - 1; j >= 0; --j) {
                    CFG.game.getCiv(i).setDiplomacyPoints(CFG.game.getCiv(i).getDiplomacyPoints() - 2);
                    CFG.game.getCiv(CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1).setDiplomacyPoints(CFG.game.getCiv(CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1).getDiplomacyPoints() - 2);
                    if (CFG.game.getCivNonAggressionPact(i, CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1) == 1) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_NonAggressionPact_Expired(CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1));
                        CFG.game.getCiv(CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_NonAggressionPact_Expired(i));
                    }
                    CFG.game.setCivNonAggressionPact(i, CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1, CFG.game.getCivNonAggressionPact(i, CFG.game.getCiv(i).lOpt_NonAggressionPact.get(j) + i + 1) - 1);
                }
                for (int j = CFG.game.getCiv(i).lOpt_Guarantee.size() - 1; j >= 0; --j) {
                    CFG.game.getCiv(i).setDiplomacyPoints(CFG.game.getCiv(i).getDiplomacyPoints() - 1);
                    CFG.game.getCiv(CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1).setDiplomacyPoints(CFG.game.getCiv(CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1).getDiplomacyPoints() - 1);
                    if (CFG.game.getGuarantee(i, CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1) == 1) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_IndependenceFrom_Expired(CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1));
                        CFG.game.getCiv(CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Independence_Expired(i));
                    }
                    CFG.game.setGuarantee(i, CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1, CFG.game.getGuarantee(i, CFG.game.getCiv(i).lOpt_Guarantee.get(j) + 1) - 1);
                }
                for (int j = CFG.game.getCiv(i).lOpt_MilitirayAccess.size() - 1; j >= 0; --j) {
                    CFG.game.getCiv(i).setDiplomacyPoints(CFG.game.getCiv(i).getDiplomacyPoints() - 1);
                    CFG.game.getCiv(CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1).setDiplomacyPoints(CFG.game.getCiv(CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1).getDiplomacyPoints() - 1);
                    if (CFG.game.getMilitaryAccess(i, CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1) == 1) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_MilitaryAccess_Expired(CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1));
                        CFG.gameAction.accessLost_UpdateArmies(CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1, i);
                    }
                    else if (CFG.game.getMilitaryAccess(i, CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1) < 4) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_MilitaryAccess_ExpireSoon(CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1, CFG.game.getMilitaryAccess(i, CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1) - 1));
                    }
                    CFG.game.setMilitaryAccess(i, CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1, CFG.game.getMilitaryAccess(i, CFG.game.getCiv(i).lOpt_MilitirayAccess.get(j) + 1) - 1);
                }
                for (int j = CFG.game.getCiv(i).lOpt_Truce.size() - 1; j >= 0; --j) {
                    if (CFG.game.getCivTruce(i, CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1) == 1 && CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCiv(CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1).getNumOfProvinces() > 0) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Truce_Expired(CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1));
                        CFG.game.getCiv(CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Truce_Expired(i));
                    }
                    CFG.game.setCivTruce(i, CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1, CFG.game.getCivTruce(i, CFG.game.getCiv(i).lOpt_Truce.get(j) + i + 1) - 1);
                }
            }
            Gdx.app.log("AoC", "STA45DIPLOM: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA45DIPLOM: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            CFG.gameAction.updateCivsHappiness();
            CFG.game_NextTurnUpdate.updateProvinceStability();
            CFG.game_NextTurnUpdate.updateInflationPeakValue();
            Game_Calendar.updateDateNextTurn();
            Gdx.app.log("AoC", "STA42: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA42: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).runConstruction();
                CFG.game.getCiv(i).updateNuclearWeapon();
                if (CFG.game.getCiv(i).getMoney() < -500L) {
                    CFG.game.getCiv(i).setSpendings_Research(0.0f);
                }
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    if (CFG.game.getCiv(i).getSpendings_Goods() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i)) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_GoodsLow(i, (int)(CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i) * 100.0f)));
                    }
                    if (CFG.game.getCiv(i).getSpendings_Investments() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_InvestmentsLow(i, (int)(CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS * 100.0f)));
                    }
                    if (CFG.game.getCiv(i).civGameData.skills.getPointsLeft(i) > 0) {
                        CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_TechPoints(i));
                    }
                }
            }
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    if (CFG.game.getCiv(i).isAtWar()) {
                        CFG.game.getCiv(i).setWarWeariness(CFG.game.getCiv(i).getWarWeariness() + 0.00215173f * Math.min(1.5f, CFG.game.getCiv(i).civGameData.iNumOfTurnsAtWar / (18.37154f * Game_Calendar.GAME_SPEED)));
                    }
                    else {
                        CFG.game.getCiv(i).setWarWeariness(CFG.game.getCiv(i).getWarWeariness() - 9.5E-4f);
                    }
                }
            }
            Gdx.app.log("AoC", "STA43: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA43: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    for (int j = CFG.game.getCiv(i).lProvincesWithLowStability.size() - 1; j >= 0; --j) {
                        if (CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).getProvinceStability() < Game_Action.RISE_REVOLT_RISK_STABILITY && !CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).isOccupied() && CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).getRevolutionaryRisk() < 0.55f) {
                            CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).setRevolutionaryRisk(CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).getRevolutionaryRisk() + Turn_NewTurn.ageRiskModifier * (Game_Action.RISE_REVOLT_RISK_STABILITY - CFG.game.getProvince(CFG.game.getCiv(i).lProvincesWithLowStability.get(j)).getProvinceStability()) * 0.0155f);
                        }
                    }
                }
            }
            Gdx.app.log("AoC", "STASTABILITY: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STASTABILITY: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            if (!CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    try {
                        if (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0) {
                            CFG.game.getPlayer(i).statistics_Civ_GameData.setTurns(CFG.game.getPlayer(i).statistics_Civ_GameData.getTurns() + 1);
                        }
                    }
                    catch (NullPointerException ex) {
                        CFG.game.getPlayer(i).tryLoadStats();
                    }
                }
            }
            Gdx.app.log("AoC", "ERR: 0000, fontMain" + CFG.fontMain.getData().scaleY);
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).updateBonuses();
                CFG.game.getCiv(i).civGameData.updateGift_Received();
            }
            Gdx.app.log("AoC", "ERR: 1111, fontMain" + CFG.fontMain.getData().scaleY);
            DiplomacyManager.updateGoldenAge();
            Gdx.app.log("AoC", "ERR: 222, fontMain" + CFG.fontMain.getData().scaleY);
            DiplomacyManager.sendUncivilizedMessages();
            Gdx.app.log("AoC", "ERR: 3333, fontMain" + CFG.fontMain.getData().scaleY);
            DiplomacyManager.sendLowHappiness();
            Gdx.app.log("AoC", "ERR: 444, fontMain" + CFG.fontMain.getData().scaleY);
            if (!CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    if (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0) {
                        for (int j = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.iWarPreparationsSize - 1; j >= 0; --j) {
                            final AI_WarPreparations ai_WarPreparations = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.warPreparations.get(j);
                            if (--ai_WarPreparations.iNumOfTurnsLeft <= 0) {
                                final int tOnCivID = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.warPreparations.get(j).onCivID;
                                CFG.game.declareWar(CFG.game.getPlayer(i).getCivID(), CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.warPreparations.get(j).onCivID, false);
                                CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civilization_Diplomacy_GameData.messageBox.addMessage(new Message_War(tOnCivID, CFG.game.getPlayer(i).getCivID()));
                                try {
                                    CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.warPreparations.remove(j);
                                    CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civPlans.warPreparations.size();
                                }
                                catch (IndexOutOfBoundsException ex5) {}
                            }
                        }
                        if (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCapitalProvinceID() < 0 || (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCapitalProvinceID()).getCivID() != CFG.game.getPlayer(i).getCivID() && !CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCapitalProvinceID()).isOccupied())) {
                            CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).civGameData.civilization_Diplomacy_GameData.messageBox.addMessage(new Message_RelocateCapital(CFG.game.getPlayer(i).getCivID()));
                        }
                    }
                }
            }
            Gdx.app.log("AoC", "ERR: 5555, fontMain" + CFG.fontMain.getData().scaleY);
            CFG.gameAction.updateHRE_Elections();
            Gdx.app.log("AoC", "ERR: 666, fontMain" + CFG.fontMain.getData().scaleY);
            if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
                CFG.gameNewGame.sandboxMode();
            }
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().updateEmbassyClosed();
                CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().runImproveRelations(i);
            }
            if (Game_Calendar.TURN_ID % 4 == 0) {
                CFG.gameAction.updateRelations();
            }
            DiplomacyManager.checkCivsHatedCivilizations_IfStillExsits();
            DiplomacyManager.updatePlayersFriendlyCivs();
            for (int i = 0; i < CFG.game.getWarsSize(); ++i) {
                final War_GameData war = CFG.game.getWar(i);
                ++war.iLastFight_InTunrs;
            }
            Gdx.app.log("AoC-", "STA TOTAL: " + (System.currentTimeMillis() - Turn_NewTurn.tempTimeTotal));
            Commands.addMessage("STA TOTAL: " + (System.currentTimeMillis() - Turn_NewTurn.tempTimeTotal));
            Gdx.app.log("AoC", "STA4BFSAVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA4BFSAVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            SaveManager.trySaveGame();
            Gdx.app.log("AoC", "SAVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("SAVE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                CFG.game.getPlayer(CFG.PLAYER_TURNID).setNoOrders(true);
            }
            CFG.gameAction.moveRegroupArmy();
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getUpdateRegions()) {
                    try {
                        CFG.game.getCiv(i).setUpdateRegions(false);
                        CFG.game.buildCivilizationRegions(i);
                    }
                    catch (IndexOutOfBoundsException ex6) {}
                    catch (NullPointerException ex7) {}
                    catch (ArithmeticException ex8) {}
                    catch (StackOverflowError stackOverflowError) {}
                }
            }
            CFG.gameAction.updateIsSupplied();
            Gdx.app.log("AoC", "STA5: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA5: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            CFG.eventsManager.checkEvents();
            ++Game_Calendar.TURNS_SINCE_LAST_WAR;
            CFG.gameAction.buildRank_Score();
            if (!CFG.SPECTATOR_MODE) {
                for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    try {
                        CFG.game.getPlayer(i).iTurnPopulation = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).countPopulation_WithoutOccupied() - CFG.game.getPlayer(i).iTurnPopulation;
                        CFG.game.getPlayer(i).iTurnEconomy = CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).countEconomy_WithoutOccupied() - CFG.game.getPlayer(i).iTurnEconomy;
                    }
                    catch (IndexOutOfBoundsException ex2) {
                        CFG.game.getPlayer(i).iTurnPopulation = 0;
                        CFG.game.getPlayer(i).iTurnEconomy = 0;
                    }
                }
            }
            CFG.historyManager.addNewTurn();
            CFG.timelapseManager.newTurn();
            if (Game_Calendar.TURN_ID % (CFG.isDesktop() ? 6 : 12) == 0) {
                CFG.game_NextTurnUpdate.updateCities();
                Gdx.app.log("AoC", "CITIES UPDATE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
                Commands.addMessage("CITIES UPDATE: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            }
            Gdx.app.log("AoC", "STA6: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA6: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            updateGameData_TurnChanges();
            CFG.gameAction.checkGameEnd();
        }
        catch (IllegalArgumentException ex3) {
            CFG.exceptionStack(ex3);
        }
        catch (Exception ex4) {
            CFG.exceptionStack(ex4);
        }
        finally {
            CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).setClickable(true);
            Menu_InGame.TIME_CONTINUE = System.currentTimeMillis();
            CFG.setRender_3(true);
        }
    }
    
    protected static final void updateGameData_TurnChanges() {
        if (CFG.isDesktop()) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                CFG.game.getProvince(i).saveProvinceData.turnChange_Population = CFG.game.getProvince(i).getPopulationData().getPopulation() - CFG.game.getProvince(i).saveProvinceData.turnChange_Population;
                CFG.game.getProvince(i).saveProvinceData.turnChange_Economy = CFG.game.getProvince(i).getEconomy() - CFG.game.getProvince(i).saveProvinceData.turnChange_Economy;
                CFG.game.getProvince(i).saveProvinceData.turnChange_Development = CFG.game.getProvince(i).getDevelopmentLevel() - CFG.game.getProvince(i).saveProvinceData.turnChange_Development;
                CFG.game.getProvince(i).saveProvinceData.turnChange_Happiness = CFG.game.getProvince(i).getHappiness() - CFG.game.getProvince(i).saveProvinceData.turnChange_Happiness;
                CFG.game.getProvince(i).saveProvinceData.turnChange_Stability = CFG.game.getProvince(i).getProvinceStability() - CFG.game.getProvince(i).saveProvinceData.turnChange_Stability;
                CFG.game.getProvince(i).saveProvinceData.turnChange_RevRisk = CFG.game.getProvince(i).getRevolutionaryRisk() - CFG.game.getProvince(i).saveProvinceData.turnChange_RevRisk;
            }
            Gdx.app.log("AoC", "STA7PROVINCESS: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA7PROVINCESS: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
        }
    }
    
    protected static final void updateGameData() {
        if (CFG.isDesktop()) {
            Turn_NewTurn.tempCivs = new ArrayList<PopulationGrowth>();
            Turn_NewTurn.happinessChange_ByTaxation = new ArrayList<Float>();
            Turn_NewTurn.happinessChange_ByTaxation_Occupied = new ArrayList<Float>();
            Turn_NewTurn.goodsUpdate = new ArrayList<Float>();
            Turn_NewTurn.devUpdate = new ArrayList<Float>();
            Turn_NewTurn.ecoUpdate = new ArrayList<Float>();
            Turn_NewTurn.ageRiskModifier = CFG.gameAges.getAge_RevolutionaryRiskModifier(Game_Calendar.CURRENT_AGEID);
            Turn_NewTurn.ageDevMod = CFG.gameAges.getAge_DevelopmentLevel_Increase(Game_Calendar.CURRENT_AGEID);
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    Turn_NewTurn.happinessChange_ByTaxation.add(CFG.game_NextTurnUpdate.getHappinessChange_ByTaxation(i));
                    Turn_NewTurn.happinessChange_ByTaxation_Occupied.add(CFG.game_NextTurnUpdate.getHappinessChange_ByTaxation_Occupied(i));
                    Turn_NewTurn.goodsUpdate.add((CFG.game.getCiv(i).getSpendings_Goods() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i)) ? (-0.0192864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i) - CFG.game.getCiv(i).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i))) : ((-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i) + 0.013845f + CFG.game.getCiv(i).getSpendings_Goods()) * CFG.gameAges.getAge_Population_GrowthRate(Game_Calendar.CURRENT_AGEID)));
                    Turn_NewTurn.devUpdate.add((CFG.game.getCiv(i).getSpendings_Investments() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS) ? (-0.642864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS - CFG.game.getCiv(i).getSpendings_Investments()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS)) : (-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS + 0.01f + CFG.game.getCiv(i).getSpendings_Investments()));
                    Turn_NewTurn.ecoUpdate.add((CFG.game.getCiv(i).getSpendings_Investments() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS) ? (-0.0192864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS - CFG.game.getCiv(i).getSpendings_Investments()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS)) : ((-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS + 0.01f + CFG.game.getCiv(i).getSpendings_Investments()) * CFG.gameAges.getAge_Economy_GrowthRate(Game_Calendar.CURRENT_AGEID)));
                }
                else {
                    Turn_NewTurn.happinessChange_ByTaxation.add(1.0f);
                    Turn_NewTurn.happinessChange_ByTaxation_Occupied.add(1.0f);
                    Turn_NewTurn.goodsUpdate.add(1.0f);
                    Turn_NewTurn.devUpdate.add(1.0f);
                    Turn_NewTurn.ecoUpdate.add(1.0f);
                }
                CFG.game.getCiv(i).civGameData.civAggresionLevel = Math.max(0.0f, CFG.game.getCiv(i).civGameData.civAggresionLevel - 0.005f);
            }
            final float modifiedStartingPop = CFG.game.getGameScenarios().getScenario_StartingPopulation() * 0.1875f;
            final float modifiedStartingEco = CFG.game.getGameScenarios().getScenario_StartingEconomy() * 0.0925f;
            Gdx.app.log("AoC", "STA2_PREP: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA2_PREP: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (!CFG.game.getProvince(j).getSeaProvince() && CFG.game.getProvince(j).getWasteland() < 0) {
                    if (CFG.game.getProvince(j).getCivID() > 0) {
                        if (CFG.game.getProvince(j).getTrueOwnerOfProvince() == CFG.game.getProvince(j).getCivID() && !CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                            CFG.game.getProvince(j).getCore().increaseOwnership(CFG.game.getProvince(j).getCivID(), j);
                        }
                        if (CFG.game.getProvince(j).getDevelopmentLevel() < 1.0f) {
                            if (CFG.game.getProvince(j).getCivID() == CFG.game.getProvince(j).getTrueOwnerOfProvince()) {
                                final float tempDevelopmentChange = Turn_NewTurn.ageDevMod * Turn_NewTurn.devUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * Math.min(CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.45f, 0.3705f);
                                CFG.game.getProvince(j).setDevelopmentLevel(CFG.game.getProvince(j).getDevelopmentLevel() + tempDevelopmentChange);
                            }
                            else {
                                CFG.game.getProvince(j).setDevelopmentLevel(CFG.game.getProvince(j).getDevelopmentLevel() - CFG.oR.nextInt(275) / 100000.0f);
                            }
                        }
                        float tempPopGrowth = CFG.game.getProvince(j).getPopulationData().getPopulation() * (0.2f + ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) < CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) ? (CFG.oR.nextInt(50) / 100.0f) : 0.5f)) * Turn_NewTurn.goodsUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * ((0.01f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getModifier_PopGrowth()) * 0.485f) * (1.0f + CFG.game.getProvince(j).getDevelopmentLevel() / 63.3468f + CFG.game.getGameScenarios().getScenario_PopulationGrowthRate_Modifier()) * Game_Calendar.GAME_SPEED;
                        if (tempPopGrowth > 0.0f) {
                            if (CFG.game.getProvince(j).getPopulationData().getPopulation() < modifiedStartingPop * CFG.game.getProvince(j).getGrowthRate_Population()) {
                                tempPopGrowth += CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.00725f * (1.0f - CFG.game.getProvince(j).getPopulationData().getPopulation() / (float)CFG.game.getGameScenarios().getScenario_StartingPopulation())) * CFG.game.getProvince(j).getGrowthRate_Population() * Math.min(CFG.game.getProvince(j).getDevelopmentLevel() * 2.7469234f, 1.0f);
                            }
                            tempPopGrowth = 1.0f + tempPopGrowth * Math.max(0.0865f, 1.0f - 0.4f * CFG.game.getProvince(j).getPopulationData().getPopulation() / (CFG.game.getGameScenarios().getScenario_StartingPopulation() * 1.825f));
                            if (tempPopGrowth > 0.0f) {
                                tempPopGrowth = tempPopGrowth * 0.1f + CFG.oR.nextInt(Math.max((int)(tempPopGrowth * 1.0f * 100.0f), 1)) / 100.0f - CFG.oR.nextInt(Math.max((int)(tempPopGrowth * 0.325f * 100.0f), 1)) / 100.0f;
                            }
                        }
                        if ((int)tempPopGrowth != 0) {
                            if (tempPopGrowth > -10.0f && tempPopGrowth < 16.0f) {
                                CFG.game.getProvince(j).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(j).getCivID(), CFG.game.getProvince(j).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(j).getCivID()) + (int)tempPopGrowth);
                            }
                            else {
                                Turn_NewTurn.tempCivs.clear();
                                Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getProvince(j).getCivID(), 8.13f * CFG.game.getProvince(j).getProvinceStability()));
                                if (CFG.game.getProvince(j).getCivID() != CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getPuppetOfCivID()) {
                                    Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getPuppetOfCivID(), 5.4378f));
                                }
                                if (CFG.game.getProvince(j).isOccupied()) {
                                    Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getProvince(j).getTrueOwnerOfProvince(), 6.241138f));
                                }
                                for (int k = 0; k < CFG.game.getProvince(j).getCore().getCivsSize(); ++k) {
                                    Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getProvince(j).getCore().getCivID(k), 6.7861f));
                                }
                                final int tempPop = CFG.game.getProvince(j).getPopulationData().getPopulation();
                                for (int l = 0; l < CFG.game.getProvince(j).getPopulationData().getNationalitiesSize(); ++l) {
                                    Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getProvince(j).getPopulationData().getCivID(l), CFG.game.getProvince(j).getPopulationData().getPopulationID(l) / (float)tempPop * 100.0f));
                                }
                                for (int l = 0; l < CFG.game.getProvince(j).getNeighboringProvincesSize(); ++l) {
                                    if (CFG.game.getProvince(CFG.game.getProvince(j).getNeighboringProvinces(l)).getCivID() > 0) {
                                        Turn_NewTurn.tempCivs.add(new PopulationGrowth(CFG.game.getProvince(CFG.game.getProvince(j).getNeighboringProvinces(l)).getCivID(), 2.0f));
                                    }
                                }
                                float tempTotalPoints = 0.0f;
                                for (int m = Turn_NewTurn.tempCivs.size() - 1; m >= 0; --m) {
                                    tempTotalPoints += Turn_NewTurn.tempCivs.get(m).fPerc;
                                }
                                for (int m = Turn_NewTurn.tempCivs.size() - 1; m >= 0; --m) {
                                    Turn_NewTurn.tempCivs.get(m).fPerc /= tempTotalPoints;
                                    CFG.game.getProvince(j).getPopulationData().setPopulationOfCivID(Turn_NewTurn.tempCivs.get(m).iCivID, CFG.game.getProvince(j).getPopulationData().getPopulationOfCivID(Turn_NewTurn.tempCivs.get(m).iCivID) + (int)(tempPopGrowth * Turn_NewTurn.tempCivs.get(m).fPerc));
                                }
                                Turn_NewTurn.tempCivs.clear();
                            }
                        }
                        if (CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) {
                            float tempHapp = -0.01225f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) * (0.01f + CFG.game.getProvince(j).getDevelopmentLevel() * 1.25f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm() * 0.135f);
                            if (tempHapp > 0.0f) {
                                tempHapp *= 1.0f - 0.625f * CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).civGameData.fWarWeariness;
                            }
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + tempHapp);
                            final float tempEcoPop = CFG.game.getProvince(j).getEconomy() * -0.00625f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) * (0.01f + CFG.game.getProvince(j).getDevelopmentLevel() * 0.5475f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.195f);
                            CFG.game.getProvince(j).setEconomy((int)(CFG.game.getProvince(j).getEconomy() + tempEcoPop));
                        }
                        float tempEco = Math.max((float)CFG.game.getProvince(j).getEconomy(), CFG.game.getGameScenarios().getScenario_StartingPopulation() * 0.0825f * CFG.game.getProvince(j).getGrowthRate_Population()) * Turn_NewTurn.ecoUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * (0.65f + 0.275f * (CFG.game.getProvince(j).getDevelopmentLevel() / CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getTechnologyLevel()) + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.075f) * (1.0f + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getModifier_EconomyGrowth() + CFG.game.getGameScenarios().getScenario_EconomyGrowthRate_Modifier()) * Game_Calendar.GAME_SPEED;
                        if (tempEco > 0.0f) {
                            if (CFG.game.getProvince(j).getEconomy() < modifiedStartingEco * CFG.game.getProvince(j).getGrowthRate_Population()) {
                                tempEco += CFG.game.getGameScenarios().getScenario_StartingEconomy() * (0.00425f * (1.0f - CFG.game.getProvince(j).getPopulationData().getPopulation() / (float)CFG.game.getGameScenarios().getScenario_StartingEconomy())) * CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.7548f * Math.min(CFG.game.getProvince(j).getDevelopmentLevel() * 3.165134f, 1.0f);
                            }
                            tempEco *= Math.max(0.086486f, 1.0f - 0.4f * CFG.game.getProvince(j).getEconomy() / (CFG.game.getGameScenarios().getScenario_StartingEconomy() * 1.4681f));
                            if (tempEco > 0.0f) {
                                tempEco = tempEco * 0.1f + CFG.oR.nextInt(Math.max((int)(tempEco * 1.0f * 100.0f), 1)) / 100.0f - CFG.oR.nextInt(Math.max((int)(tempEco * 0.25f * 100.0f), 1)) / 100.0f;
                            }
                        }
                        CFG.game.getProvince(j).setEconomy((int)(CFG.game.getProvince(j).getEconomy() + tempEco));
                        if (CFG.game.getProvince(j).getCivID() == CFG.game.getProvince(j).getTrueOwnerOfProvince()) {
                            if (Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) > 0.0f) {
                                CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + CFG.oR.nextInt((int)(Math.max(Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1), 0.01f) * 100.0f)) / 10000.0f);
                            }
                            else {
                                CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + (Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) + Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) * (0.2f - 0.2f * CFG.game.getProvince(j).getProvinceStability())) / 100.0f);
                            }
                        }
                        else if (Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) > 0.0f) {
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + CFG.oR.nextInt(Math.max(1, (int)(Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) * 100.0f))) / 10000.0f);
                        }
                        else {
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) / 100.0f);
                        }
                        if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                            CFG.game.getProvince(j).setRevolutionaryRisk(0.0f);
                        }
                        else {
                            float fRisk = CFG.game.getProvince(j).getRevolutionaryRisk();
                            if (fRisk > 0.0075f) {
                                fRisk -= Math.min(fRisk / 10.0f, 0.012437f) * (1.0f - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getWarWeariness());
                            }
                            if (CFG.game.getProvince(j).getHappiness() < Game_Action.RISE_REVOLT_RISK_HAPPINESS) {
                                float nModifier;
                                if (CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getMoney() < -1000L) {
                                    nModifier = 1.0f;
                                }
                                else {
                                    nModifier = Math.min(0.0725f + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getTaxationLevel() / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).ACCEPTABLE_TAXATION, 1.0f);
                                }
                                fRisk += nModifier * Turn_NewTurn.ageRiskModifier * (Game_Action.RISE_REVOLT_RISK_HAPPINESS - CFG.game.getProvince(j).getHappiness()) / 14.0f;
                            }
                            CFG.game.getProvince(j).setRevolutionaryRisk(fRisk);
                        }
                        CFG.game.getProvince(j).runSupportRebels();
                        CFG.game.getProvince(j).updateNewColony();
                    }
                    else if (CFG.oR.nextInt(50) > 38) {
                        CFG.game.getProvince(j).updateArmy(0, CFG.game.getProvince(j).getArmyCivID(0) - 4 + CFG.oR.nextInt(11));
                    }
                }
            }
            Turn_NewTurn.tempCivs.clear();
            Turn_NewTurn.tempCivs = null;
            Turn_NewTurn.happinessChange_ByTaxation.clear();
            Turn_NewTurn.happinessChange_ByTaxation_Occupied.clear();
            Turn_NewTurn.goodsUpdate.clear();
            Turn_NewTurn.devUpdate.clear();
            Turn_NewTurn.ecoUpdate.clear();
            Gdx.app.log("AoC", "STA2: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA2: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
        }
        else {
            Turn_NewTurn.tempCivs = new ArrayList<PopulationGrowth>();
            Turn_NewTurn.happinessChange_ByTaxation = new ArrayList<Float>();
            Turn_NewTurn.happinessChange_ByTaxation_Occupied = new ArrayList<Float>();
            Turn_NewTurn.goodsUpdate = new ArrayList<Float>();
            Turn_NewTurn.devUpdate = new ArrayList<Float>();
            Turn_NewTurn.ecoUpdate = new ArrayList<Float>();
            Turn_NewTurn.ageRiskModifier = CFG.gameAges.getAge_RevolutionaryRiskModifier(Game_Calendar.CURRENT_AGEID);
            Turn_NewTurn.ageDevMod = CFG.gameAges.getAge_DevelopmentLevel_Increase(Game_Calendar.CURRENT_AGEID);
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    Turn_NewTurn.happinessChange_ByTaxation.add(CFG.game_NextTurnUpdate.getHappinessChange_ByTaxation(i));
                    Turn_NewTurn.happinessChange_ByTaxation_Occupied.add(CFG.game_NextTurnUpdate.getHappinessChange_ByTaxation_Occupied(i));
                    Turn_NewTurn.goodsUpdate.add((CFG.game.getCiv(i).getSpendings_Goods() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i)) ? (-0.0192864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i) - CFG.game.getCiv(i).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i))) : ((-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).getMin_Goods(i) + 0.013845f + CFG.game.getCiv(i).getSpendings_Goods()) * CFG.gameAges.getAge_Population_GrowthRate(Game_Calendar.CURRENT_AGEID)));
                    Turn_NewTurn.devUpdate.add((CFG.game.getCiv(i).getSpendings_Investments() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS) ? (-0.642864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS - CFG.game.getCiv(i).getSpendings_Investments()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS)) : (-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS + 0.01f + CFG.game.getCiv(i).getSpendings_Investments()));
                    Turn_NewTurn.ecoUpdate.add((CFG.game.getCiv(i).getSpendings_Investments() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS) ? (-0.0192864f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS - CFG.game.getCiv(i).getSpendings_Investments()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS)) : ((-CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).MIN_INVESTMENTS + 0.01f + CFG.game.getCiv(i).getSpendings_Investments()) * CFG.gameAges.getAge_Economy_GrowthRate(Game_Calendar.CURRENT_AGEID)));
                }
                else {
                    Turn_NewTurn.happinessChange_ByTaxation.add(1.0f);
                    Turn_NewTurn.happinessChange_ByTaxation_Occupied.add(1.0f);
                    Turn_NewTurn.goodsUpdate.add(1.0f);
                    Turn_NewTurn.devUpdate.add(1.0f);
                    Turn_NewTurn.ecoUpdate.add(1.0f);
                }
                CFG.game.getCiv(i).civGameData.civAggresionLevel = Math.max(0.0f, CFG.game.getCiv(i).civGameData.civAggresionLevel - 0.005f);
            }
            final float modifiedStartingPop = CFG.game.getGameScenarios().getScenario_StartingPopulation() * 0.1875f;
            final float modifiedStartingEco = CFG.game.getGameScenarios().getScenario_StartingEconomy() * 0.0925f;
            Gdx.app.log("AoC", "STA2_PREP: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA2_PREP: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (!CFG.game.getProvince(j).getSeaProvince() && CFG.game.getProvince(j).getWasteland() < 0) {
                    if (CFG.game.getProvince(j).getCivID() > 0) {
                        if (CFG.game.getProvince(j).getTrueOwnerOfProvince() == CFG.game.getProvince(j).getCivID() && !CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                            CFG.game.getProvince(j).getCore().increaseOwnership(CFG.game.getProvince(j).getCivID(), j);
                        }
                        if (CFG.game.getProvince(j).getDevelopmentLevel() < 1.0f) {
                            if (CFG.game.getProvince(j).getCivID() == CFG.game.getProvince(j).getTrueOwnerOfProvince()) {
                                final float tempDevelopmentChange = Turn_NewTurn.ageDevMod * Turn_NewTurn.devUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * Math.min(CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.45f, 0.3705f);
                                CFG.game.getProvince(j).setDevelopmentLevel(CFG.game.getProvince(j).getDevelopmentLevel() + tempDevelopmentChange);
                            }
                            else {
                                CFG.game.getProvince(j).setDevelopmentLevel(CFG.game.getProvince(j).getDevelopmentLevel() - CFG.oR.nextInt(275) / 100000.0f);
                            }
                        }
                        float tempPopGrowth = CFG.game.getProvince(j).getPopulationData().getPopulation() * (0.2f + ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) < CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) ? (CFG.oR.nextInt(50) / 100.0f) : 0.5f)) * Turn_NewTurn.goodsUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * ((0.01f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getModifier_PopGrowth()) * 0.485f) * (1.0f + CFG.game.getProvince(j).getDevelopmentLevel() / 63.3468f + CFG.game.getGameScenarios().getScenario_PopulationGrowthRate_Modifier()) * Game_Calendar.GAME_SPEED;
                        if (tempPopGrowth > 0.0f) {
                            if (CFG.game.getProvince(j).getPopulationData().getPopulation() < modifiedStartingPop * CFG.game.getProvince(j).getGrowthRate_Population()) {
                                tempPopGrowth += CFG.game.getGameScenarios().getScenario_StartingPopulation() * (0.00725f * (1.0f - CFG.game.getProvince(j).getPopulationData().getPopulation() / (float)CFG.game.getGameScenarios().getScenario_StartingPopulation())) * CFG.game.getProvince(j).getGrowthRate_Population() * Math.min(CFG.game.getProvince(j).getDevelopmentLevel() * 2.7469234f, 1.0f);
                            }
                            tempPopGrowth = 1.0f + tempPopGrowth * Math.max(0.0865f, 1.0f - 0.4f * CFG.game.getProvince(j).getPopulationData().getPopulation() / (CFG.game.getGameScenarios().getScenario_StartingPopulation() * 1.825f));
                            if (tempPopGrowth > 0.0f) {
                                tempPopGrowth = tempPopGrowth * 0.1f + CFG.oR.nextInt(Math.max((int)(tempPopGrowth * 1.0f * 100.0f), 1)) / 100.0f - CFG.oR.nextInt(Math.max((int)(tempPopGrowth * 0.325f * 100.0f), 1)) / 100.0f;
                            }
                        }
                        if ((int)tempPopGrowth != 0) {
                            CFG.game.getProvince(j).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(j).getCivID(), CFG.game.getProvince(j).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(j).getCivID()) + (int)tempPopGrowth);
                        }
                        if (CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) {
                            float tempHapp = -0.01225f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) * (0.01f + CFG.game.getProvince(j).getDevelopmentLevel() * 1.25f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm() * 0.135f);
                            if (tempHapp > 0.0f) {
                                tempHapp *= 1.0f - 0.625f * CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).civGameData.fWarWeariness;
                            }
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + tempHapp);
                            final float tempEcoPop = CFG.game.getProvince(j).getEconomy() * -0.00625f * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID()) - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getSpendings_Goods()) / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getProvince(j).getCivID())) * (0.01f + CFG.game.getProvince(j).getDevelopmentLevel() * 0.5475f + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.195f);
                            CFG.game.getProvince(j).setEconomy((int)(CFG.game.getProvince(j).getEconomy() + tempEcoPop));
                        }
                        float tempEco = Math.max((float)CFG.game.getProvince(j).getEconomy(), CFG.game.getGameScenarios().getScenario_StartingPopulation() * 0.0825f * CFG.game.getProvince(j).getGrowthRate_Population()) * Turn_NewTurn.ecoUpdate.get(CFG.game.getProvince(j).getCivID() - 1) * (0.65f + 0.275f * (CFG.game.getProvince(j).getDevelopmentLevel() / CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getTechnologyLevel()) + CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.075f) * (1.0f + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getModifier_EconomyGrowth() + CFG.game.getGameScenarios().getScenario_EconomyGrowthRate_Modifier()) * Game_Calendar.GAME_SPEED;
                        if (tempEco > 0.0f) {
                            if (CFG.game.getProvince(j).getEconomy() < modifiedStartingEco * CFG.game.getProvince(j).getGrowthRate_Population()) {
                                tempEco += CFG.game.getGameScenarios().getScenario_StartingEconomy() * (0.00425f * (1.0f - CFG.game.getProvince(j).getPopulationData().getPopulation() / (float)CFG.game.getGameScenarios().getScenario_StartingEconomy())) * CFG.game.getProvince(j).getGrowthRate_Population_WithFarm_WithTerrain() * 0.7548f * Math.min(CFG.game.getProvince(j).getDevelopmentLevel() * 3.165134f, 1.0f);
                            }
                            tempEco *= Math.max(0.086486f, 1.0f - 0.4f * CFG.game.getProvince(j).getEconomy() / (CFG.game.getGameScenarios().getScenario_StartingEconomy() * 1.4681f));
                            if (tempEco > 0.0f) {
                                tempEco = tempEco * 0.1f + CFG.oR.nextInt(Math.max((int)(tempEco * 1.0f * 100.0f), 1)) / 100.0f - CFG.oR.nextInt(Math.max((int)(tempEco * 0.25f * 100.0f), 1)) / 100.0f;
                            }
                        }
                        CFG.game.getProvince(j).setEconomy((int)(CFG.game.getProvince(j).getEconomy() + tempEco));
                        if (CFG.game.getProvince(j).getCivID() == CFG.game.getProvince(j).getTrueOwnerOfProvince()) {
                            if (Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) > 0.0f) {
                                CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + CFG.oR.nextInt((int)(Math.max(Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1), 0.01f) * 100.0f)) / 10000.0f);
                            }
                            else {
                                CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + (Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) + Turn_NewTurn.happinessChange_ByTaxation.get(CFG.game.getProvince(j).getCivID() - 1) * (0.2f - 0.2f * CFG.game.getProvince(j).getProvinceStability())) / 100.0f);
                            }
                        }
                        else if (Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) > 0.0f) {
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + CFG.oR.nextInt(Math.max(1, (int)(Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) * 100.0f))) / 10000.0f);
                        }
                        else {
                            CFG.game.getProvince(j).setHappiness(CFG.game.getProvince(j).getHappiness() + Turn_NewTurn.happinessChange_ByTaxation_Occupied.get(CFG.game.getProvince(j).getCivID() - 1) / 100.0f);
                        }
                        if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                            CFG.game.getProvince(j).setRevolutionaryRisk(0.0f);
                        }
                        else {
                            float fRisk = CFG.game.getProvince(j).getRevolutionaryRisk();
                            if (fRisk > 0.0075f) {
                                fRisk -= Math.min(fRisk / 10.0f, 0.012437f) * (1.0f - CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getWarWeariness());
                            }
                            if (CFG.game.getProvince(j).getHappiness() < Game_Action.RISE_REVOLT_RISK_HAPPINESS) {
                                float nModifier;
                                if (CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getMoney() < -1000L) {
                                    nModifier = 1.0f;
                                }
                                else {
                                    nModifier = Math.min(0.0725f + CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getTaxationLevel() / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(j).getCivID()).getIdeologyID()).ACCEPTABLE_TAXATION, 1.0f);
                                }
                                fRisk += nModifier * Turn_NewTurn.ageRiskModifier * (Game_Action.RISE_REVOLT_RISK_HAPPINESS - CFG.game.getProvince(j).getHappiness()) / 14.0f;
                            }
                            CFG.game.getProvince(j).setRevolutionaryRisk(fRisk);
                        }
                        CFG.game.getProvince(j).runSupportRebels();
                        CFG.game.getProvince(j).updateNewColony();
                    }
                    else if (CFG.oR.nextInt(50) > 38) {
                        CFG.game.getProvince(j).updateArmy(0, CFG.game.getProvince(j).getArmyCivID(0) - 4 + CFG.oR.nextInt(11));
                    }
                }
            }
            Turn_NewTurn.tempCivs.clear();
            Turn_NewTurn.tempCivs = null;
            Turn_NewTurn.happinessChange_ByTaxation.clear();
            Turn_NewTurn.happinessChange_ByTaxation_Occupied.clear();
            Turn_NewTurn.goodsUpdate.clear();
            Turn_NewTurn.devUpdate.clear();
            Turn_NewTurn.ecoUpdate.clear();
            Gdx.app.log("AoC", "STA2: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Commands.addMessage("STA2: " + (System.currentTimeMillis() - Turn_NewTurn.tempTime));
            Turn_NewTurn.tempTime = System.currentTimeMillis();
        }
    }
    
    static {
        Turn_NewTurn.ageRiskModifier = 1.0f;
        Turn_NewTurn.ageDevMod = 1.0f;
        Turn_NewTurn.tempCivs = new ArrayList<PopulationGrowth>();
        Turn_NewTurn.happinessChange_ByTaxation = new ArrayList<Float>();
        Turn_NewTurn.happinessChange_ByTaxation_Occupied = new ArrayList<Float>();
        Turn_NewTurn.goodsUpdate = new ArrayList<Float>();
        Turn_NewTurn.devUpdate = new ArrayList<Float>();
        Turn_NewTurn.ecoUpdate = new ArrayList<Float>();
    }
}
