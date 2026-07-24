// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Build_Port extends AI_Build
{
    private List<Integer> lBuildCost;
    private List<Boolean> haveAccessToBasins;
    
    protected AI_Build_Port(final int nCivID, final long nMoney) {
        super(nCivID, nMoney);
        this.lBuildCost = new ArrayList<Integer>();
        this.haveAccessToBasins = new ArrayList<Boolean>();
        try {
            for (int i = 0; i < BuildingsManager.getPort_MaxLevel(); ++i) {
                this.lBuildCost.add(BuildingsManager.getPort_BuildCost(i + 1, CFG.game.getCiv(nCivID).getProvinceID(0)));
                this.lProvincesToBuild.add(new ArrayList<Integer>());
            }
            if (nMoney >= this.lBuildCost.get(0)) {
                for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).isOccupied() && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getProvinceStability() > CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MIN_STABILITY && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getRevolutionaryRisk() <= CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MAX_REV_RISK && BuildingsManager.canBuildPort(CFG.game.getCiv(nCivID).getProvinceID(i)) && CFG.game.getCiv(nCivID).isInConstruction(CFG.game.getCiv(nCivID).getProvinceID(i), ConstructionType.PORT) == 0) {
                        try {
                            if (nMoney >= this.lBuildCost.get(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getLevelOfPort())) {
                                this.lProvincesToBuild.get(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getLevelOfPort()).add(CFG.game.getCiv(nCivID).getProvinceID(i));
                                ++this.iProvincesToBuild_NumOfElements;
                                this.iMaxDangerLevel = Math.max(this.iMaxDangerLevel, CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getDangerLevel());
                            }
                        }
                        catch (IndexOutOfBoundsException ex2) {}
                    }
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
    }
    
    @Override
    protected int getNumOfAlreadyBuilt(final int nCivID) {
        return CFG.game.getCiv(nCivID).iNumOf_Libraries;
    }
    
    @Override
    protected boolean build(final int nCivID, final int iteration, boolean out) {
        int iBestProvinceID = -1;
        float iBestProvinceID_Score = 0.0f;
        for (int i = 0; i < CFG.map.iNumOfBasins; ++i) {
            this.haveAccessToBasins.add(false);
        }
        for (int i = CFG.game.getCiv(nCivID).getSeaAccess_Provinces_Size() - 1; i >= 0; --i) {
            for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(nCivID).getSeaAccess_Provinces().get(i)).getNeighboringSeaProvincesSize(); ++j) {
                this.haveAccessToBasins.set(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getSeaAccess_Provinces().get(i)).getNeighboringSeaProvinces(j)).getBasinID(), true);
            }
        }
        for (int i = this.lProvincesToBuild.size() - 1; i >= 0; --i) {
            for (int j = this.lProvincesToBuild.get(i).size() - 1; j >= 0; --j) {
                if (iBestProvinceID < 0) {
                    iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
                    iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
                }
                else if (this.getProvinceBuildScore(nCivID, this.lProvincesToBuild.get(i).get(j)) > iBestProvinceID_Score) {
                    iBestProvinceID = this.lProvincesToBuild.get(i).get(j);
                    iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
                }
            }
        }
        if (iBestProvinceID >= 0 && BuildingsManager.constructPort(iBestProvinceID, nCivID)) {
            out = true;
        }
        this.haveAccessToBasins.clear();
        return out;
    }
    
    protected float getProvinceBuildScore(final int nCivID, final int nProvinceID) {
        if (this.civRegion_HaveBuiltPort(nCivID, nProvinceID)) {
            return CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation() / (float)CFG.game.getGameScenarios().getScenario_StartingPopulation() * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE + CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE * CFG.game.getProvince(nProvinceID).getProvinceStability()) * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_DANGER_SCORE * CFG.game.getProvince(nProvinceID).getDangerLevel() / this.iMaxDangerLevel) * (1.0f - CFG.game.getProvince(nProvinceID).getRevolutionaryRisk());
        }
        return CFG.game.getGameScenarios().getScenario_StartingPopulation() * (1.0f + CFG.game.getProvince(nProvinceID).getGrowthRate_Population() * 10.0f);
    }
    
    protected boolean civRegion_HaveBuiltPort(final int nCivID, final int nProvinceID) {
        try {
            return CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCivRegion(CFG.game.getProvince(nProvinceID).getCivRegionID()).getSeaAccess_HavePort();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return true;
        }
        catch (NullPointerException ex2) {
            CFG.exceptionStack(ex2);
            return true;
        }
    }
    
    protected boolean haveAccessToBasinWithoutPort(final int nProvinceID) {
        boolean out = false;
        for (int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++i) {
            if (!this.haveAccessToBasins.get(CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getBasinID())) {
                out = true;
                break;
            }
        }
        return out;
    }
}
