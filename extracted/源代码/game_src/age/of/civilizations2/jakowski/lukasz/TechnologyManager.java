// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class TechnologyManager
{
    protected static final float MAX_TECHNOLOGY_LEVEL = 2.0f;
    protected static final int POINTS_PER_LEVEL_BASE = 500;
    protected static final float POINTS_PER_LEVEL_PROVINCES = 52.45487f;
    protected static float fAverageTechLevel;
    protected static final float MIGRATE_RESEARCH_PROGRESS = 0.1f;
    protected static final float MIGRATE_RESEARCH_PROGRESS_NOT_CAPITAL = 0.05f;
    
    protected static final void updateAverageTechLevel() {
        TechnologyManager.fAverageTechLevel = 1.0f;
        int numOfCivs = 1;
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                TechnologyManager.fAverageTechLevel += CFG.game.getCiv(i).getTechnologyLevel();
                ++numOfCivs;
            }
        }
        TechnologyManager.fAverageTechLevel /= numOfCivs;
    }
    
    protected static final int getResearch_NextLevel(final int nCivID) {
        return (int)(Math.pow(500.0f + 52.45487f * CFG.game.getCiv(nCivID).getNumOfProvinces() + CFG.game.getGameScenarios().getScenario_StartingPopulation() * 0.719174f * (CFG.game.getCiv(nCivID).getTechnologyLevel() + 0.01f + 0.287643f * CFG.game.getCiv(nCivID).getTechnologyLevel()), 0.7462489f + 0.284985f * CFG.game.getCiv(nCivID).getTechnologyLevel() + (CFG.game.getCiv(nCivID).getTechnologyLevel() * 1.086845f + 0.01f) / 8.618698f) * CFG.game.getCiv(nCivID).getTechnologyLevel() / TechnologyManager.fAverageTechLevel * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nCivID).getIdeologyID()).RESEARCH_COST);
    }
    
    protected static final void updateResearch() {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0 && CFG.game.getCiv(i).getTechnologyLevel() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).CIVILIZE_TECH_LEVEL) {
                CFG.game.getCiv(i).addResearchProgress(getResearch_NextLevel(i) * (0.0011254f + CFG.oR.nextInt(545) / 10000.0f) * (0.325f + 0.675f * (1.0f - CFG.game.getCiv(i).getTechnologyLevel() / CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).CIVILIZE_TECH_LEVEL)));
            }
            updateResearch(i);
        }
        updateAverageTechLevel();
    }
    
    protected static final void updateResearch(final int nCivID) {
        updateReseatchOfCiv(nCivID, 0);
        updateAverageTechLevel();
    }
    
    private static final void updateReseatchOfCiv(final int i, int iterration) {
        if (CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.game.getCiv(i).getResearchProgress() > getResearch_NextLevel(i)) {
            CFG.game.getCiv(i).setResearchProgress(CFG.game.getCiv(i).getResearchProgress() - getResearch_NextLevel(i));
            CFG.game.getCiv(i).setTechnologyLevel_INT(CFG.game.getCiv(i).getTechnologyLevel_INT() + 1);
            CFG.game.getCiv(i).setGoldenAge_Science(CFG.game.getCiv(i).getGoldenAge_Science() + 250);
            CFG.game.getCiv(i).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_TechResearched(i));
            if (CFG.game.getCiv(i).getControlledByPlayer()) {
                final int tID = CFG.game.getPlayerID_ByCivID(i);
                if (tID >= 0 && tID < CFG.game.getPlayersSize()) {
                    CFG.game.getPlayer(tID).buildMetProvinces_BasedOnDistance();
                }
            }
            if (iterration++ < 5) {
                updateReseatchOfCiv(i, iterration);
            }
        }
    }
    
    protected static final void updateCivs_ResearchProgress() {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                CFG.game.getCiv(i).addResearchProgress(CFG.game_NextTurnUpdate.getResearchSpendings(i, CFG.game.getCiv(i).iBudget) * (1.0f + CFG.game.getCiv(i).getModifier_Research()));
                for (int j = 0; j < CFG.game.getCiv(i).getNumOfProvinces(); ++j) {
                    if (CFG.game.getProvince(CFG.game.getCiv(i).getProvinceID(j)).getLevelOfLibrary() > 0 && !CFG.game.getProvince(CFG.game.getCiv(i).getProvinceID(j)).isOccupied()) {
                        CFG.game.getCiv(i).addResearchProgress(CFG.game.getProvince(CFG.game.getCiv(i).getProvinceID(j)).getPopulationData().getPopulation() / (float)BuildingsManager.getLibrary_ResearchPerPopulation(CFG.game.getProvince(CFG.game.getCiv(i).getProvinceID(j)).getLevelOfLibrary()) * CFG.game.getProvince(CFG.game.getCiv(i).getProvinceID(j)).getProvinceStability());
                    }
                }
            }
        }
        updateResearch();
    }
    
    protected static final void updateCivs_ResearchProgress_Migrate(final int nCivID, final int nProvinceID) {
        if (CFG.game.getCiv(nCivID).getNumOfProvinces() > 0) {
            CFG.game.getCiv(nCivID).addResearchProgress(getResearch_NextLevel(nCivID) * (CFG.game.getProvince(nProvinceID).getIsCapital() ? 0.1f : 0.05f));
        }
        updateResearch(nCivID);
    }
    
    static {
        TechnologyManager.fAverageTechLevel = 0.5f;
    }
}
