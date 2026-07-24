// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class CivArmyMission_ColonizeProvince extends CivArmyMission
{
    private int iCivID;
    private int iColonizeProvinceID;
    
    protected CivArmyMission_ColonizeProvince(final int nCivID, final int colonizeProvinceID) {
        this.toProvinceID = colonizeProvinceID;
        this.iColonizeProvinceID = colonizeProvinceID;
        this.MISSION_ID = -1;
        this.iCivID = nCivID;
        this.MISSION_TYPE = CivArmyMission_Type.COLONIZE_PROVINCE;
        this.TURN_ID = Game_Calendar.TURN_ID;
        this.iObsolate = (int)Math.max(CFG.game.getProvincesSize() * 0.01f, 30.0f);
        this.iArmy = 0;
        this.generateColonizeData();
    }
    
    protected final boolean generateColonizeData() {
        this.iProvinceID = -1;
        if (CFG.game.getCiv(this.iCivID).iBudget < 0) {
            this.iObsolate = 0;
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return false;
        }
        final List<Boolean> haveAccessToBasins = new ArrayList<Boolean>();
        for (int i = 0; i < CFG.map.iNumOfBasins; ++i) {
            haveAccessToBasins.add(false);
        }
        final List<Integer> lPossibleProvincesFrom = new ArrayList<Integer>();
        final List<Integer> lPossibleProvincesTo = new ArrayList<Integer>();
        for (int j = 0; j < CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringSeaProvincesSize(); ++j) {
            haveAccessToBasins.set(CFG.game.getProvince(CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringSeaProvinces(j)).getBasinID(), true);
            lPossibleProvincesTo.add(CFG.game.getProvince(this.iColonizeProvinceID).getNeighboringSeaProvinces(j));
        }
        for (int j = 0; j < CFG.game.getCiv(this.iCivID).getNumOfProvinces(); ++j) {
            if (!CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).isOccupied() && CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).getLevelOfPort() > 0) {
                for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).getNeighboringSeaProvincesSize(); ++k) {
                    if (haveAccessToBasins.get(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).getNeighboringSeaProvinces(k)).getBasinID())) {
                        lPossibleProvincesFrom.add(CFG.game.getCiv(this.iCivID).getProvinceID(j));
                        break;
                    }
                }
            }
        }
        if (lPossibleProvincesFrom.size() > 0) {
            int tBestID = -1;
            int tBestRouteSize = -1;
            int tBestID_To = -1;
            for (int l = lPossibleProvincesFrom.size() - 1; l >= 0; --l) {
                for (int m = lPossibleProvincesTo.size() - 1; m >= 0; --m) {
                    final RegroupArmy_Data tryRegroupArmy = new RegroupArmy_Data(this.iCivID, lPossibleProvincesFrom.get(l), lPossibleProvincesTo.get(m));
                    if (tryRegroupArmy.getRouteSize() > 0) {
                        if (tBestID < 0) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy.getRouteSize();
                        }
                        else if (tBestRouteSize > tryRegroupArmy.getRouteSize()) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy.getRouteSize();
                        }
                        else if (tBestRouteSize == tryRegroupArmy.getRouteSize() && CFG.oR.nextInt(100) < 50) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy.getRouteSize();
                        }
                    }
                }
            }
            if (tBestID >= 0) {
                if (CFG.game.getProvince(lPossibleProvincesFrom.get(tBestID)).getArmyCivID(this.iCivID) > 0) {
                    this.iArmy = Math.min(CFG.game.getProvince(lPossibleProvincesFrom.get(tBestID)).getArmyCivID(this.iCivID), 1 + CFG.oR.nextInt(9));
                }
                else {
                    this.iArmy = Math.max(2, 1 + CFG.oR.nextInt(9));
                }
                final RegroupArmy_Data tryRegroupArmy2 = new RegroupArmy_Data(this.iCivID, lPossibleProvincesFrom.get(tBestID), lPossibleProvincesTo.get(tBestID_To));
                if (tryRegroupArmy2.getRouteSize() > 0) {
                    this.iProvinceID = lPossibleProvincesFrom.get(tBestID);
                    this.toProvinceID = lPossibleProvincesTo.get(tBestID_To);
                    this.iObsolate = Math.max(this.iObsolate, (int)(tryRegroupArmy2.getRouteSize() * 1.25f));
                    this.lockTreasury();
                    return true;
                }
            }
        }
        lPossibleProvincesFrom.clear();
        for (int j = 0; j < CFG.game.getCiv(this.iCivID).getNumOfProvinces(); ++j) {
            if (!CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).isOccupied()) {
                for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).getNeighboringSeaProvincesSize(); ++k) {
                    if (haveAccessToBasins.get(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(this.iCivID).getProvinceID(j)).getNeighboringSeaProvinces(k)).getBasinID())) {
                        lPossibleProvincesFrom.add(CFG.game.getCiv(this.iCivID).getProvinceID(j));
                        break;
                    }
                }
            }
        }
        if (lPossibleProvincesFrom.size() > 0) {
            int tBestID = -1;
            int tBestRouteSize = -1;
            int tBestID_To = -1;
            for (int l = lPossibleProvincesFrom.size() - 1; l >= 0; --l) {
                for (int m = lPossibleProvincesTo.size() - 1; m >= 0; --m) {
                    final RegroupArmy_Data_PortToBuild tryRegroupArmy3 = new RegroupArmy_Data_PortToBuild(this.iCivID, lPossibleProvincesFrom.get(l), lPossibleProvincesTo.get(m));
                    if (tryRegroupArmy3.getRouteSize() > 0) {
                        if (tBestID < 0) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy3.getRouteSize();
                        }
                        else if (tBestRouteSize > tryRegroupArmy3.getRouteSize()) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy3.getRouteSize();
                        }
                        else if (tBestRouteSize == tryRegroupArmy3.getRouteSize() && CFG.oR.nextInt(100) < 50) {
                            tBestID = l;
                            tBestID_To = m;
                            tBestRouteSize = tryRegroupArmy3.getRouteSize();
                        }
                    }
                }
            }
            if (tBestID >= 0) {
                if (CFG.game.getProvince(lPossibleProvincesFrom.get(tBestID)).getArmyCivID(this.iCivID) > 0) {
                    this.iArmy = Math.min(CFG.game.getProvince(lPossibleProvincesFrom.get(tBestID)).getArmyCivID(this.iCivID), 1 + CFG.oR.nextInt(9));
                }
                else {
                    this.iArmy = Math.max(2, 1 + CFG.oR.nextInt(9));
                }
                final RegroupArmy_Data_PortToBuild tryRegroupArmy4 = new RegroupArmy_Data_PortToBuild(this.iCivID, lPossibleProvincesFrom.get(tBestID), lPossibleProvincesTo.get(tBestID_To));
                if (tryRegroupArmy4.getRouteSize() > 0) {
                    this.iProvinceID = lPossibleProvincesFrom.get(tBestID);
                    this.toProvinceID = lPossibleProvincesTo.get(tBestID_To);
                    this.iObsolate = Math.max(this.iObsolate, (int)(tryRegroupArmy4.getRouteSize() * 1.25f));
                    this.lockTreasury();
                    return true;
                }
            }
        }
        if (this.iProvinceID < 0) {
            this.iObsolate = 0;
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean canMakeAction(final int nCivID, final int iTurnsLeft) {
        return true;
    }
    
    @Override
    protected boolean action(final int nCivID) {
        if (CFG.game.getProvince(this.iColonizeProvinceID).getCivID() != 0) {
            CFG.game.setCivRelation_OfCivB(this.iCivID, CFG.game.getProvince(this.iColonizeProvinceID).getCivID(), CFG.game.getCivRelation_OfCivB(this.iCivID, CFG.game.getProvince(this.iColonizeProvinceID).getCivID()) - 0.25f - CFG.oR.nextInt(425) / 100.0f);
            final List<Integer> tProv = new ArrayList<Integer>();
            for (int i = 0; i < CFG.game.getProvince(this.toProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(this.toProvinceID).getNeighboringProvinces(i) != this.iColonizeProvinceID && !CFG.game.getProvince(CFG.game.getProvince(this.toProvinceID).getNeighboringProvinces(i)).getSeaProvince() && CFG.game.getProvince(CFG.game.getProvince(this.toProvinceID).getNeighboringProvinces(i)).getCivID() == 0) {
                    tProv.add(CFG.game.getProvince(this.toProvinceID).getNeighboringProvinces(i));
                }
            }
            if (tProv.size() == 0) {
                this.iObsolate = 0;
                CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
                return true;
            }
            int tBest = 0;
            for (int j = tProv.size() - 1; j > 0; --j) {
                if (CFG.game.getProvince(tProv.get(tBest)).getGrowthRate_Population() < CFG.game.getProvince(tProv.get(j)).getGrowthRate_Population()) {
                    tBest = j;
                }
            }
            this.iColonizeProvinceID = tProv.get(tBest);
        }
        if (this.iProvinceID != this.toProvinceID) {
            if (this.action_RecruitArmy()) {
                final RegroupArmy_Data_PortToBuild tryRegroupArmy = new RegroupArmy_Data_PortToBuild(nCivID, this.iProvinceID, this.toProvinceID);
                if (tryRegroupArmy.getRouteSize() > 0) {
                    final int moveToProvinceID = tryRegroupArmy.getRoute(0);
                    if (!CFG.game.getProvince(this.iProvinceID).getSeaProvince() && CFG.game.getProvince(tryRegroupArmy.getRoute(0)).getSeaProvince() && !this.action_BuildPort(this.iProvinceID, tryRegroupArmy.getRoute(0))) {
                        return false;
                    }
                    if (CFG.gameAction.moveArmy(this.iProvinceID, tryRegroupArmy.getRoute(0), this.iArmy, nCivID, true, false)) {
                        this.iProvinceID = tryRegroupArmy.getRoute(0);
                        return false;
                    }
                }
            }
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            return true;
        }
        if (DiplomacyManager.colonizeWastelandProvince(this.iColonizeProvinceID, this.iCivID)) {
            CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = 1;
            CFG.game.getCiv(this.iCivID).buildCivPersonality_Colonization();
            if (!CFG.gameAction.moveArmy(this.iProvinceID, this.iColonizeProvinceID, this.iArmy, nCivID, true, false)) {
                CFG.game.getCiv(this.iCivID).civGameData.civPlans.addNewArmyMission(this.iProvinceID, new CivArmyMission_RegroupAfterRecruitment(this.iCivID, this.iProvinceID, this.iColonizeProvinceID, this.iArmy));
            }
            return true;
        }
        this.lockTreasury();
        return false;
    }
    
    protected final boolean action_RecruitArmy() {
        if (CFG.game.getProvince(this.iProvinceID).getArmyCivID(this.iCivID) >= 1) {
            return true;
        }
        if (CFG.game.getProvince(this.iProvinceID).getTrueOwnerOfProvince() != this.iCivID || CFG.game.getProvince(this.iProvinceID).getSeaProvince()) {
            this.generateColonizeData();
            return false;
        }
        return CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivID).getIdeologyID()).COST_OF_RECRUIT <= CFG.game.getCiv(this.iCivID).getMovePoints() && CFG.game.getCiv(this.iCivID).recruitArmy_AI(this.iProvinceID, this.iArmy) && false;
    }
    
    protected final boolean action_BuildPort(final int nFromProvinceID, final int toProvinceID) {
        if (CFG.game.getProvince(nFromProvinceID).getLevelOfPort() != 0) {
            return true;
        }
        if (CFG.game.getProvince(nFromProvinceID).getCivID() != this.iCivID) {
            this.generateColonizeData();
            return false;
        }
        if (CFG.game.getCiv(this.iCivID).isInConstruction(nFromProvinceID, ConstructionType.PORT) != 0) {
            return false;
        }
        if (BuildingsManager.constructPort(nFromProvinceID, this.iCivID)) {
            return false;
        }
        this.lockTreasury_Port(nFromProvinceID);
        return false;
    }
    
    protected final void lockTreasury() {
        final int colonizeCost = (int)(DiplomacyManager.getColonizeCost(this.iColonizeProvinceID, this.iCivID) * 1.05f);
        CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = Math.max(CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury, colonizeCost);
        if (CFG.game.getCiv(this.iCivID).iBudget > 0) {
            if (CFG.game.getCiv(this.iCivID).getMoney() > 0L && CFG.game.getCiv(this.iCivID).getMoney() < colonizeCost) {
                this.iObsolate = Math.max(this.iObsolate, Math.max(2, (int)Math.ceil(CFG.game.getCiv(this.iCivID).getMoney() / (float)colonizeCost)));
            }
            else {
                this.iObsolate = Math.max(2, this.iObsolate);
            }
        }
    }
    
    protected final void lockTreasury_Port(final int nProvinceID) {
        final int colonizeCost = (int)(BuildingsManager.getPort_BuildCost(CFG.game.getProvince(nProvinceID).getLevelOfPort() + 1, nProvinceID) * 1.05f);
        CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury = Math.max(CFG.game.getCiv(this.iCivID).civGameData.iLockTreasury, colonizeCost);
        if (CFG.game.getCiv(this.iCivID).iBudget > 0) {
            if (CFG.game.getCiv(this.iCivID).getMoney() > 0L && CFG.game.getCiv(this.iCivID).getMoney() < colonizeCost) {
                this.iObsolate = Math.max(this.iObsolate, Math.max(2, (int)Math.ceil(CFG.game.getCiv(this.iCivID).getMoney() / (float)colonizeCost)));
            }
            else {
                this.iObsolate = Math.max(2, this.iObsolate);
            }
        }
    }
}
