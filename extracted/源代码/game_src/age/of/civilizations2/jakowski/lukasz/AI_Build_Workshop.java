// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Build_Workshop extends AI_Build
{
    private List<Integer> lBuildCost;
    
    protected AI_Build_Workshop(final int nCivID, final long nMoney) {
        super(nCivID, nMoney);
        this.lBuildCost = new ArrayList<Integer>();
        try {
            for (int i = 0; i < BuildingsManager.getWorkshop_MaxLevel(); ++i) {
                this.lBuildCost.add(BuildingsManager.getWorkshop_BuildCost(i + 1, CFG.game.getCiv(nCivID).getProvinceID(0)));
                this.lProvincesToBuild.add(new ArrayList<Integer>());
            }
            if (nMoney >= this.lBuildCost.get(0)) {
                for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).isOccupied() && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getProvinceStability() > CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MIN_STABILITY && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getRevolutionaryRisk() <= CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MAX_REV_RISK && BuildingsManager.canBuildWorkshop(CFG.game.getCiv(nCivID).getProvinceID(i)) && CFG.game.getCiv(nCivID).isInConstruction(CFG.game.getCiv(nCivID).getProvinceID(i), ConstructionType.WORKSHOP) == 0) {
                        try {
                            if (nMoney >= this.lBuildCost.get(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getLevelOfWorkshop())) {
                                this.lProvincesToBuild.get(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getLevelOfWorkshop()).add(CFG.game.getCiv(nCivID).getProvinceID(i));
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
        return CFG.game.getCiv(nCivID).iNumOf_Workshops;
    }
    
    @Override
    protected boolean build(final int nCivID, int iteration, boolean out) {
        int iBestProvinceID = -1;
        float iBestProvinceID_Score = 0.0f;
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
        if (iBestProvinceID >= 0 && BuildingsManager.constructWorkshop(iBestProvinceID, nCivID)) {
            out = true;
            if (this.getMoney(nCivID) > this.lBuildCost.get(0) && BuildingsManager.getWorkshop_BuildMovementCost(1) <= CFG.game.getCiv(nCivID).getMovePoints()) {
                int tSize = 0;
                for (int k = this.lProvincesToBuild.size() - 1; k >= 0; --k) {
                    for (int l = this.lProvincesToBuild.get(k).size() - 1; l >= 0; --l) {
                        if (this.lProvincesToBuild.get(k).get(l) == iBestProvinceID) {
                            this.lProvincesToBuild.get(k).remove(l);
                        }
                        else {
                            ++tSize;
                        }
                    }
                }
                if (tSize > 0 && iteration < 4) {
                    return this.build(nCivID, ++iteration, out);
                }
            }
        }
        return out;
    }
    
    protected float getProvinceBuildScore(final int nCivID, final int nProvinceID) {
        return (CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation() * CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_WORKSHOP_POP_SCORE + CFG.game.getProvince(nProvinceID).getEconomy() * CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_WORKSHOP_ECO_SCORE) * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE + CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE * CFG.game.getProvince(nProvinceID).getProvinceStability()) * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_DANGER_SCORE * CFG.game.getProvince(nProvinceID).getDangerLevel() / this.iMaxDangerLevel) * (1.0f - CFG.game.getProvince(nProvinceID).getRevolutionaryRisk());
    }
}
