// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.IOException;
import com.badlogic.gdx.graphics.Color;
import java.util.Random;
import java.util.Iterator;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Game_Scenarios
{
    protected static int SCENARIOS_SIZE;
    private List<String> lScenarios_TagsList;
    private List<Boolean> isInternal;
    private List<String> lScenarios_Names;
    private List<Integer> lScenarios_CivNum;
    private List<String> lScenarios_Authors;
    private List<Integer> lScenarios_Age;
    private List<Integer> lScenarios_Year;
    private List<Integer> lScenarios_Month;
    private List<Integer> lScenarios_Day;
    private List<String> lScenarios_Wikis;
    private int iScenario_StartingArmyInCapitals;
    private int iScenario_NeutralArmy;
    private int iScenario_StartingPopulation;
    private int iScenario_StartingEconomy;
    private int iScenario_StartingMoney;
    private float iScenario_PopulationGrowthRate_Modifier;
    private float iScenario_EconomyGrowthRate_Modifier;
    private float iScenario_DiseasesDeathRate_Modifier;
    private String sScenario_ActivePallet_TAG;
    protected String sActiveScenarioTag;
    protected static final float PERC_OF_POPULATION_REQUIRED_TO_GET_A_CORE = 0.18f;
    
    Game_Scenarios() {
        this.lScenarios_TagsList = new ArrayList<String>();
        this.isInternal = new ArrayList<Boolean>();
        this.lScenarios_Names = new ArrayList<String>();
        this.lScenarios_CivNum = new ArrayList<Integer>();
        this.lScenarios_Authors = new ArrayList<String>();
        this.lScenarios_Age = new ArrayList<Integer>();
        this.lScenarios_Year = new ArrayList<Integer>();
        this.lScenarios_Month = new ArrayList<Integer>();
        this.lScenarios_Day = new ArrayList<Integer>();
        this.lScenarios_Wikis = new ArrayList<String>();
        this.iScenario_StartingArmyInCapitals = 750;
        this.iScenario_NeutralArmy = 150;
        this.iScenario_StartingPopulation = 65000;
        this.iScenario_StartingEconomy = 32000;
        this.iScenario_StartingMoney = 4500;
        this.iScenario_PopulationGrowthRate_Modifier = 0.0f;
        this.iScenario_EconomyGrowthRate_Modifier = 0.0f;
        this.iScenario_DiseasesDeathRate_Modifier = 0.0f;
        this.sScenario_ActivePallet_TAG = null;
        this.sActiveScenarioTag = "";
    }
    
    protected final void loadGame_Scenarios(final boolean initMap) {
        if (Game_Scenarios.SCENARIOS_SIZE > 0 || this.lScenarios_TagsList.size() > 0) {
            this.disposeScenarios();
        }
        String defaultScenario = null;
        String[] tagsSPLITED = null;
        if (CFG.isDesktop()) {
            final List<String> tempFiles = CFG.getFileNames("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/");
            for (int i = 0, iSize = tempFiles.size(); i < iSize; ++i) {
                if (tempFiles.get(i).equals("Age_of_Civilizations")) {
                    tempFiles.remove(i);
                    break;
                }
            }
            tagsSPLITED = new String[tempFiles.size()];
            for (int i = 0, iSize = tempFiles.size(); i < iSize; ++i) {
                tagsSPLITED[i] = tempFiles.get(i);
            }
        }
        else {
            final FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            tagsSPLITED = tempT.split(";");
        }
        final List<String> tempScenarios_TagsList = new ArrayList<String>();
        final List<Boolean> tempIsInternal = new ArrayList<Boolean>();
        final List<String> tempScenarios_Names = new ArrayList<String>();
        final List<Integer> tempScenarios_CivNum = new ArrayList<Integer>();
        final List<String> tempScenarios_Authors = new ArrayList<String>();
        final List<Integer> tempScenarios_Age = new ArrayList<Integer>();
        final List<Integer> tempScenarios_Year = new ArrayList<Integer>();
        final List<Integer> tempScenarios_Month = new ArrayList<Integer>();
        final List<Integer> tempScenarios_Day = new ArrayList<Integer>();
        final List<String> tempScenarios_Wikis = new ArrayList<String>();
        for (int j = 0, iSize2 = tagsSPLITED.length; j < iSize2; ++j) {
            tempScenarios_TagsList.add(tagsSPLITED[j]);
            tempIsInternal.add(true);
        }
        for (int j = 0; j < tempScenarios_TagsList.size(); ++j) {
            try {
                CFG.ConfigScenarioInfo data = new CFG.ConfigScenarioInfo();
                final Json json = new Json();
                json.setElementType(CFG.ConfigScenarioInfo.class, "Data_Scenario_Info", CFG.Data_Scenario_Info.class);
                data = json.fromJson(CFG.ConfigScenarioInfo.class, Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + tempScenarios_TagsList.get(j) + "/" + tempScenarios_TagsList.get(j) + "_INFO" + ".json").reader("UTF8"));
                final Iterator iterator = data.Data_Scenario_Info.iterator();
                if (iterator.hasNext()) {
                    final Object e = iterator.next();
                    final CFG.Data_Scenario_Info tempData = (CFG.Data_Scenario_Info)e;
                    tempScenarios_CivNum.add(tempData.Civs);
                    tempScenarios_Names.add(tempData.Name);
                    tempScenarios_Authors.add(tempData.Author);
                    tempScenarios_Wikis.add(tempData.Wiki);
                    tempScenarios_Age.add(tempData.Age);
                    tempScenarios_Year.add(tempData.Year);
                    tempScenarios_Month.add(tempData.Month);
                    tempScenarios_Day.add(tempData.Day);
                }
            }
            catch (GdxRuntimeException ex) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
                tempScenarios_CivNum.add(0);
                tempScenarios_Names.add("ERROR");
                tempScenarios_Authors.add("ERROR");
                tempScenarios_Wikis.add("");
                tempScenarios_Age.add(0);
                tempScenarios_Year.add(0);
                tempScenarios_Month.add(0);
                tempScenarios_Day.add(0);
            }
        }
        if (CFG.readLocalFiles()) {
            try {
                final FileHandle tempFileT2 = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations");
                final String tempT2 = tempFileT2.readString();
                final String[] tagsSPLITED2 = tempT2.split(";");
                final int nStart = tempScenarios_TagsList.size();
                for (int k = 0, iSize3 = tagsSPLITED2.length; k < iSize3; ++k) {
                    tempScenarios_TagsList.add(tagsSPLITED2[k]);
                    tempIsInternal.add(false);
                }
                for (int k = nStart; k < tempScenarios_TagsList.size(); ++k) {
                    final FileHandle file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + tempScenarios_TagsList.get(k) + "/" + tempScenarios_TagsList.get(k) + "_INFO" + ".json");
                    final String fileContent = file.readString();
                    final Json json2 = new Json();
                    json2.setElementType(CFG.ConfigScenarioInfo.class, "Data_Scenario_Info", CFG.Data_Scenario_Info.class);
                    CFG.ConfigScenarioInfo data2 = new CFG.ConfigScenarioInfo();
                    data2 = json2.fromJson(CFG.ConfigScenarioInfo.class, fileContent);
                    final Iterator iterator2 = data2.Data_Scenario_Info.iterator();
                    if (iterator2.hasNext()) {
                        final Object e2 = iterator2.next();
                        final CFG.Data_Scenario_Info tempData2 = (CFG.Data_Scenario_Info)e2;
                        tempScenarios_CivNum.add(tempData2.Civs);
                        tempScenarios_Names.add(tempData2.Name);
                        tempScenarios_Authors.add(tempData2.Author);
                        tempScenarios_Wikis.add(tempData2.Wiki);
                        tempScenarios_Age.add(tempData2.Age);
                        tempScenarios_Year.add(tempData2.Year);
                        tempScenarios_Month.add(tempData2.Month);
                        tempScenarios_Day.add(tempData2.Day);
                    }
                }
            }
            catch (GdxRuntimeException ex2) {}
        }
        if (CFG.game.getScenarioID() == -1) {
            defaultScenario = tempScenarios_TagsList.get(0);
            CFG.game.setScenarioID(0);
        }
        while (tempScenarios_TagsList.size() > 0) {
            int nAdd = 0;
            for (int l = 1; l < tempScenarios_TagsList.size(); ++l) {
                if (tempScenarios_Year.get(nAdd) < tempScenarios_Year.get(l)) {
                    nAdd = l;
                }
            }
            this.lScenarios_TagsList.add(tempScenarios_TagsList.get(nAdd));
            tempScenarios_TagsList.remove(nAdd);
            this.isInternal.add(tempIsInternal.get(nAdd));
            tempIsInternal.remove(nAdd);
            this.lScenarios_CivNum.add(tempScenarios_CivNum.get(nAdd));
            tempScenarios_CivNum.remove(nAdd);
            this.lScenarios_Names.add(tempScenarios_Names.get(nAdd));
            tempScenarios_Names.remove(nAdd);
            this.lScenarios_Authors.add(tempScenarios_Authors.get(nAdd));
            tempScenarios_Authors.remove(nAdd);
            this.lScenarios_Wikis.add(tempScenarios_Wikis.get(nAdd));
            tempScenarios_Wikis.remove(nAdd);
            this.lScenarios_Age.add(tempScenarios_Age.get(nAdd));
            tempScenarios_Age.remove(nAdd);
            this.lScenarios_Year.add(tempScenarios_Year.get(nAdd));
            tempScenarios_Year.remove(nAdd);
            this.lScenarios_Month.add(tempScenarios_Month.get(nAdd));
            tempScenarios_Month.remove(nAdd);
            this.lScenarios_Day.add(tempScenarios_Day.get(nAdd));
            tempScenarios_Day.remove(nAdd);
        }
        if (defaultScenario != null) {
            for (int j = 0; j < this.lScenarios_TagsList.size(); ++j) {
                if (defaultScenario.equals(this.lScenarios_TagsList.get(j))) {
                    CFG.game.setScenarioID(j);
                    break;
                }
            }
        }
        Game_Scenarios.SCENARIOS_SIZE = this.lScenarios_TagsList.size();
        if (initMap) {
            CFG.game.updateDaultScenarioID_ForMap();
        }
    }
    
    protected final void disposeScenarios() {
        this.lScenarios_TagsList.clear();
        this.lScenarios_TagsList = new ArrayList<String>();
        this.lScenarios_Names.clear();
        this.lScenarios_Names = new ArrayList<String>();
        this.lScenarios_CivNum.clear();
        this.lScenarios_CivNum = new ArrayList<Integer>();
        this.lScenarios_Authors.clear();
        this.lScenarios_Authors = new ArrayList<String>();
        this.lScenarios_Wikis.clear();
        this.lScenarios_Wikis = new ArrayList<String>();
        this.lScenarios_Age.clear();
        this.lScenarios_Age = new ArrayList<Integer>();
        this.lScenarios_Year.clear();
        this.lScenarios_Year = new ArrayList<Integer>();
        this.lScenarios_Month.clear();
        this.lScenarios_Month = new ArrayList<Integer>();
        this.lScenarios_Day.clear();
        this.lScenarios_Day = new ArrayList<Integer>();
        this.isInternal.clear();
        this.isInternal = new ArrayList<Boolean>();
        Game_Scenarios.SCENARIOS_SIZE = 0;
    }
    
    protected final List<Civilization> loadCivilizations_RandomGame() {
        final Random oR = new Random();
        final List<Civilization> lCivs = new ArrayList<Civilization>();
        lCivs.add(CFG.game.getNeutralCivilization());
        lCivs.get(0).setCivID(0);
        final List<String> lRandomGameCivsTags = new ArrayList<String>();
        if (CFG.RANDOM_PLACMENT) {
            final FileHandle tempFileT = Gdx.files.internal("game/civilizations/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            String[] tagsSPLITED_ED = new String[0];
            try {
                FileHandle tempFileT_ED = null;
                if (CFG.isAndroid()) {
                    tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
                }
                else {
                    tempFileT_ED = Gdx.files.internal("game/civilizations_editor/Age_of_Civilizations");
                }
                final String tempT_ED = tempFileT_ED.readString();
                tagsSPLITED_ED = tempT_ED.split(";");
            }
            catch (GdxRuntimeException ex10) {}
            final List<String> nCivsTags = new ArrayList<String>();
            for (int i = 0, iSize = tagsSPLITED.length; i < iSize; ++i) {
                if (!CFG.randomGameManager.isTagTaken(tagsSPLITED[i])) {
                    nCivsTags.add(tagsSPLITED[i]);
                }
            }
            for (int i = 0, iSize = tagsSPLITED_ED.length; i < iSize; ++i) {
                if (!CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[i])) {
                    nCivsTags.add(tagsSPLITED[i]);
                }
            }
            for (int i = 0; i < CFG.randomGameManager.getPlayersSize(); ++i) {
                if (CFG.randomGameManager.getPlayer(i).getTag() != null) {
                    lRandomGameCivsTags.add(CFG.randomGameManager.getPlayer(i).getTag());
                }
                else {
                    final int nR = oR.nextInt(nCivsTags.size());
                    lRandomGameCivsTags.add(nCivsTags.get(nR));
                    nCivsTags.remove(nR);
                }
            }
            try {
                int i = 0;
                int nR = 0;
                while (i < CFG.randomGameManager.getCivilizationsSize()) {
                    nR = oR.nextInt(nCivsTags.size());
                    lRandomGameCivsTags.add(nCivsTags.get(nR));
                    nCivsTags.remove(nR);
                    ++i;
                }
            }
            catch (IllegalArgumentException ex11) {}
            try {
                String tempTag = null;
                boolean add = true;
                for (int j = 0, iSize2 = lRandomGameCivsTags.size(); j < iSize2; ++j) {
                    int nRandIdeology = oR.nextInt(CFG.ideologiesManager.getIdeologiesSize());
                    for (int nNumOfTries = 0; (CFG.ideologiesManager.getIdeology(nRandIdeology).REVOLUTIONARY || CFG.ideologiesManager.getIdeology(nRandIdeology).CAN_BECOME_CIVILIZED >= 0) && nNumOfTries++ < 8; nRandIdeology = oR.nextInt(CFG.ideologiesManager.getIdeologiesSize())) {}
                    add = true;
                    tempTag = CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)) + CFG.ideologiesManager.getIdeology(nRandIdeology).getExtraTag();
                    for (int k = j + 1; k < iSize2; ++k) {
                        if (tempTag.equals(lRandomGameCivsTags.get(k))) {
                            add = false;
                            break;
                        }
                    }
                    Civilization_GameData3 tempCivData = null;
                    Label_0656: {
                        if (!add) {
                            break Label_0656;
                        }
                        for (int k = j - 1; k >= 0; --k) {
                            if (tempTag.equals(lRandomGameCivsTags.get(k))) {
                                add = false;
                                break;
                            }
                        }
                        if (!add) {
                            break Label_0656;
                        }
                        lRandomGameCivsTags.set(j, tempTag);
                        try {
                            try {
                                final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + lRandomGameCivsTags.get(j));
                                tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            }
                            catch (GdxRuntimeException e) {
                                final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)));
                                tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                final int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(lRandomGameCivsTags.get(j));
                                final Color tempColor = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225f));
                                tempCivData.setR((int)(tempColor.r * 255.0f));
                                tempCivData.setG((int)(tempColor.g * 255.0f));
                                tempCivData.setB((int)(tempColor.b * 255.0f));
                            }
                        }
                        catch (GdxRuntimeException ex) {
                            try {
                                final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + lRandomGameCivsTags.get(j));
                                tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            }
                            catch (GdxRuntimeException e2) {
                                try {
                                    final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)));
                                    tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                    final int tempIdeologyID2 = CFG.ideologiesManager.getIdeologyID(lRandomGameCivsTags.get(j));
                                    final Color tempColor2 = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().b, 0.225f));
                                    tempCivData.setR((int)(tempColor2.r * 255.0f));
                                    tempCivData.setG((int)(tempColor2.g * 255.0f));
                                    tempCivData.setB((int)(tempColor2.b * 255.0f));
                                }
                                catch (GdxRuntimeException eee) {
                                    try {
                                        if (CFG.isAndroid()) {
                                            try {
                                                final FileHandle fileCiv = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)) + "/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)));
                                                tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                            }
                                            catch (GdxRuntimeException erq) {
                                                final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)) + "/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)));
                                                tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                            }
                                        }
                                        else {
                                            final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)) + "/" + CFG.ideologiesManager.getRealTag(lRandomGameCivsTags.get(j)));
                                            tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                        }
                                    }
                                    catch (GdxRuntimeException exr) {
                                        final Color tempC = CFG.getRandomColor();
                                        tempCivData = new Civilization_GameData3("ran", (int)(tempC.r * 255.0f), (int)(tempC.g * 255.0f), (int)(tempC.b * 255.0f));
                                    }
                                }
                            }
                        }
                    }
                    int tCapital = 0;
                    if (j < CFG.randomGameManager.getPlayersSize() && CFG.randomGameManager.getPlayer(j).getCapitalProvinceID() >= 0) {
                        tCapital = CFG.randomGameManager.getPlayer(j).getCapitalProvinceID();
                    }
                    else {
                        tCapital = -1;
                    }
                    lCivs.add(new Civilization(lRandomGameCivsTags.get(j), tempCivData.getR(), tempCivData.getG(), tempCivData.getB(), tCapital, j + 1));
                    lCivs.get(j + 1).setCivID(j + 1);
                    lCivs.get(j + 1).setTechnologyLevel((20 + Math.min(5 * Game_Calendar.CURRENT_AGEID, 25) + oR.nextInt(10)) / 100.0f);
                    lCivs.get(j + 1).setHappiness(68 + oR.nextInt(16));
                    if (tCapital >= 0) {
                        CFG.game.getProvince(lCivs.get(j + 1).getCapitalProvinceID()).setCivID_LoadScenario(j + 1);
                    }
                    lCivs.get(j + 1).setMoney(CFG.game.getGameScenarios().getScenario_StartingMoney());
                }
            }
            catch (ClassNotFoundException ex12) {}
            catch (IOException ex13) {}
        }
        else {
            final FileHandle tempFileT = Gdx.files.internal("game/civilizations/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            String[] tagsSPLITED_ED = new String[0];
            try {
                FileHandle tempFileT_ED = null;
                if (CFG.isAndroid()) {
                    tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
                }
                else {
                    tempFileT_ED = Gdx.files.internal("game/civilizations_editor/Age_of_Civilizations");
                }
                final String tempT_ED = tempFileT_ED.readString();
                tagsSPLITED_ED = tempT_ED.split(";");
            }
            catch (GdxRuntimeException ex14) {}
            final List<String> nCivsTags = new ArrayList<String>();
            final List<RandomGame_AoCMode> civsToAdd = new ArrayList<RandomGame_AoCMode>();
            for (int l = 0, iSize3 = tagsSPLITED.length; l < iSize3; ++l) {
                if (!CFG.randomGameManager.isTagTaken(tagsSPLITED[l])) {
                    nCivsTags.add(tagsSPLITED[l]);
                }
            }
            for (int l = 0, iSize3 = tagsSPLITED_ED.length; l < iSize3; ++l) {
                if (!CFG.randomGameManager.isTagTaken(tagsSPLITED_ED[l])) {
                    nCivsTags.add(tagsSPLITED[l]);
                }
            }
            for (int l = 0; l < CFG.randomGameManager.getPlayersSize(); ++l) {
                if (CFG.randomGameManager.getPlayer(l).getTag() != null) {
                    civsToAdd.add(new RandomGame_AoCMode(CFG.randomGameManager.getPlayer(l).getTag(), CFG.randomGameManager.getPlayer(l).getCapitalProvinceID()));
                }
                else if (CFG.randomGameManager.getPlayer(l).getCapitalProvinceID() >= 0) {
                    final int nR2 = oR.nextInt(nCivsTags.size());
                    civsToAdd.add(new RandomGame_AoCMode(nCivsTags.get(nR2), CFG.randomGameManager.getPlayer(l).getCapitalProvinceID()));
                    nCivsTags.remove(nR2);
                }
            }
            for (int o = 0; o < civsToAdd.size(); ++o) {
                try {
                    Civilization_GameData3 tempCivData2;
                    try {
                        try {
                            final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations/" + civsToAdd.get(o).sTag);
                            tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                        }
                        catch (GdxRuntimeException e3) {
                            final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag));
                            tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                            final int tempIdeologyID3 = CFG.ideologiesManager.getIdeologyID(civsToAdd.get(o).sTag);
                            final Color tempColor3 = CFG.getColorMixed(new Color(tempCivData2.getR() / 255.0f, tempCivData2.getG() / 255.0f, tempCivData2.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID3).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID3).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID3).getColor().b, 0.225f));
                            tempCivData2.setR((int)(tempColor3.r * 255.0f));
                            tempCivData2.setG((int)(tempColor3.g * 255.0f));
                            tempCivData2.setB((int)(tempColor3.b * 255.0f));
                        }
                    }
                    catch (GdxRuntimeException ex2) {
                        try {
                            final FileHandle fileCiv2 = Gdx.files.local("game/civilizations/" + civsToAdd.get(o).sTag);
                            tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                        }
                        catch (GdxRuntimeException e4) {
                            try {
                                final FileHandle fileCiv2 = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag));
                                tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                                final int tempIdeologyID4 = CFG.ideologiesManager.getIdeologyID(civsToAdd.get(o).sTag);
                                final Color tempColor4 = CFG.getColorMixed(new Color(tempCivData2.getR() / 255.0f, tempCivData2.getG() / 255.0f, tempCivData2.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID4).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID4).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID4).getColor().b, 0.225f));
                                tempCivData2.setR((int)(tempColor4.r * 255.0f));
                                tempCivData2.setG((int)(tempColor4.g * 255.0f));
                                tempCivData2.setB((int)(tempColor4.b * 255.0f));
                            }
                            catch (GdxRuntimeException eee2) {
                                try {
                                    if (CFG.isAndroid()) {
                                        try {
                                            final FileHandle fileCiv2 = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag) + "/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag));
                                            tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                                        }
                                        catch (GdxRuntimeException erq2) {
                                            final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag) + "/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag));
                                            tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                                        }
                                    }
                                    else {
                                        final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag) + "/" + CFG.ideologiesManager.getRealTag(civsToAdd.get(o).sTag));
                                        tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                                    }
                                }
                                catch (GdxRuntimeException exr2) {
                                    final Color tempC2 = CFG.getRandomColor();
                                    tempCivData2 = new Civilization_GameData3("ran", (int)(tempC2.r * 255.0f), (int)(tempC2.g * 255.0f), (int)(tempC2.b * 255.0f));
                                }
                            }
                        }
                    }
                    final int tCapital2 = civsToAdd.get(o).iCapitalID;
                    lCivs.add(new Civilization(civsToAdd.get(o).sTag, tempCivData2.getR(), tempCivData2.getG(), tempCivData2.getB(), tCapital2, o + 1));
                    lCivs.get(o + 1).setCivID(o + 1);
                    lCivs.get(o + 1).setTechnologyLevel((20 + Math.min(5 * Game_Calendar.CURRENT_AGEID, 25) + oR.nextInt(10)) / 100.0f);
                    lCivs.get(o + 1).setHappiness(68 + oR.nextInt(16));
                    if (tCapital2 >= 0) {
                        CFG.game.getProvince(lCivs.get(o + 1).getCapitalProvinceID()).setCivID_LoadScenario(o + 1);
                    }
                    lCivs.get(o + 1).setMoney(CFG.game.getGameScenarios().getScenario_StartingMoney());
                }
                catch (ClassNotFoundException ex15) {}
                catch (IOException ex16) {}
            }
            final List<Integer> lPossibleCapitals = new ArrayList<Integer>();
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (!CFG.game.getProvince(j).getSeaProvince()) {
                    CFG.game.getProvince(j).setIsCapital(false);
                }
            }
            for (int j = 0; j < CFG.randomGameManager.getPlayersSize(); ++j) {
                if (CFG.randomGameManager.getPlayer(j).getCapitalProvinceID() >= 0) {
                    CFG.game.getProvince(CFG.randomGameManager.getPlayer(j).getCapitalProvinceID()).setIsCapital(true);
                }
            }
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (!CFG.game.getProvince(j).getSeaProvince() && CFG.game.getProvince(j).getWasteland() < 0 && !CFG.game.getProvince(j).getIsCapital()) {
                    try {
                        if (Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + j).exists()) {
                            lPossibleCapitals.add(j);
                        }
                    }
                    catch (GdxRuntimeException ex3) {}
                }
            }
            try {
                final int extraToAddForPlayers = civsToAdd.size() - CFG.randomGameManager.getPlayersSize();
                int m = 0;
                final int nR3 = 0;
                while (m < CFG.randomGameManager.getCivilizationsSize() + extraToAddForPlayers && lPossibleCapitals.size() > 0) {
                    try {
                        int tempCapitalID = 0;
                        int iNumOfItterations = 0;
                        while (true) {
                            final int tRandID = CFG.oR.nextInt(lPossibleCapitals.size());
                            tempCapitalID = lPossibleCapitals.get(tRandID);
                            ++iNumOfItterations;
                            if (!CFG.game.getProvince(tempCapitalID).getIsCapital()) {
                                boolean found = true;
                                for (int o2 = 0; o2 < CFG.game.getProvince(tempCapitalID).getNeighboringProvincesSize(); ++o2) {
                                    if (CFG.game.getProvince(CFG.game.getProvince(tempCapitalID).getNeighboringProvinces(o2)).getIsCapital_Just()) {
                                        found = false;
                                        break;
                                    }
                                }
                                if (!found && iNumOfItterations <= 18) {
                                    continue;
                                }
                                found = false;
                                final List<String> lPossibleCapitals_Tags = new ArrayList<String>();
                                try {
                                    final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + lPossibleCapitals.get(tRandID));
                                    final String sOwners = file.readString();
                                    final String[] sRes = sOwners.split(";");
                                    for (int j2 = 0; j2 < sRes.length; j2 += 2) {
                                        final int nIdeology = CFG.ideologiesManager.getIdeologyID(sRes[j2]);
                                        if (CFG.ideologiesManager.getIdeology(nIdeology).CAN_BECOME_CIVILIZED >= 0) {
                                            lPossibleCapitals_Tags.add(CFG.ideologiesManager.getRealTag(sRes[j2]));
                                        }
                                        else {
                                            lPossibleCapitals_Tags.add(sRes[j2]);
                                        }
                                    }
                                    for (int j2 = lPossibleCapitals_Tags.size() - 1; j2 >= 0; --j2) {
                                        for (int k2 = civsToAdd.size() - 1; k2 >= 0; --k2) {
                                            if (civsToAdd.get(k2).sTag.equals(lPossibleCapitals_Tags.get(j2))) {
                                                lPossibleCapitals_Tags.remove(j2);
                                                break;
                                            }
                                        }
                                    }
                                    if (lPossibleCapitals_Tags.size() == 0) {
                                        lPossibleCapitals.remove(tRandID);
                                        continue;
                                    }
                                    found = true;
                                }
                                catch (GdxRuntimeException ex4) {
                                    lPossibleCapitals.remove(tRandID);
                                    continue;
                                }
                                if (!found) {
                                    break;
                                }
                                try {
                                    final int nTagIDToAdd = CFG.oR.nextInt(lPossibleCapitals_Tags.size());
                                    Civilization_GameData3 tempCivData3;
                                    try {
                                        try {
                                            final FileHandle fileCiv3 = Gdx.files.internal("game/civilizations/" + lPossibleCapitals_Tags.get(nTagIDToAdd));
                                            tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                        }
                                        catch (GdxRuntimeException e5) {
                                            final FileHandle fileCiv3 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)));
                                            tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                            final int tempIdeologyID5 = CFG.ideologiesManager.getIdeologyID(lPossibleCapitals_Tags.get(nTagIDToAdd));
                                            final Color tempColor5 = CFG.getColorMixed(new Color(tempCivData3.getR() / 255.0f, tempCivData3.getG() / 255.0f, tempCivData3.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID5).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID5).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID5).getColor().b, 0.225f));
                                            tempCivData3.setR((int)(tempColor5.r * 255.0f));
                                            tempCivData3.setG((int)(tempColor5.g * 255.0f));
                                            tempCivData3.setB((int)(tempColor5.b * 255.0f));
                                        }
                                    }
                                    catch (GdxRuntimeException ex5) {
                                        try {
                                            final FileHandle fileCiv3 = Gdx.files.local("game/civilizations/" + lPossibleCapitals_Tags.get(nTagIDToAdd));
                                            tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                        }
                                        catch (GdxRuntimeException e6) {
                                            try {
                                                final FileHandle fileCiv3 = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)));
                                                tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                                final int tempIdeologyID6 = CFG.ideologiesManager.getIdeologyID(lPossibleCapitals_Tags.get(nTagIDToAdd));
                                                final Color tempColor6 = CFG.getColorMixed(new Color(tempCivData3.getR() / 255.0f, tempCivData3.getG() / 255.0f, tempCivData3.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID6).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID6).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID6).getColor().b, 0.225f));
                                                tempCivData3.setR((int)(tempColor6.r * 255.0f));
                                                tempCivData3.setG((int)(tempColor6.g * 255.0f));
                                                tempCivData3.setB((int)(tempColor6.b * 255.0f));
                                            }
                                            catch (GdxRuntimeException eee3) {
                                                try {
                                                    if (CFG.isAndroid()) {
                                                        try {
                                                            final FileHandle fileCiv3 = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)) + "/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)));
                                                            tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                                        }
                                                        catch (GdxRuntimeException erq3) {
                                                            final FileHandle fileCiv3 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)) + "/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)));
                                                            tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                                        }
                                                    }
                                                    else {
                                                        final FileHandle fileCiv3 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)) + "/" + CFG.ideologiesManager.getRealTag(lPossibleCapitals_Tags.get(nTagIDToAdd)));
                                                        tempCivData3 = (Civilization_GameData3)CFG.deserialize(fileCiv3.readBytes());
                                                    }
                                                }
                                                catch (GdxRuntimeException exr3) {
                                                    final Color tempC3 = CFG.getRandomColor();
                                                    tempCivData3 = new Civilization_GameData3("ran", (int)(tempC3.r * 255.0f), (int)(tempC3.g * 255.0f), (int)(tempC3.b * 255.0f));
                                                }
                                            }
                                        }
                                    }
                                    final int tCapital3 = lPossibleCapitals.get(tRandID);
                                    civsToAdd.add(new RandomGame_AoCMode(lPossibleCapitals_Tags.get(nTagIDToAdd), tCapital3));
                                    final int tCivID = lCivs.size();
                                    lCivs.add(new Civilization(lPossibleCapitals_Tags.get(nTagIDToAdd), tempCivData3.getR(), tempCivData3.getG(), tempCivData3.getB(), tCapital3, tCivID));
                                    lCivs.get(tCivID).setCivID(tCivID);
                                    lCivs.get(tCivID).setTechnologyLevel((20 + Math.min(5 * Game_Calendar.CURRENT_AGEID, 25) + oR.nextInt(10)) / 100.0f);
                                    lCivs.get(tCivID).setHappiness(68 + oR.nextInt(16));
                                    if (tCapital3 >= 0) {
                                        CFG.game.getProvince(lCivs.get(tCivID).getCapitalProvinceID()).setCivID_LoadScenario(tCivID);
                                        CFG.game.getProvince(tCapital3).setIsCapital(true);
                                    }
                                    lCivs.get(tCivID).setMoney(CFG.game.getGameScenarios().getScenario_StartingMoney());
                                    lPossibleCapitals.remove(tRandID);
                                    break;
                                }
                                catch (ClassNotFoundException e7) {
                                    lPossibleCapitals.remove(tRandID);
                                }
                                catch (IOException e8) {
                                    lPossibleCapitals.remove(tRandID);
                                }
                            }
                            else {
                                lPossibleCapitals.remove(tRandID);
                            }
                        }
                    }
                    catch (StackOverflowError ex6) {
                        CFG.exceptionStack(ex6);
                    }
                    ++m;
                }
            }
            catch (IllegalArgumentException ex7) {
                CFG.exceptionStack(ex7);
            }
            catch (IndexOutOfBoundsException ex8) {
                CFG.exceptionStack(ex8);
            }
            catch (NullPointerException ex9) {
                CFG.exceptionStack(ex9);
            }
        }
        return lCivs;
    }
    
    protected final List<Civilization> loadCivilizationsLoadGame(final List<Save_Civ_GameData> nCivsData) {
        Game_Calendar.updateAge(false);
        final List<Civilization> lCivs = new ArrayList<Civilization>();
        lCivs.add(CFG.game.getNeutralCivilization());
        lCivs.get(0).setCivID(0);
        for (int i = 0; i < nCivsData.size(); ++i) {
            lCivs.add(new Civilization(nCivsData.get(i), i + 1));
        }
        CFG.map.getMapBG().disposeMinimapOfCivilizations();
        return lCivs;
    }
    
    protected final List<Civilization> loadCivilizations(final boolean nEditor) {
        CFG.FILL_THE_MAP = true;
        Game_Calendar.CURRENT_AGEID = this.getScenarioAge(CFG.game.getScenarioID());
        final List<Civilization> lCivs = new ArrayList<Civilization>();
        lCivs.add(CFG.game.getNeutralCivilization());
        lCivs.get(0).setCivID(0);
        FileHandle file;
        FileHandle fileProvince;
        if (this.isInternal.get(CFG.game.getScenarioID())) {
            file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()));
            fileProvince = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
        }
        else {
            file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()));
            fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
        }
        try {
            Scenario_GameData tempScenarioGameData = (Scenario_GameData)CFG.deserialize(file.readBytes());
            this.setScenario_StartingArmyInCapitals(tempScenarioGameData.getStartingArmyInCapitals());
            this.setScenario_NeutralArmy(tempScenarioGameData.getNeutralArmy());
            this.setScenario_StartingPopulation(tempScenarioGameData.getStartingPopulation());
            this.setScenario_StartingEconomy(tempScenarioGameData.getStartingEconomy());
            this.setScenario_StartingMoney(tempScenarioGameData.getStartingMoney());
            this.setScenario_PopulationGrowthRate_Modifier(tempScenarioGameData.getPopulationGrowthRate_Modifier());
            this.setScenario_EconomyGrowthRate_Modifier(tempScenarioGameData.getEconomyGrowthRate_Modifier());
            this.setScenario_DiseasesDeathRate_Modifier(tempScenarioGameData.getDiseasesDeathRate_Modifier());
            this.setScenario_ActivePallet_TAG(tempScenarioGameData.getActivePalletOfColors_TAG());
            Game_Calendar.ENABLE_COLONIZATION = tempScenarioGameData.getColonization();
            Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = tempScenarioGameData.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
            Game_Calendar.COLONIZATION_TECH_LEVEL = tempScenarioGameData.COLONIZATION_TECH_LEVEL;
            for (int i = 0; i < tempScenarioGameData.getCivSize(); ++i) {
                Civilization_GameData3 tempCivData;
                try {
                    try {
                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + tempScenarioGameData.getCivTag(i));
                        tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                    }
                    catch (GdxRuntimeException e) {
                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)));
                        tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                        final int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(tempScenarioGameData.getCivTag(i));
                        final Color tempColor = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225f));
                        tempCivData.setR((int)(tempColor.r * 255.0f));
                        tempCivData.setG((int)(tempColor.g * 255.0f));
                        tempCivData.setB((int)(tempColor.b * 255.0f));
                    }
                }
                catch (GdxRuntimeException ex) {
                    try {
                        final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + tempScenarioGameData.getCivTag(i));
                        tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                    }
                    catch (GdxRuntimeException e2) {
                        try {
                            final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)));
                            tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                            final int tempIdeologyID2 = CFG.ideologiesManager.getIdeologyID(tempScenarioGameData.getCivTag(i));
                            final Color tempColor2 = CFG.getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().b, 0.225f));
                            tempCivData.setR((int)(tempColor2.r * 255.0f));
                            tempCivData.setG((int)(tempColor2.g * 255.0f));
                            tempCivData.setB((int)(tempColor2.b * 255.0f));
                        }
                        catch (GdxRuntimeException eee) {
                            try {
                                if (CFG.isAndroid()) {
                                    try {
                                        final FileHandle fileCiv = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)) + "/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)));
                                        tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                    }
                                    catch (GdxRuntimeException erq) {
                                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)) + "/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)));
                                        tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                    }
                                }
                                else {
                                    final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)) + "/" + CFG.ideologiesManager.getRealTag(tempScenarioGameData.getCivTag(i)));
                                    tempCivData = (Civilization_GameData3)CFG.deserialize(fileCiv.readBytes());
                                }
                            }
                            catch (GdxRuntimeException exr) {
                                final Color tempC = CFG.getRandomColor();
                                tempCivData = new Civilization_GameData3("ran", (int)(tempC.r * 255.0f), (int)(tempC.g * 255.0f), (int)(tempC.b * 255.0f));
                            }
                        }
                    }
                }
                lCivs.add(new Civilization(tempScenarioGameData.getCivTag(i), tempCivData.getR(), tempCivData.getG(), tempCivData.getB(), tempScenarioGameData.getCivCapital(i), i + 1));
                lCivs.get(i + 1).setCivID(i + 1);
                lCivs.get(i + 1).setTechnologyLevel(tempScenarioGameData.getTechnologyLevel(i));
                lCivs.get(i + 1).setHappiness(tempScenarioGameData.getHappiness(i));
                if (nEditor) {
                    lCivs.get(i + 1).setMoney((-999999 == tempScenarioGameData.getStartingMoneyCiv(i)) ? -999999 : tempScenarioGameData.getStartingMoneyCiv(i));
                }
                else {
                    lCivs.get(i + 1).setMoney((-999999 == tempScenarioGameData.getStartingMoneyCiv(i)) ? ((CFG.ideologiesManager.getIdeology(lCivs.get(i + 1).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) ? (tempScenarioGameData.getStartingMoney() / 10) : tempScenarioGameData.getStartingMoney()) : tempScenarioGameData.getStartingMoneyCiv(i));
                }
                if (lCivs.get(i + 1).getCapitalProvinceID() >= 0) {
                    CFG.game.getProvince(lCivs.get(i + 1).getCapitalProvinceID()).setCivID_LoadScenario(i + 1);
                }
            }
            CFG.initCreateScenario_TechnologyLevelsByContinents_Civ();
            for (int i = 0; i < tempScenarioGameData.getCivSize(); ++i) {
                CFG.addCreateScenario_TechnologyLevelsByContinents_Civ(tempScenarioGameData.getTechnologyByContinents(i));
            }
            tempScenarioGameData = null;
            Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2)CFG.deserialize(fileProvince.readBytes());
            if (scenario_GameData_Province.getProvinceOwners() != null) {
                try {
                    for (int j = 0, iSize = scenario_GameData_Province.getProvinceOwners().size(); j < iSize; ++j) {
                        CFG.game.getProvince(j).setCivID_LoadScenario(scenario_GameData_Province.getProvinceOwners().get(j));
                    }
                }
                catch (IndexOutOfBoundsException ex3) {}
            }
            scenario_GameData_Province = null;
        }
        catch (ClassNotFoundException ex4) {}
        catch (IOException ex5) {}
        if (!nEditor) {
            boolean foundRandomCivilization = false;
            for (int i = 1, iSize2 = lCivs.size(); i < iSize2; ++i) {
                if (lCivs.get(i).getCivTag().equals("ran")) {
                    foundRandomCivilization = true;
                    break;
                }
            }
            if (foundRandomCivilization) {
                final FileHandle tempFileT = Gdx.files.internal("game/civilizations/Age_of_Civilizations");
                final String tempT = tempFileT.readString();
                final String[] tagsSPLITED = tempT.split(";");
                final Random oR = new Random();
                for (int k = 1, iSize3 = lCivs.size(); k < iSize3; ++k) {
                    if (lCivs.get(k).getCivTag().equals("ran")) {
                        int tempTagID;
                        while (true) {
                            tempTagID = oR.nextInt(tagsSPLITED.length);
                            if (tagsSPLITED[tempTagID].equals("ran")) {
                                continue;
                            }
                            if (!CFG.isInTheGame(tagsSPLITED[tempTagID])) {
                                break;
                            }
                        }
                        final FileHandle fileCiv2 = Gdx.files.internal("game/civilizations/" + tagsSPLITED[tempTagID]);
                        try {
                            Civilization_GameData3 tempCivData2 = (Civilization_GameData3)CFG.deserialize(fileCiv2.readBytes());
                            lCivs.get(k).setCivTag(tempCivData2.getCivTag());
                            lCivs.get(k).setCivName(CFG.langManager.getCiv(tempCivData2.getCivTag()));
                            lCivs.get(k).setR(tempCivData2.getR());
                            lCivs.get(k).setG(tempCivData2.getG());
                            lCivs.get(k).setB(tempCivData2.getB());
                            lCivs.get(k).disposeFlag();
                            lCivs.get(k).loadFlag();
                            tempCivData2 = null;
                        }
                        catch (ClassNotFoundException ex6) {}
                        catch (IOException ex7) {}
                    }
                }
            }
        }
        CFG.map.getMapBG().disposeMinimapOfCivilizations();
        try {
            this.sActiveScenarioTag = this.getScenarioTag(CFG.game.getScenarioID());
        }
        catch (IndexOutOfBoundsException ex2) {
            this.sActiveScenarioTag = "";
        }
        return lCivs;
    }
    
    protected final void loadProvincesData(final boolean nEditor) {
        FileHandle file;
        if (this.isInternal.get(CFG.game.getScenarioID())) {
            file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_W");
        }
        else {
            file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_W");
        }
        try {
            Scenario_WastelandProvinces_GameData scenario_WastelandProvinces_GameData = (Scenario_WastelandProvinces_GameData)CFG.deserialize(file.readBytes());
            for (int i = 0, iSize = scenario_WastelandProvinces_GameData.getWastelandProvincesSize(); i < iSize; ++i) {
                CFG.game.getProvince(scenario_WastelandProvinces_GameData.getWastelandProvinceID(i)).setWasteland(0);
            }
            scenario_WastelandProvinces_GameData = null;
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        this.buildProvincePopulationAndEconomy(true, nEditor);
    }
    
    protected final void loadEventsData() {
        try {
            FileHandle file;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + "events/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_E");
            }
            else {
                file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + "events/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_E");
            }
            try {
                CFG.eventsManager.eventsGD = (Events_GameData)CFG.deserialize(file.readBytes());
            }
            catch (ClassNotFoundException ex2) {}
            catch (IOException ex3) {}
        }
        catch (GdxRuntimeException ex) {
            CFG.eventsManager.eventsGD = new Events_GameData();
        }
    }
    
    protected final void loadCoresData() {
        try {
            FileHandle file;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_C");
            }
            else {
                file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_C");
            }
            try {
                CFG.province_Cores_GameData = (Province_Cores_GameData)CFG.deserialize(file.readBytes());
            }
            catch (ClassNotFoundException ex2) {}
            catch (IOException ex3) {}
        }
        catch (GdxRuntimeException ex) {
            CFG.province_Cores_GameData = new Province_Cores_GameData();
        }
    }
    
    protected final void loadCoresData_Editor() {
        try {
            FileHandle file;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_C");
            }
            else {
                file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_C");
            }
            try {
                CFG.province_Cores_GameData = (Province_Cores_GameData)CFG.deserialize(file.readBytes());
                for (int i = 0; i < CFG.province_Cores_GameData.getProvincesSize(); ++i) {
                    CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).buildProvinceCore();
                    for (int j = 0; j < CFG.province_Cores_GameData.lProvinces.get(i).lCores.size(); ++j) {
                        CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).getCore().addNewCore(CFG.province_Cores_GameData.lProvinces.get(i).lCores.get(j).iCivID, Game_Calendar.TURN_ID);
                    }
                }
            }
            catch (ClassNotFoundException ex2) {}
            catch (IOException ex3) {}
        }
        catch (GdxRuntimeException ex) {
            CFG.province_Cores_GameData = new Province_Cores_GameData();
        }
    }
    
    protected final void buildDiplomacy() {
        CFG.game.buildAlliances();
        CFG.game.buildWars();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).buildDiplomacy(true);
        }
    }
    
    protected final void loadDiplomacyData(final boolean editor) {
        this.buildDiplomacy();
        FileHandle file;
        if (this.isInternal.get(CFG.game.getScenarioID())) {
            file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_D");
        }
        else {
            file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_D");
        }
        try {
            Scenario_GameData_Diplomacy2 scenario_GameData_Diplomacy = (Scenario_GameData_Diplomacy2)CFG.deserialize(file.readBytes());
            for (int i = 0; i < scenario_GameData_Diplomacy.getVassals().size(); ++i) {
                if (scenario_GameData_Diplomacy.getVassals().get(i).getCivLordID() < CFG.game.getCivsSize()) {
                    CFG.game.getCiv(scenario_GameData_Diplomacy.getVassals().get(i).getCivID()).setPuppetOfCivID(scenario_GameData_Diplomacy.getVassals().get(i).getCivLordID());
                }
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getAlliances().size(); ++i) {
                Gdx.app.log("AoC", scenario_GameData_Diplomacy.getAlliances().get(i).getName());
                CFG.game.addAlliance(scenario_GameData_Diplomacy.getAlliances().get(i).getName());
                for (int j = 0; j < scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().size(); ++j) {
                    CFG.game.getAlliance(i + 1).addCivilization(scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().get(j));
                    CFG.game.getCiv(scenario_GameData_Diplomacy.getAlliances().get(i).getCivs().get(j)).setAllianceID(i + 1);
                }
                CFG.game.getAlliance(i + 1).setColorOfAlliance(new Color_GameData(scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getR(), scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getG(), scenario_GameData_Diplomacy.getAlliances().get(i).getColor().getB()));
            }
            if (editor) {
                for (int i = 0; i < scenario_GameData_Diplomacy.getRelations().size(); ++i) {
                    CFG.game.setCivRelation_OfCivB(scenario_GameData_Diplomacy.getRelations().get(i).getCivA(), scenario_GameData_Diplomacy.getRelations().get(i).getCivB(), (float)scenario_GameData_Diplomacy.getRelations().get(i).getValue());
                }
            }
            else {
                for (int i = 0; i < scenario_GameData_Diplomacy.getRelations().size(); ++i) {
                    CFG.game.setCivRelation_OfCivB(scenario_GameData_Diplomacy.getRelations().get(i).getCivA(), scenario_GameData_Diplomacy.getRelations().get(i).getCivB(), (float)scenario_GameData_Diplomacy.getRelations().get(i).getValue());
                }
                for (int i = 1; i < CFG.game.getCivsSize() - 1; ++i) {
                    for (int j = i + 1; j < CFG.game.getCivsSize(); ++j) {
                        if ((int)CFG.game.getCivRelation_OfCivB(i, j) == 0) {
                            CFG.game.setCivRelation_OfCivB(i, j, (float)(CFG.oR.nextInt(20) - 10));
                        }
                        if ((int)CFG.game.getCivRelation_OfCivB(j, i) == 0) {
                            CFG.game.setCivRelation_OfCivB(j, i, (float)(CFG.oR.nextInt(20) - 10));
                        }
                    }
                }
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getMilitaryAccess().size(); ++i) {
                CFG.game.setMilitaryAccess(scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getCivA(), scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getCivB(), scenario_GameData_Diplomacy.getMilitaryAccess().get(i).getValue());
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getGuarantee().size(); ++i) {
                CFG.game.setGuarantee(scenario_GameData_Diplomacy.getGuarantee().get(i).getCivA(), scenario_GameData_Diplomacy.getGuarantee().get(i).getCivB(), scenario_GameData_Diplomacy.getGuarantee().get(i).getValue());
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getPacts().size(); ++i) {
                CFG.game.setCivNonAggressionPact(scenario_GameData_Diplomacy.getPacts().get(i).getCivA(), scenario_GameData_Diplomacy.getPacts().get(i).getCivB(), scenario_GameData_Diplomacy.getPacts().get(i).getValue());
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getDefensivePacts().size(); ++i) {
                CFG.game.setDefensivePact(scenario_GameData_Diplomacy.getDefensivePacts().get(i).getCivA(), scenario_GameData_Diplomacy.getDefensivePacts().get(i).getCivB(), scenario_GameData_Diplomacy.getDefensivePacts().get(i).getValue());
            }
            for (int i = 0; i < scenario_GameData_Diplomacy.getTruces().size(); ++i) {
                CFG.game.setCivTruce(scenario_GameData_Diplomacy.getTruces().get(i).getCivA(), scenario_GameData_Diplomacy.getTruces().get(i).getCivB(), scenario_GameData_Diplomacy.getTruces().get(i).getValue());
            }
            scenario_GameData_Diplomacy = null;
        }
        catch (ClassNotFoundException e) {
            CFG.toast.setInView("Error - Diplomacy Data");
        }
        catch (IOException ex) {}
        catch (GdxRuntimeException ex2) {}
        catch (NullPointerException ex3) {}
        DiplomacyManager.buildFriendlyCivs();
    }
    
    protected final void loadArmiesData() {
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            CFG.game.getProvince(i).resetArmies_NewGame(0);
            if (!CFG.game.getProvince(i).getSeaProvince() && CFG.game.getProvince(i).getWasteland() < 0) {
                if (CFG.game.getProvince(i).getCivID() == 0) {
                    CFG.game.getProvince(i).updateArmy(this.getScenario_NeutralArmy());
                }
                else if (CFG.game.getProvince(i).getIsCapital()) {
                    if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) {
                        CFG.game.getProvince(i).updateArmy(this.getScenario_StartingArmyInCapitals() / 10);
                    }
                    else {
                        CFG.game.getProvince(i).updateArmy(this.getScenario_StartingArmyInCapitals());
                    }
                }
            }
        }
        try {
            FileHandle file;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_A");
            }
            else {
                file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_A");
            }
            try {
                Scenario_GameData_Armies scenario_GameData_Armies = (Scenario_GameData_Armies)CFG.deserialize(file.readBytes());
                for (int j = 0, iSize = scenario_GameData_Armies.lArmies.size(); j < iSize; ++j) {
                    try {
                        if (CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getWasteland() < 0 && (CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getCivID() == scenario_GameData_Armies.lArmies.get(j).getCivID() || CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getSeaProvince() || (CFG.game.getCiv(scenario_GameData_Armies.lArmies.get(j).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(scenario_GameData_Armies.lArmies.get(j).getCivID()).getAllianceID() > 0 == CFG.game.getCiv(CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getCivID()).getAllianceID() > 0) || CFG.game.getCiv(CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getCivID()).getPuppetOfCivID() == scenario_GameData_Armies.lArmies.get(j).getCivID() || CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getCivID() == CFG.game.getCiv(scenario_GameData_Armies.lArmies.get(j).getCivID()).getPuppetOfCivID() || CFG.game.getMilitaryAccess(scenario_GameData_Armies.lArmies.get(j).getCivID(), CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).getCivID()) > 0)) {
                            CFG.game.getProvince(scenario_GameData_Armies.lArmies.get(j).getProvinceID()).updateArmy(scenario_GameData_Armies.lArmies.get(j).getCivID(), scenario_GameData_Armies.lArmies.get(j).getArmy());
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                    catch (NullPointerException ex2) {}
                }
                scenario_GameData_Armies = null;
            }
            catch (ClassNotFoundException ex3) {}
            catch (IOException ex4) {}
            catch (GdxRuntimeException ex5) {}
        }
        catch (GdxRuntimeException ex6) {}
    }
    
    protected final void buildProvincePopulationAndEconomy(final boolean loadCoresData, final boolean nEditor) {
        final Random oR = new Random();
        CFG.game.getCiv(0).setTechnologyLevel(0.1f);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getSeaProvince()) {
                CFG.game.getProvince(i).getPopulationData().clearData();
                CFG.game.getProvince(i).setEconomy(0);
                CFG.game.getProvince(i).iIncome_Taxation = 1.0f;
                CFG.game.getProvince(i).iIncome_Production = 1.0f;
                CFG.game.getProvince(i).iAdministrationCost = 0.0f;
                CFG.game.getProvince(i).saveProvinceData.iNumOfTurnsWithBalanceOnMinus = 0;
            }
            CFG.game.getProvince(i).setIsPartOfHolyRomanEmpire(false);
            CFG.game.getProvince(i).saveProvinceData.resetData();
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            CFG.game.getProvince(i).buildProvinceCore();
        }
        if (loadCoresData) {
            CFG.game.getGameScenarios().loadCoresData();
            for (int i = 0; i < CFG.province_Cores_GameData.getProvincesSize(); ++i) {
                try {
                    if (!CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).getSeaProvince() && CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).getWasteland() < 0 && CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).getCivID() > 0) {
                        for (int j = 0; j < CFG.province_Cores_GameData.lProvinces.get(i).lCores.size(); ++j) {
                            CFG.game.getProvince(CFG.province_Cores_GameData.lProvinces.get(i).iProvinceID).getCore().addNewCore(CFG.province_Cores_GameData.lProvinces.get(i).lCores.get(j).iCivID, 1);
                        }
                    }
                }
                catch (IndexOutOfBoundsException ex) {}
            }
        }
        if (CFG.province_Cores_GameData == null) {
            CFG.province_Cores_GameData = new Province_Cores_GameData();
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getSeaProvince()) {
                float tDevelopment = CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getTechnologyLevel();
                tDevelopment = tDevelopment * ((1.0f - CFG.gameAges.getAge_StartingDevelopment(Game_Calendar.CURRENT_AGEID)) * (CFG.game.getProvince(i).getIsCapital() ? 0.7646841f : 0.5746985f)) + tDevelopment * CFG.gameAges.getAge_StartingDevelopment(Game_Calendar.CURRENT_AGEID) * CFG.game.getProvince(i).getGrowthRate_Population();
                if (CFG.game.getProvince(i).getCivID() > 0) {
                    tDevelopment = tDevelopment * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(CFG.game.getProvince(i).getCivID() - 1, CFG.game.getProvince(i).getRegion()) / 100.0f;
                }
                tDevelopment *= 0.875f + CFG.oR.nextInt(2000) / 10000.0f + CFG.terrainTypesManager.getBaseDevelopmentModifier(CFG.game.getProvince(i).getTerrainTypeID());
                CFG.game.getProvince(i).setDevelopmentLevel(tDevelopment);
                if (CFG.game.getProvince(i).getCivID() == 0) {
                    CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(i).getCivID(), (int)(this.getScenario_StartingPopulation() * 0.18275f * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID())))) + oR.nextInt(1 + (int)Math.ceil(this.getScenario_StartingPopulation() * (oR.nextInt(25) / 100.0f) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID()))))) / 4);
                    CFG.game.getProvince(i).setEconomy((int)(this.getScenario_StartingEconomy() * (0.05275f + CFG.game.getProvince(i).getNeighboringSeaProvincesSize() * 0.0015f) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getEconomyGrowth(CFG.game.getProvince(i).getTerrainTypeID())))) + oR.nextInt(1 + (int)Math.ceil(this.getScenario_StartingEconomy() * (oR.nextInt(10) / 100.0f) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getEconomyGrowth(CFG.game.getProvince(i).getTerrainTypeID())) * CFG.game.getProvince(i).getDevelopmentLevel()))));
                    CFG.game.getProvince(i).setHappiness(0.48f + oR.nextInt(2400) / 10000.0f);
                }
                else {
                    if (CFG.game.getProvince(i).getCore().getCivsSize() >= 1) {
                        final int tempPop = (int)(((int)(this.getScenario_StartingPopulation() * (0.85f + (CFG.game.getProvince(i).getIsCapital() ? 0.0725f : 0.0f)) * ((CFG.game.getProvince(i).getIsCapital() ? Math.max(0.2675f, CFG.game.getProvince(i).getGrowthRate_Population()) : CFG.game.getProvince(i).getGrowthRate_Population()) * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID())))) + oR.nextInt(1 + (int)Math.ceil(this.getScenario_StartingPopulation() * 0.15f * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID())))))) * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) ? ((CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getCapitalProvinceID() == i) ? 0.4f : 0.275f) : 1.0f) * (0.725f + 0.275f * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(CFG.game.getProvince(i).getCivID() - 1, CFG.game.getProvince(i).getRegion()) / 100.0f));
                        CFG.game.getProvince(i).getPopulationData().clearData();
                        for (int k = 0; k < CFG.game.getProvince(i).getCore().getCivsSize(); ++k) {
                            CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(i).getCore().getCivID(k), (int)(tempPop * CFG.province_Cores_GameData.getPercOfPop(i, CFG.game.getProvince(i).getCore().getCivID(k))));
                        }
                        for (int k = 0; k < CFG.game.getProvince(i).getCore().getCivsSize() && k < 1; ++k) {
                            if (CFG.province_Cores_GameData.getPercOfPop(i, CFG.game.getProvince(i).getCore().getCivID(k)) < 0.18f) {
                                CFG.game.getProvince(i).getCore().removeCore(CFG.game.getProvince(i).getCore().getCivID(k));
                            }
                        }
                    }
                    else {
                        CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(i).getCivID(), (int)(((int)(this.getScenario_StartingPopulation() * (0.85f + (CFG.game.getProvince(i).getIsCapital() ? 0.05f : 0.0f)) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID())))) + oR.nextInt(1 + (int)Math.ceil(this.getScenario_StartingPopulation() * 0.15f * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID())))))) * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) ? ((CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getCapitalProvinceID() == i) ? 0.4f : 0.275f) : 1.0f) * (0.725f + 0.275f * CFG.getCreateScenario_TechnologyLevelsByContinents_Continent(CFG.game.getProvince(i).getCivID() - 1, CFG.game.getProvince(i).getRegion()) / 100.0f)));
                    }
                    CFG.game.getProvince(i).setEconomy((int)((int)(this.getScenario_StartingEconomy() * (CFG.game.getProvince(i).getDevelopmentLevel() * 1.064498f + CFG.game.getProvince(i).getNeighboringSeaProvincesSize() * 0.035f) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getEconomyGrowth(CFG.game.getProvince(i).getTerrainTypeID())))) + oR.nextInt(1 + Math.max((int)Math.ceil(this.getScenario_StartingEconomy() * (1.0f - CFG.game.getProvince(i).getDevelopmentLevel()) * (CFG.game.getProvince(i).getGrowthRate_Population() * (1.0f + CFG.terrainTypesManager.getEconomyGrowth(CFG.game.getProvince(i).getTerrainTypeID())) * CFG.game.getProvince(i).getDevelopmentLevel())), 0)) * ((CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) ? ((CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getCapitalProvinceID() == i) ? 0.95f : 0.725f) : 1.0f)));
                    CFG.game.getProvince(i).setHappiness((CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getHappiness() + oR.nextInt(12) - 6) / 100.0f);
                }
                for (int l = 0; l < CFG.game.getProvince(i).getNeighboringProvincesSize(); ++l) {
                    if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(l)).getCivID() > 0 && CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(l)).getCivID() != CFG.game.getProvince(i).getCivID()) {
                        CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(l)).getCivID(), (int)(CFG.game.getProvince(i).getPopulationData().getPopulation() * (0.00874f + CFG.oR.nextInt(345) / 10000.0f)));
                    }
                }
            }
        }
        if (!nEditor) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0 && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(i).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0 && CFG.game.getCiv(i).getCapitalProvinceID() >= 0) {
                    for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getNeighboringProvincesSize(); ++j) {
                        if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getNeighboringProvinces(j)).getWasteland() < 0 && (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getNeighboringProvinces(j)).getCivID() == 0 || CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getNeighboringProvinces(j)).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0)) {
                            CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getNeighboringProvinces(j)).getCore().addNewCore(i, 1);
                        }
                    }
                    for (int tRan = CFG.oR.nextInt(10), a = 0; a < tRan; ++a) {
                        CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getCore().increaseOwnership(i, CFG.game.getCiv(i).getCapitalProvinceID());
                    }
                }
            }
        }
        CFG.province_Cores_GameData = null;
        CFG.game_NextTurnUpdate.updateCities();
    }
    
    protected final void disableFillTheMap() {
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getIsCapital()) {
                CFG.game.getProvince(i).setCivID_LoadScenario(0);
                CFG.game.getProvince(i).setCivRegionID(-1);
            }
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).clearProvinces_FillTheMap(CFG.game.getCiv(i).getNumOfProvinces() > 0);
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            for (int j = 0; j < CFG.game.getProvince(i).getProvinceBordersLandByLandSize(); ++j) {
                CFG.game.getProvince(i).getProvinceBordersLandByLand().get(j).setIsCivilizationBorder(false, i);
            }
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).updateProvinceBorder();
        }
        CFG.game.buildCivilizationsRegions();
        CFG.map.getMapBG().disposeMinimapOfCivilizations();
    }
    
    protected final void enableFillTheMap() {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).clearProvinces_FillTheMap(false);
        }
        final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()));
        final FileHandle fileProvince = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/" + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
        try {
            final Scenario_GameData tempScenarioGameData = (Scenario_GameData)CFG.deserialize(file.readBytes());
            for (int j = 0; j < tempScenarioGameData.getCivSize(); ++j) {
                CFG.game.getCiv(j + 1).setCapitalProvinceID(tempScenarioGameData.getCivCapital(j));
            }
            final Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2)CFG.deserialize(fileProvince.readBytes());
            if (scenario_GameData_Province.getProvinceOwners() != null) {
                for (int k = 0, iSize = scenario_GameData_Province.getProvinceOwners().size(); k < iSize; ++k) {
                    CFG.game.getProvince(k).setCivID_LoadScenario(scenario_GameData_Province.getProvinceOwners().get(k));
                    CFG.game.getCiv(scenario_GameData_Province.getProvinceOwners().get(k)).addProvince_Just(k);
                }
            }
            for (int k = 0; k < CFG.game.getProvincesSize(); ++k) {
                for (int l = 0; l < CFG.game.getProvince(k).getProvinceBordersLandByLandSize(); ++l) {
                    CFG.game.getProvince(k).getProvinceBordersLandByLand().get(l).setIsCivilizationBorder(CFG.game.getProvince(k).getCivID() != CFG.game.getProvince(CFG.game.getProvince(k).getProvinceBordersLandByLand().get(l).getWithProvinceID()).getCivID(), k);
                }
            }
            CFG.game.buildCivilizationsRegions();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        catch (GdxRuntimeException ex3) {}
        CFG.map.getMapBG().disposeMinimapOfCivilizations();
    }
    
    protected final void editScenario(final int iID) {
        Game_Calendar.TURN_ID = 1;
        CFG.game.setScenarioID(iID);
        CFG.game.loadScenario(true);
        CFG.game.getGameScenarios().loadCoresData_Editor();
        CFG.CREATE_SCENARIO_GAME_DATA_TAG = this.lScenarios_TagsList.get(CFG.game.getScenarioID());
        CFG.CREATE_SCENARIO_NAME = this.getScenarioName(CFG.game.getScenarioID());
        CFG.CREATE_SCENARIO_AUTHOR = this.getScenarioAuthor(CFG.game.getScenarioID());
        CFG.CREATE_SCENARIO_AGE = this.getScenarioAge(CFG.game.getScenarioID());
        CFG.CREATE_SCENARIO_WIKI = this.getScenarioWiki(CFG.game.getScenarioID());
        Game_Calendar.currentYear = this.getScenarioYear(CFG.game.getScenarioID());
        Game_Calendar.currentMonth = this.getScenarioMonth(CFG.game.getScenarioID());
        Game_Calendar.currentDay = this.getScenarioDay(CFG.game.getScenarioID());
    }
    
    protected final int getNumOfCivs(final int i) {
        return this.lScenarios_CivNum.get(i);
    }
    
    protected final void setNumOfCivs(final int i, final int nNumCivs) {
        try {
            this.lScenarios_CivNum.set(i, nNumCivs);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final String getScenarioName(final int i) {
        return this.lScenarios_Names.get(i);
    }
    
    protected final void setScenarioName(final int i, final String nName) {
        try {
            this.lScenarios_Names.set(i, nName);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final String getScenarioWiki(final int i) {
        return this.lScenarios_Wikis.get(i);
    }
    
    protected final String getScenarioAuthor(final int i) {
        return this.lScenarios_Authors.get(i);
    }
    
    protected final void setScenarioAuthor(final int i, final String nAuthor) {
        try {
            this.lScenarios_Authors.set(i, nAuthor);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final String getScenarioTag(final int i) {
        return this.lScenarios_TagsList.get(i);
    }
    
    protected final int getScenarioAge(final int i) {
        return this.lScenarios_Age.get(i);
    }
    
    protected final void setScenarioAge(final int i, final int nAge) {
        try {
            this.lScenarios_Age.set(i, nAge);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final int getScenarioYear(final int i) {
        return this.lScenarios_Year.get(i);
    }
    
    protected final int getScenarioMonth(final int i) {
        return this.lScenarios_Month.get(i);
    }
    
    protected final int getScenarioDay(final int i) {
        return this.lScenarios_Day.get(i);
    }
    
    protected final void setScenarioDay(final int i, final int nDay) {
        try {
            this.lScenarios_Day.set(i, nDay);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final void setScenarioMonth(final int i, final int nMonth) {
        try {
            this.lScenarios_Month.set(i, nMonth);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final void setScenarioYear(final int i, final int nYear) {
        try {
            this.lScenarios_Year.set(i, nYear);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final int getScenario_StartingArmyInCapitals() {
        return this.iScenario_StartingArmyInCapitals;
    }
    
    protected final void setScenario_StartingArmyInCapitals(final int iScenario_StartingArmyInCapitals) {
        this.iScenario_StartingArmyInCapitals = iScenario_StartingArmyInCapitals;
    }
    
    protected final float getScenario_PopulationGrowthRate_Modifier() {
        return this.iScenario_PopulationGrowthRate_Modifier;
    }
    
    protected final void setScenario_PopulationGrowthRate_Modifier(final float iScenario_PopulationGrowthRate_Modifier) {
        this.iScenario_PopulationGrowthRate_Modifier = iScenario_PopulationGrowthRate_Modifier;
    }
    
    protected final float getScenario_EconomyGrowthRate_Modifier() {
        return this.iScenario_EconomyGrowthRate_Modifier;
    }
    
    protected final void setScenario_EconomyGrowthRate_Modifier(final float iScenario_EconomyGrowthRate_Modifier) {
        this.iScenario_EconomyGrowthRate_Modifier = iScenario_EconomyGrowthRate_Modifier;
    }
    
    protected final float getScenario_DiseasesDeathRate_Modifier() {
        return this.iScenario_DiseasesDeathRate_Modifier;
    }
    
    protected final void setScenario_DiseasesDeathRate_Modifier(final float iScenario_DiseasesDeathRate_Modifier) {
        this.iScenario_DiseasesDeathRate_Modifier = iScenario_DiseasesDeathRate_Modifier;
    }
    
    protected final int getScenario_NeutralArmy() {
        return this.iScenario_NeutralArmy;
    }
    
    protected final void setScenario_NeutralArmy(final int iScenario_NeutralArmy) {
        this.iScenario_NeutralArmy = iScenario_NeutralArmy;
    }
    
    protected final int getScenario_StartingPopulation() {
        return this.iScenario_StartingPopulation;
    }
    
    protected final void setScenario_StartingPopulation(final int iScenario_StartingPopulation) {
        this.iScenario_StartingPopulation = iScenario_StartingPopulation;
    }
    
    protected final int getScenario_StartingEconomy() {
        return this.iScenario_StartingEconomy;
    }
    
    protected final void setScenario_StartingEconomy(final int iScenario_StartingEconomy) {
        this.iScenario_StartingEconomy = iScenario_StartingEconomy;
    }
    
    protected final int getScenario_StartingMoney() {
        return this.iScenario_StartingMoney;
    }
    
    protected final void setScenario_StartingMoney(final int iScenario_StartingMoney) {
        this.iScenario_StartingMoney = iScenario_StartingMoney;
    }
    
    protected final String getScenario_ActivePallet_TAG() {
        return this.sScenario_ActivePallet_TAG;
    }
    
    public void setScenario_ActivePallet_TAG(final String sScenario_ActivePallet_TAG) {
        this.sScenario_ActivePallet_TAG = sScenario_ActivePallet_TAG;
    }
    
    protected final boolean getScenarioIsInternal(final int i) {
        return this.isInternal.get(i);
    }
    
    class RandomGame_AoCMode
    {
        protected String sTag;
        protected int iCapitalID;
        
        protected RandomGame_AoCMode(final String sTag) {
            this.iCapitalID = -1;
            this.sTag = sTag;
            this.iCapitalID = -1;
        }
        
        protected RandomGame_AoCMode(final String sTag, final int iCapitalID) {
            this.iCapitalID = -1;
            this.sTag = sTag;
            this.iCapitalID = iCapitalID;
        }
    }
}
