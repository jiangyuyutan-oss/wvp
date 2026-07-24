// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class CivArmyMission_ExpandNeutralProvince extends CivArmyMission
{
    private int iCivID;
    private int iConquerProvinceID;
    private int iRegroupArmyPlace;
    private int iRangeOfRegroup;
    
    protected CivArmyMission_ExpandNeutralProvince(final int nCivID, final int conquerProvinceID) {
        this.iRegroupArmyPlace = -1;
        this.iRangeOfRegroup = 3;
        this.toProvinceID = conquerProvinceID;
        this.iConquerProvinceID = conquerProvinceID;
        this.MISSION_ID = -1;
        this.iCivID = nCivID;
        this.MISSION_TYPE = CivArmyMission_Type.EXPAND_NETURAL_PROVINCE;
        this.TURN_ID = Game_Calendar.TURN_ID;
        this.iObsolate = 4;
        this.iArmy = 0;
        this.action(nCivID);
    }
    
    @Override
    protected boolean action(final int nCivID) {
        final List<Integer> possibleFrom = new ArrayList<Integer>();
        if (CFG.game.getProvince(this.iConquerProvinceID).getCivID() != 0) {
            this.iObsolate = -1;
            return true;
        }
        for (int i = 0; i < CFG.game.getProvince(this.iConquerProvinceID).getNeighboringProvincesSize(); ++i) {
            if (CFG.game.getProvince(CFG.game.getProvince(this.iConquerProvinceID).getNeighboringProvinces(i)).getCivID() == this.iCivID) {
                possibleFrom.add(CFG.game.getProvince(this.iConquerProvinceID).getNeighboringProvinces(i));
            }
        }
        if (possibleFrom.size() == 0) {
            this.iObsolate = -1;
            return true;
        }
        if (CFG.game.getProvince(this.iConquerProvinceID).getArmy(0) > CFG.game.getCiv(this.iCivID).getNumOfUnits() + CFG.game.getCiv(this.iCivID).getMoney() / 5L) {
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = (CFG.game.getProvince(this.iConquerProvinceID).getArmy(0) + 5 - CFG.game.getCiv(this.iCivID).getNumOfUnits()) * 5;
            ++this.iObsolate;
        }
        final List<Integer> canMoveImmediately = new ArrayList<Integer>();
        for (int j = possibleFrom.size() - 1; j >= 0; --j) {
            if (CFG.game.getProvince(possibleFrom.get(j)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(possibleFrom.get(j)) > CFG.game.getProvince(this.iConquerProvinceID).getArmy(0)) {
                canMoveImmediately.add(possibleFrom.get(j));
            }
        }
        if (canMoveImmediately.size() <= 0) {
            canMoveImmediately.clear();
            int nArmiesInNeighbooringProvinces = 0;
            for (int k = possibleFrom.size() - 1; k >= 0; --k) {
                if (CFG.game.getProvince(possibleFrom.get(k)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(possibleFrom.get(k)) > 0) {
                    canMoveImmediately.add(possibleFrom.get(k));
                    nArmiesInNeighbooringProvinces += CFG.game.getProvince(possibleFrom.get(k)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(possibleFrom.get(k));
                }
            }
            if (CFG.game.getProvince(this.iConquerProvinceID).getArmy(0) + 4 < nArmiesInNeighbooringProvinces) {
                final List<Integer> sortedByArmy = new ArrayList<Integer>();
                while (canMoveImmediately.size() > 0) {
                    int tBest = 0;
                    for (int l = canMoveImmediately.size() - 1; l > 0; --l) {
                        if (CFG.game.getProvince(canMoveImmediately.get(tBest)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(canMoveImmediately.get(tBest)) < CFG.game.getProvince(canMoveImmediately.get(l)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(canMoveImmediately.get(l))) {
                            tBest = l;
                        }
                    }
                    sortedByArmy.add(canMoveImmediately.get(tBest));
                    canMoveImmediately.remove(tBest);
                }
                for (int m = 0; m < sortedByArmy.size(); ++m) {
                    if (!CFG.gameAction.moveArmy(sortedByArmy.get(m), this.iConquerProvinceID, CFG.game.getProvince(sortedByArmy.get(m)).getArmyCivID(this.iCivID) - CFG.game.getCiv(this.iCivID).civGameData.civPlans.haveMission_Army(sortedByArmy.get(m)), nCivID, true, false)) {
                        return false;
                    }
                }
            }
            if (this.iRegroupArmyPlace < 0) {
                this.iRegroupArmyPlace = possibleFrom.get(0);
                this.iProvinceID = this.iRegroupArmyPlace;
                this.iArmy = CFG.game.getProvince(this.iRegroupArmyPlace).getArmyCivID(this.iCivID);
            }
            else if (CFG.game.getProvince(this.iRegroupArmyPlace).getCivID() != nCivID) {
                this.iRegroupArmyPlace = possibleFrom.get(0);
                this.iProvinceID = this.iRegroupArmyPlace;
                this.iArmy = CFG.game.getProvince(this.iRegroupArmyPlace).getArmyCivID(this.iCivID);
            }
            else {
                if (CFG.game.getProvince(this.iRegroupArmyPlace).getArmyCivID(this.iCivID) > 2) {
                    CFG.gameAction.moveArmy(this.iRegroupArmyPlace, this.iConquerProvinceID, CFG.game.getProvince(this.iRegroupArmyPlace).getArmyCivID(this.iCivID), this.iCivID, true, false);
                }
                this.iProvinceID = this.iRegroupArmyPlace;
                this.iArmy = CFG.game.getProvince(this.iRegroupArmyPlace).getArmyCivID(this.iCivID);
            }
            int requiredArmy = CFG.game.getProvince(this.iConquerProvinceID).getArmy(0) - CFG.game.getCiv(nCivID).isMovingUnitsToProvinceID_Num(this.iConquerProvinceID) - CFG.game.getCiv(nCivID).isRegoupingArmy_ToProvinceID(this.iRegroupArmyPlace);
            if (CFG.game.getCiv(nCivID).getNumOfUnits() > requiredArmy) {
                if (requiredArmy <= 0) {
                    return false;
                }
                final List<AI_NeighProvinces_Army> closestArmy = CFG.oAI.getAllNeighboringProvincesInRange_WithArmyToRegroup(this.iRegroupArmyPlace, nCivID, this.iRangeOfRegroup, true, false, new ArrayList<AI_NeighProvinces_Army>(), new ArrayList<Integer>(), requiredArmy);
                int nClosestArmy_Num = 0;
                for (int i2 = closestArmy.size() - 1; i2 >= 0; --i2) {
                    nClosestArmy_Num += closestArmy.get(i2).iArmy;
                }
                if (nClosestArmy_Num <= requiredArmy) {
                    if (CFG.game.getCiv(nCivID).getMovePoints() >= CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nCivID).getIdeologyID()).COST_OF_RECRUIT) {
                        final List<AI_NeighProvinces> listOfPossibleProvincesToRecruit = CFG.oAI.getAllNeighboringProvincesInRange_Recruit(this.iRegroupArmyPlace, nCivID, 3, true, false, new ArrayList<AI_NeighProvinces>(), new ArrayList<Integer>());
                        if (this.iRegroupArmyPlace >= 0 && !CFG.game.getProvince(this.iRegroupArmyPlace).isOccupied() && CFG.game.getProvince(this.iRegroupArmyPlace).getCivID() == nCivID) {
                            listOfPossibleProvincesToRecruit.add(new AI_NeighProvinces(this.iRegroupArmyPlace, 1));
                        }
                        if (listOfPossibleProvincesToRecruit.size() > 0) {
                            int tempRand = 0;
                            int tBest2 = 0;
                            int tBestArmy = CFG.gameAction.getRecruitableArmy(listOfPossibleProvincesToRecruit.get(tBest2).iProvinceID);
                            for (int k2 = 1; k2 < listOfPossibleProvincesToRecruit.size(); ++k2) {
                                if (tBestArmy < CFG.gameAction.getRecruitableArmy(listOfPossibleProvincesToRecruit.get(k2).iProvinceID)) {
                                    tBest2 = k2;
                                    tBestArmy = CFG.gameAction.getRecruitableArmy(listOfPossibleProvincesToRecruit.get(k2).iProvinceID);
                                }
                            }
                            tempRand = tBest2;
                            final int tArmyToRecruit = Math.min(requiredArmy, Math.min(CFG.gameAction.getRecruitableArmy(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID), (int)(CFG.game.getCiv(nCivID).getMoney() / ((CFG.game.getProvince(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID).getLevelOfArmoury() > 0) ? 4 : 5))));
                            CFG.game.getCiv(nCivID).recruitArmy_AI(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, tArmyToRecruit);
                            final int tempArmy = CFG.game.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID(listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID);
                            if (tempArmy > 0) {
                                CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.add(new CivArmyMission_RegroupAfterRecruitment(nCivID, listOfPossibleProvincesToRecruit.get(tempRand).iProvinceID, this.iRegroupArmyPlace, tempArmy));
                            }
                        }
                    }
                    return false;
                }
                for (int i2 = closestArmy.size() - 1; i2 >= 0; --i2) {
                    boolean alreadyNeighboors = false;
                    for (int j2 = 0; j2 < CFG.game.getProvince(closestArmy.get(i2).iProvinceID).getNeighboringProvincesSize(); ++j2) {
                        if (this.iConquerProvinceID == CFG.game.getProvince(closestArmy.get(i2).iProvinceID).getNeighboringProvinces(j2)) {
                            alreadyNeighboors = true;
                            break;
                        }
                    }
                    if (!alreadyNeighboors) {
                        final RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data(nCivID, closestArmy.get(i2).iProvinceID, this.iRegroupArmyPlace);
                        if (tryRegroupArmy.getRouteSize() > 0) {
                            if (tryRegroupArmy.getRouteSize() == 1) {
                                if (!CFG.gameAction.moveArmy(closestArmy.get(i2).iProvinceID, this.iRegroupArmyPlace, closestArmy.get(i2).iArmy, nCivID, true, false)) {
                                    return false;
                                }
                                requiredArmy -= closestArmy.get(i2).iArmy;
                            }
                            else {
                                if (!CFG.gameAction.moveArmy(closestArmy.get(i2).iProvinceID, tryRegroupArmy.getRoute(0), closestArmy.get(i2).iArmy, nCivID, true, false)) {
                                    return false;
                                }
                                tryRegroupArmy.setFromProvinceID(tryRegroupArmy.getRoute(0));
                                tryRegroupArmy.removeRoute(0);
                                tryRegroupArmy.setNumOfUnits(closestArmy.get(i2).iArmy);
                                CFG.game.getCiv(nCivID).addRegroupArmy(tryRegroupArmy);
                                requiredArmy -= closestArmy.get(i2).iArmy;
                            }
                        }
                    }
                    if (requiredArmy < 0) {
                        return false;
                    }
                }
            }
            if (requiredArmy > 0) {
                final int recrutiableUnits_Treasury = (int)(CFG.game.getCiv(nCivID).getMoney() / 5L);
                if (recrutiableUnits_Treasury > requiredArmy) {
                    canMoveImmediately.clear();
                    for (int l = possibleFrom.size() - 1; l >= 0; --l) {
                        if (CFG.gameAction.getRecruitableArmy(possibleFrom.get(l), nCivID) > requiredArmy) {
                            canMoveImmediately.add(possibleFrom.get(l));
                        }
                    }
                    if (canMoveImmediately.size() != 0) {
                        final int tRand = CFG.oR.nextInt(canMoveImmediately.size());
                        CFG.game.getCiv(nCivID).recruitArmy_AI(canMoveImmediately.get(tRand), requiredArmy + 5 + CFG.oR.nextInt(5));
                        return false;
                    }
                    int tBest3 = 0;
                    for (int i2 = possibleFrom.size() - 1; i2 > 0; --i2) {
                        if (CFG.gameAction.getRecruitableArmy(possibleFrom.get(i2), nCivID) > CFG.gameAction.getRecruitableArmy(possibleFrom.get(tBest3), nCivID)) {
                            tBest3 = i2;
                        }
                    }
                    CFG.game.getCiv(nCivID).recruitArmy_AI(possibleFrom.get(tBest3), requiredArmy + 5 + CFG.oR.nextInt(5));
                }
                else {
                    this.iRangeOfRegroup = 6;
                }
            }
            for (int m = 0; m < possibleFrom.size() && CFG.gameAction.moveArmy(possibleFrom.get(m), this.iConquerProvinceID, CFG.game.getProvince(possibleFrom.get(m)).getArmyCivID(this.iCivID), this.iCivID, true, false); ++m) {}
            return false;
        }
        final int randID = CFG.oR.nextInt(canMoveImmediately.size());
        int numOfNeutral = 0;
        for (int k3 = 0; k3 < CFG.game.getProvince(canMoveImmediately.get(randID)).getNeighboringProvincesSize(); ++k3) {
            if (CFG.game.getProvince(CFG.game.getProvince(canMoveImmediately.get(randID)).getNeighboringProvinces(k3)).getCivID() == 0) {
                ++numOfNeutral;
            }
        }
        int tArmyToMove = CFG.game.getProvince(canMoveImmediately.get(randID)).getArmyCivID(this.iCivID);
        if (numOfNeutral > 1) {
            tArmyToMove = CFG.game.getProvince(this.iConquerProvinceID).getArmy(0) + 5 + CFG.oR.nextInt(5);
        }
        if (CFG.gameAction.moveArmy(canMoveImmediately.get(randID), this.iConquerProvinceID, tArmyToMove, this.iCivID, true, false)) {
            this.iProvinceID = canMoveImmediately.get(randID);
            this.iObsolate = -1;
            return true;
        }
        return false;
    }
    
    @Override
    protected void onRemove() {
        CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = -1;
    }
}
