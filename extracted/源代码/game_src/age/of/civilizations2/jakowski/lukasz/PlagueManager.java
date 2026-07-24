// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import java.util.Iterator;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class PlagueManager
{
    protected static final int PLAGUE_PAUSE_FOR_X_TURNS = 38;
    private List<Plagues_GameData> lPlagues;
    private int iPlaguesSize;
    protected List<Plague_GameData> lPlagues_INGAME;
    protected static final int OUTBREAK_RANDOM = 12500;
    protected static final int OUTBREAK_MODIFY = 1000000;
    
    protected final void runPlagues() {
        try {
            for (int i = this.lPlagues_INGAME.size() - 1; i >= 0; --i) {
                this.lPlagues_INGAME.get(i).runDisease();
            }
            try {
                for (int i = this.lPlagues_INGAME.size() - 1; i >= 0; --i) {
                    final Plague_GameData plague_GameData = this.lPlagues_INGAME.get(i);
                    final int iDurationTurnsLeft = plague_GameData.iDurationTurnsLeft - 1;
                    plague_GameData.iDurationTurnsLeft = iDurationTurnsLeft;
                    if (iDurationTurnsLeft < 1 && this.lPlagues_INGAME.get(i).lProvinces_Active.size() == 0) {
                        for (int k = i + 1; k < this.lPlagues_INGAME.size(); ++k) {
                            for (int o = 0; o < this.lPlagues_INGAME.get(k).lProvinces_Active.size(); ++o) {
                                if (CFG.game.getProvince(this.lPlagues_INGAME.get(k).lProvinces_Active.get(o)).saveProvinceData.provincePlague != null && CFG.game.getProvince(this.lPlagues_INGAME.get(k).lProvinces_Active.get(o)).saveProvinceData.provincePlague.iPlagueID_InGame == this.lPlagues_INGAME.get(k).getPlagueID_InGame()) {
                                    final PlagueProvince_GameData provincePlague = CFG.game.getProvince(this.lPlagues_INGAME.get(k).lProvinces_Active.get(o)).saveProvinceData.provincePlague;
                                    --provincePlague.iPlagueID_InGame;
                                }
                            }
                            this.lPlagues_INGAME.get(k).setPlagueID_InGame(this.lPlagues_INGAME.get(k).getPlagueID_InGame() - 1);
                        }
                        this.lPlagues_INGAME.remove(i);
                    }
                }
            }
            catch (IndexOutOfBoundsException ex) {
                CFG.exceptionStack(ex);
            }
            catch (NullPointerException e) {
                CFG.exceptionStack(e);
            }
            for (int i = this.lPlagues_INGAME.size() - 1; i >= 0; --i) {
                this.lPlagues_INGAME.get(i).spreadDisease();
            }
            this.startDisease();
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
        catch (NullPointerException ex2) {
            CFG.exceptionStack(ex2);
        }
    }
    
    protected final void startDisease() {
        int tRandScore = CFG.oR.nextInt(12500);
        if (tRandScore < 12500.0f * CFG.gameAges.getAge_DiseaseChance(Game_Calendar.CURRENT_AGEID)) {
            final List<Integer> tempIDsToSpawn = new ArrayList<Integer>();
            int tScoreTotal = 0;
            for (int i = 0; i < this.iPlaguesSize; ++i) {
                if (Game_Calendar.currentYear >= this.lPlagues.get(i).BeginningYear && Game_Calendar.currentYear <= this.lPlagues.get(i).EndYear) {
                    tempIDsToSpawn.add(i);
                    tScoreTotal += (int)(this.lPlagues.get(i).OUTBREAK_CHANCE * 1000000.0f);
                }
            }
            if (tempIDsToSpawn.size() > 0) {
                int spawnID = 0;
                if (tScoreTotal > 0) {
                    int j = tempIDsToSpawn.size() - 1;
                    int tCurrentScore = 0;
                    while (j >= 0) {
                        tCurrentScore += (int)(this.lPlagues.get(tempIDsToSpawn.get(j)).OUTBREAK_CHANCE * 1000000.0f);
                        tRandScore = CFG.oR.nextInt(tScoreTotal);
                        if (tCurrentScore > tRandScore) {
                            spawnID = j;
                            break;
                        }
                        --j;
                    }
                }
                else {
                    spawnID = CFG.oR.nextInt(tempIDsToSpawn.size());
                }
                this.startDisease(tempIDsToSpawn.get(spawnID));
            }
        }
    }
    
    protected final void startDisease(final int nID) {
        int nOutbreakProvinces = this.lPlagues.get(nID).OUTBREAK_PROVINCES;
        if (this.lPlagues.get(nID).OUTBREAK_PROVINCES_EXTRA > 0) {
            nOutbreakProvinces += CFG.oR.nextInt(this.lPlagues.get(nID).OUTBREAK_PROVINCES_EXTRA);
        }
        final List<Integer> lPossibleProvinces = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getWasteland() < 0 && !CFG.game.getProvince(i).getSeaProvince() && CFG.game.getProvince(i).getCivID() > 0 && CFG.game.getProvince(i).saveProvinceData.provincePlague == null && Game_Calendar.TURN_ID - CFG.game.getProvince(i).saveProvinceData.iLastPlagueTurnID > 38) {
                lPossibleProvinces.add(i);
            }
        }
        if (lPossibleProvinces.size() > 0) {
            final List<Integer> lSpreadPropositions = new ArrayList<Integer>();
            int nToCheck = 8 + (int)(10.0f * Math.min(this.lPlagues.get(nID).DEATH_RATE_MIN, 1.0f));
            while (lPossibleProvinces.size() > 0 && nToCheck-- > 0) {
                final int tRandID = CFG.oR.nextInt(lPossibleProvinces.size());
                lSpreadPropositions.add(lPossibleProvinces.get(tRandID));
                lPossibleProvinces.remove(tRandID);
            }
            lPossibleProvinces.clear();
            if (lSpreadPropositions.size() > 0) {
                final List<Float> lSpreadPropositions_Score = new ArrayList<Float>();
                int tMaxPopulation = 0;
                int tMaxEconomy = 0;
                float tMaxDevelopemnt = 0.0f;
                float tMaxHappiness = 0.0f;
                for (int j = lSpreadPropositions.size() - 1; j >= 0; --j) {
                    if (CFG.game.getProvince(lSpreadPropositions.get(j)).getPopulationData().getPopulation() > tMaxPopulation) {
                        tMaxPopulation = CFG.game.getProvince(lSpreadPropositions.get(j)).getPopulationData().getPopulation();
                    }
                    if (CFG.game.getProvince(lSpreadPropositions.get(j)).getEconomy() > tMaxEconomy) {
                        tMaxEconomy = CFG.game.getProvince(lSpreadPropositions.get(j)).getEconomy();
                    }
                    if (CFG.game.getProvince(lSpreadPropositions.get(j)).getDevelopmentLevel() > tMaxDevelopemnt) {
                        tMaxDevelopemnt = CFG.game.getProvince(lSpreadPropositions.get(j)).getDevelopmentLevel();
                    }
                    if (CFG.game.getProvince(lSpreadPropositions.get(j)).getHappiness() > tMaxHappiness) {
                        tMaxHappiness = CFG.game.getProvince(lSpreadPropositions.get(j)).getHappiness();
                    }
                }
                for (int j = lSpreadPropositions.size() - 1; j >= 0; --j) {
                    lSpreadPropositions_Score.add(this.lPlagues.get(nID).OUTBREAK_SCORE_POPULATION * CFG.game.getProvince(lSpreadPropositions.get(j)).getPopulationData().getPopulation() / tMaxPopulation + this.lPlagues.get(nID).OUTBREAK_SCORE_ECONOMY * CFG.game.getProvince(lSpreadPropositions.get(j)).getEconomy() / tMaxEconomy + (this.lPlagues.get(nID).OUTBREAK_SCORE_DEVELOPMENT_LOW - this.lPlagues.get(nID).OUTBREAK_SCORE_DEVELOPMENT_LOW * CFG.game.getProvince(lSpreadPropositions.get(j)).getDevelopmentLevel() / tMaxDevelopemnt) + this.lPlagues.get(nID).OUTBREAK_SCORE_DEVELOPMENT * CFG.game.getProvince(lSpreadPropositions.get(j)).getDevelopmentLevel() / tMaxDevelopemnt + (this.lPlagues.get(nID).OUTBREAK_SCORE_HAPPINESS_LOW - this.lPlagues.get(nID).OUTBREAK_SCORE_HAPPINESS_LOW * CFG.game.getProvince(lSpreadPropositions.get(j)).getHappiness() / tMaxHappiness) + this.lPlagues.get(nID).OUTBREAK_SCORE_HAPPINESS * CFG.game.getProvince(lSpreadPropositions.get(j)).getHappiness() / tMaxHappiness);
                }
                int tBestID = 0;
                for (int k = lSpreadPropositions_Score.size() - 1; k > 0; --k) {
                    if (lSpreadPropositions_Score.get(tBestID) < lSpreadPropositions_Score.get(k)) {
                        tBestID = k;
                    }
                }
                final int nPlagueID_InGame = this.lPlagues_INGAME.size();
                this.lPlagues_INGAME.add(new Plague_GameData(lSpreadPropositions.get(tBestID), this.lPlagues.get(nID).getName(), this.lPlagues.get(nID).fR, this.lPlagues.get(nID).fG, this.lPlagues.get(nID).fB, nPlagueID_InGame, this.lPlagues.get(nID).DEATH_RATE_MIN + CFG.oR.nextInt((int)(this.lPlagues.get(nID).DEATH_RATE_EXTRA * 100000.0f + 1.0f)) / 100000.0f, this.lPlagues.get(nID).DURATION_TURNS_MIN + ((this.lPlagues.get(nID).DURATION_TURNS_EXTRA > 0) ? CFG.oR.nextInt(this.lPlagues.get(nID).DURATION_TURNS_EXTRA) : 0), this.lPlagues.get(nID).EXPANSION_MODIFIER + CFG.oR.nextInt((int)(this.lPlagues.get(nID).EXPANSION_MODIFIER_EXTRA * 100000.0f + 1.0f)) / 100000.0f));
                try {
                    CFG.historyManager.addHistoryLog(new HistoryLog_Disease(lSpreadPropositions.get(tBestID)));
                }
                catch (NullPointerException ex) {}
                catch (IndexOutOfBoundsException ex2) {}
                lSpreadPropositions.clear();
                lSpreadPropositions_Score.clear();
                if (--nOutbreakProvinces > 0) {
                    this.lPlagues_INGAME.get(nPlagueID_InGame).spreadDisease(nOutbreakProvinces);
                }
            }
        }
    }
    
    protected PlagueManager() {
        this.lPlagues = new ArrayList<Plagues_GameData>();
        this.iPlaguesSize = 0;
        this.lPlagues_INGAME = new ArrayList<Plague_GameData>();
        this.loadPlagues();
    }
    
    protected final void loadPlagues() {
        this.lPlagues = new ArrayList<Plagues_GameData>();
        try {
            final FileHandle fileList = Gdx.files.internal("game/Diseases.json");
            final String fileContent = fileList.readString();
            final Json json = new Json();
            json.setElementType(ConfigDiseasesData.class, "Disease", Data_Diseases.class);
            ConfigDiseasesData data = new ConfigDiseasesData();
            data = json.fromJson(ConfigDiseasesData.class, fileContent);
            for (final Object e : data.Disease) {
                final Data_Diseases tempData = (Data_Diseases)e;
                this.lPlagues.add(new Plagues_GameData(tempData.Name, tempData.BeginningYear, tempData.EndYear, tempData.DURATION_TURNS_MIN, tempData.DURATION_TURNS_EXTRA, tempData.DEATH_RATE_MIN, tempData.DEATH_RATE_EXTRA, tempData.EXPANSION_MODIFIER, tempData.EXPANSION_MODIFIER_EXTRA, tempData.R, tempData.G, tempData.B, tempData.OUTBREAK_CHANCE, tempData.OUTBREAK_PROVINCES, tempData.OUTBREAK_PROVINCES_EXTRA, tempData.OUTBREAK_SCORE_POPULATION, tempData.OUTBREAK_SCORE_ECONOMY, tempData.OUTBREAK_SCORE_DEVELOPMENT, tempData.OUTBREAK_SCORE_HAPPINESS, tempData.OUTBREAK_SCORE_DEVELOPMENT_LOW, tempData.OUTBREAK_SCORE_HAPPINESS_LOW));
            }
        }
        catch (GdxRuntimeException ex) {
            CFG.exceptionStack(ex);
        }
        this.iPlaguesSize = this.lPlagues.size();
    }
    
    protected final Plagues_GameData getPlague(final int nID) {
        return this.lPlagues.get(nID);
    }
    
    protected final Color getPlagueColor(final int nID, final float nAlpha) {
        return new Color(this.lPlagues.get(nID).fR, this.lPlagues.get(nID).fG, this.lPlagues.get(nID).fB, nAlpha);
    }
    
    protected final Plague_GameData getPlague_InGame(final int nID) {
        return this.lPlagues_INGAME.get(nID);
    }
    
    protected final Color getPlagueColor_InGame(final int nProvinceID, final int nID, final float nAlpha) {
        return new Color(this.lPlagues_INGAME.get(nID).fR, this.lPlagues_INGAME.get(nID).fG, this.lPlagues_INGAME.get(nID).fB, nAlpha * (0.625f + 0.375f * this.lPlagues_INGAME.get(nID).getDurationPercLEFT((int)CFG.game.getProvince(nProvinceID).saveProvinceData.provincePlague.iDurationTurnsLeft)));
    }
    
    protected final Color getPlagueColor_InGame(final int nID, final float nAlpha) {
        return new Color(this.lPlagues_INGAME.get(nID).fR, this.lPlagues_INGAME.get(nID).fG, this.lPlagues_INGAME.get(nID).fB, nAlpha);
    }
    
    protected final int getPlaguesSize() {
        return this.iPlaguesSize;
    }
    
    protected static class ConfigDiseasesData
    {
        protected String Age_of_Civilizations;
        protected ArrayList Disease;
    }
    
    protected static class Data_Diseases
    {
        protected String Name;
        protected int BeginningYear;
        protected int EndYear;
        protected float OUTBREAK_CHANCE;
        protected int OUTBREAK_PROVINCES;
        protected int OUTBREAK_PROVINCES_EXTRA;
        protected float OUTBREAK_SCORE_POPULATION;
        protected float OUTBREAK_SCORE_ECONOMY;
        protected float OUTBREAK_SCORE_DEVELOPMENT;
        protected float OUTBREAK_SCORE_HAPPINESS;
        protected float OUTBREAK_SCORE_DEVELOPMENT_LOW;
        protected float OUTBREAK_SCORE_HAPPINESS_LOW;
        protected int DURATION_TURNS_MIN;
        protected int DURATION_TURNS_EXTRA;
        protected float DEATH_RATE_MIN;
        protected float DEATH_RATE_EXTRA;
        protected float EXPANSION_MODIFIER;
        protected float EXPANSION_MODIFIER_EXTRA;
        protected int R;
        protected int G;
        protected int B;
    }
}
