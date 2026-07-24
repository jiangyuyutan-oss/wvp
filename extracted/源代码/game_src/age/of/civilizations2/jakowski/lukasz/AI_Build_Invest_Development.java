// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class AI_Build_Invest_Development extends AI_Build
{
    private List<Integer> lProvincesToInvest;
    private float fReserve;
    private int iMaxPop;
    
    protected AI_Build_Invest_Development(final int nCivID, final long nMoney) {
        super(nCivID, nMoney);
        this.lProvincesToInvest = new ArrayList<Integer>();
        this.fReserve = 1.0f;
        this.iMaxPop = 1;
        this.fReserve = 1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_RESRVE_RAND / 100.0f + CFG.oR.nextInt(CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_RESRVE_RAND) / 100.0f;
        try {
            for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                if (!CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).isOccupied() && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getProvinceStability() > CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MIN_STABILITY && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getRevolutionaryRisk() <= CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_MAX_REV_RISK && !CFG.game.getCiv(nCivID).isInvestOrganized_Development(CFG.game.getCiv(nCivID).getProvinceID(i)) && CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getDevelopmentLevel() / CFG.game.getCiv(nCivID).getTechnologyLevel() < 0.95f) {
                    this.lProvincesToInvest.add(CFG.game.getCiv(nCivID).getProvinceID(i));
                    this.iMaxDangerLevel = Math.max(this.iMaxDangerLevel, CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getDangerLevel());
                    this.iMaxPop = Math.max(this.iMaxPop, CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getPopulation());
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
    }
    
    @Override
    protected boolean build(final int nCivID, int iteration, boolean out) {
        int iBestProvinceID = -1;
        float iBestProvinceID_Score = 0.0f;
        for (int i = this.lProvincesToInvest.size() - 1; i >= 0; --i) {
            if (iBestProvinceID < 0) {
                iBestProvinceID = this.lProvincesToInvest.get(i);
                iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
            }
            else if (this.getProvinceBuildScore(nCivID, this.lProvincesToInvest.get(i)) > iBestProvinceID_Score) {
                iBestProvinceID = this.lProvincesToInvest.get(i);
                iBestProvinceID_Score = this.getProvinceBuildScore(nCivID, iBestProvinceID);
            }
        }
        if (iBestProvinceID >= 0) {
            int maxInvestmentGold = (int)Math.min(this.getMoney(nCivID), DiplomacyManager.invest_MaxDevelopment_Gold(iBestProvinceID, nCivID));
            final int minNumOfInvests = (int)Math.min(Math.floor(CFG.game.getCiv(nCivID).getMovePoints() / 12), CFG.game.getCiv(nCivID).getNumOfProvinces() / 10);
            if (iteration == 0 && minNumOfInvests > 1 && CFG.oR.nextInt(100) < CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_SECOND_INVEST_CHANCE) {
                maxInvestmentGold *= (int)(1.0f - CFG.oR.nextInt(Math.max(2, CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_SECOND_INVEST_MAX_PERC)) / 100.0f);
            }
            if (DiplomacyManager.investDevelopment(iBestProvinceID, nCivID, maxInvestmentGold)) {
                out = true;
                if (this.getMoney(nCivID) > 10L && 8 <= CFG.game.getCiv(nCivID).getMovePoints()) {
                    int tSize = 0;
                    for (int j = this.lProvincesToInvest.size() - 1; j >= 0; --j) {
                        if (this.lProvincesToInvest.get(j) == iBestProvinceID) {
                            this.lProvincesToInvest.remove(j);
                        }
                        else {
                            ++tSize;
                        }
                    }
                    if (tSize > 0 && iteration < 4) {
                        return this.build(nCivID, ++iteration, out);
                    }
                }
            }
        }
        return out;
    }
    
    protected float getProvinceBuildScore(final int nCivID, final int nProvinceID) {
        return (CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation() / (float)this.iMaxPop * CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_POP_SCORE + CFG.game.getProvince(nProvinceID).getDevelopmentLevel() / CFG.game.getCiv(nCivID).getTechnologyLevel() * CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_DEVELOPMENT_SCORE + (1.0f - Math.min(1.0f, CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation() / (float)CFG.game.getProvince(nProvinceID).getEconomy())) * CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_INVEST_POP_ECO_DIFFERENCE_SCORE) * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE + CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_STABILITY_SCORE * CFG.game.getProvince(nProvinceID).getProvinceStability()) * (1.0f - CFG.game.getCiv(nCivID).civGameData.civPersonality.BUILD_DANGER_SCORE * CFG.game.getProvince(nProvinceID).getDangerLevel() / this.iMaxDangerLevel) * (1.0f - CFG.game.getProvince(nProvinceID).getRevolutionaryRisk()) * (0.575f + 0.425f * CFG.game.getProvince(nProvinceID).getDevelopmentLevel() / CFG.game.getCiv(nCivID).getTechnologyLevel());
    }
    
    @Override
    protected long getMoney(final int nCivID) {
        if (CFG.game.getCiv(nCivID).getMoney() < AI_Style.getMoney_MinReserve(nCivID)) {
            return 0L;
        }
        return (long)(CFG.game.getCiv(nCivID).getMoney() - AI_Style.getMoney_MinReserve(nCivID) * this.fReserve);
    }
}
