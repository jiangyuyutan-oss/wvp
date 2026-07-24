// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Player
{
    protected Save_Player_GameData savePlayer;
    private Image flagOfCivilization;
    private boolean noOrders;
    private List<Boolean> fogOfWar;
    protected Statistics_Civ_GameData statistics_Civ_GameData;
    protected int iTurnPopulation;
    protected int iTurnEconomy;
    protected int iBefore_PosX;
    protected int iBefore_PosY;
    protected float fBefore_Scale;
    protected int iBefore_ActiveProvince;
    protected int iACTIVE_VIEW_MODE;
    protected int visible_CivInfo;
    protected boolean visible_Outliner;
    protected int visible_CensusOfProvince;
    protected boolean visible_Wars;
    protected int visible_WarStats;
    protected boolean visible_Alliances;
    protected int visible_Alliance;
    protected boolean visible_Rank;
    protected boolean visible_WorldPop;
    protected boolean visible_VictoryConditions;
    protected boolean visible_ConqueredProvinces;
    protected boolean visible_BuildingsConstructed;
    protected boolean visible_RecruitedArmy;
    protected boolean visible_Army;
    protected boolean visible_Tribute;
    protected boolean visible_Technology;
    protected boolean visible_MapModes;
    protected boolean visible_BuildingsMore;
    protected boolean visible_History;
    protected boolean visible_HRE;
    
    protected Player(final int iCivID) {
        this.savePlayer = new Save_Player_GameData();
        this.flagOfCivilization = null;
        this.iTurnPopulation = 0;
        this.iTurnEconomy = 0;
        this.iBefore_PosY = -999999;
        this.iACTIVE_VIEW_MODE = -1;
        this.visible_CivInfo = -1;
        this.visible_Outliner = false;
        this.visible_CensusOfProvince = -1;
        this.visible_Wars = false;
        this.visible_WarStats = -1;
        this.visible_Alliances = false;
        this.visible_Alliance = -1;
        this.visible_Rank = false;
        this.visible_WorldPop = false;
        this.visible_VictoryConditions = false;
        this.visible_ConqueredProvinces = false;
        this.visible_BuildingsConstructed = false;
        this.visible_RecruitedArmy = false;
        this.visible_Army = false;
        this.visible_Tribute = false;
        this.visible_Technology = false;
        this.visible_MapModes = false;
        this.visible_BuildingsMore = false;
        this.visible_History = false;
        this.visible_HRE = false;
        this.setCivID(iCivID);
        this.noOrders = true;
        this.initFogOfWar();
        this.initMetProvince(true);
        this.initMetCivilization(true);
    }
    
    protected Player(final Save_Player_GameData savedPlayer) {
        this.savePlayer = new Save_Player_GameData();
        this.flagOfCivilization = null;
        this.iTurnPopulation = 0;
        this.iTurnEconomy = 0;
        this.iBefore_PosY = -999999;
        this.iACTIVE_VIEW_MODE = -1;
        this.visible_CivInfo = -1;
        this.visible_Outliner = false;
        this.visible_CensusOfProvince = -1;
        this.visible_Wars = false;
        this.visible_WarStats = -1;
        this.visible_Alliances = false;
        this.visible_Alliance = -1;
        this.visible_Rank = false;
        this.visible_WorldPop = false;
        this.visible_VictoryConditions = false;
        this.visible_ConqueredProvinces = false;
        this.visible_BuildingsConstructed = false;
        this.visible_RecruitedArmy = false;
        this.visible_Army = false;
        this.visible_Tribute = false;
        this.visible_Technology = false;
        this.visible_MapModes = false;
        this.visible_BuildingsMore = false;
        this.visible_History = false;
        this.visible_HRE = false;
        this.setCivID(savedPlayer.iCivID);
        this.savePlayer = savedPlayer;
        this.noOrders = true;
        this.initFogOfWar();
    }
    
    protected final float buildPlayerScore() {
        float out = 1.0f;
        for (int i = 0; i < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++i) {
            out += 2.45f * CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getPopulationData().getPopulation() / CFG.game.getGameScenarios().getScenario_StartingPopulation();
            out += 2.25f * CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getEconomy() / CFG.game.getGameScenarios().getScenario_StartingEconomy();
        }
        out += 0.075f * CFG.game.getCiv(this.getCivID()).civGameData.iNumOfConqueredProvinces;
        return out;
    }
    
    protected final void initMetProvince(final boolean nValue) {
        this.savePlayer.metProvince = new ArrayList<Boolean>();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            this.savePlayer.metProvince.add(nValue);
        }
    }
    
    protected final void initMetCivilization(final boolean nValue) {
        this.savePlayer.metCivilization = new ArrayList<Boolean>();
        for (int i = 0; i < CFG.game.getCivsSize(); ++i) {
            this.savePlayer.metCivilization.add(nValue);
        }
    }
    
    protected final void initFogOfWar() {
        this.fogOfWar = new ArrayList<Boolean>();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            this.fogOfWar.add(false);
        }
    }
    
    protected final void buildMetProvincesAndCivs() {
        this.initMetProvince(false);
        this.initMetCivilization(false);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (this.getFogOfWar(i)) {
                this.savePlayer.metProvince.set(i, true);
                this.savePlayer.metCivilization.set(CFG.game.getProvince(i).getCivID(), true);
                if ((!CFG.game.getProvince(i).getSeaProvince() && (CFG.game.getProvince(i).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getAllianceID()))) || CFG.gameAction.hasArmyInProvince(i, this.getCivID()) || CFG.gameAction.hasArmyInProvince_AllianceID(i, CFG.game.getCiv(this.getCivID()).getAllianceID())) {
                    for (int j = 0; j < CFG.game.getProvince(i).getNeighboringProvincesSize(); ++j) {
                        this.savePlayer.metProvince.set(CFG.game.getProvince(i).getNeighboringProvinces(j), true);
                        this.savePlayer.metCivilization.set(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j)).getCivID(), true);
                    }
                }
            }
        }
        if (CFG.game.getCiv(this.getCivID()).getIsPartOfHolyRomanEmpire()) {
            for (int i = 0; i < CFG.holyRomanEmpire_Manager.getHRE().getPrincesSize(); ++i) {
                for (int j = 0; j < CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(i)).getNumOfProvinces(); ++j) {
                    if (CFG.game.getProvince(CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(i)).getProvinceID(j)).getIsPartOfHolyRomanEmpire()) {
                        this.savePlayer.metProvince.set(CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(i)).getProvinceID(j), true);
                    }
                }
                this.savePlayer.metCivilization.set(CFG.holyRomanEmpire_Manager.getHRE().getPrince(i), true);
            }
        }
        this.buildMetProvinces_BasedOnDistance();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            for (int j = 0; j < CFG.game.getCiv(i).getCivRegionsSize(); ++j) {
                int regionMet = 0;
                int regionNotMet = 0;
                for (int k = 0; k < CFG.game.getCiv(i).getCivRegion(j).getProvincesSize(); ++k) {
                    if (this.getMetProvince(CFG.game.getCiv(i).getCivRegion(j).getProvince(k))) {
                        ++regionMet;
                    }
                    else {
                        ++regionNotMet;
                    }
                }
                if (regionMet > 0 && regionNotMet < 4) {
                    for (int k = 0; k < CFG.game.getCiv(i).getCivRegion(j).getProvincesSize(); ++k) {
                        this.savePlayer.metProvince.set(CFG.game.getCiv(i).getCivRegion(j).getProvince(k), true);
                    }
                }
            }
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() == 0) {
                this.savePlayer.metCivilization.set(i, true);
            }
        }
        for (int i = 0; i < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++i) {
            for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getPopulationData().getNationalitiesSize(); ++j) {
                this.savePlayer.metCivilization.set(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(i)).getPopulationData().getCivID(j), true);
            }
        }
    }
    
    protected final void buildMetProvinces_BasedOnDistance() {
        final float tempDis = CFG.gameAges.getAge_FogOfWarDiscovery_MetProvinces(Game_Calendar.CURRENT_AGEID);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!this.getMetProvince(i)) {
                if (!Game_Calendar.getColonizationOfWastelandIsEnabled() && CFG.game.getProvince(i).getWasteland() >= 0) {
                    this.savePlayer.metProvince.set(i, true);
                    this.savePlayer.metCivilization.set(CFG.game.getProvince(i).getCivID(), true);
                }
                for (int j = 0; j < CFG.game.getCiv(this.getCivID()).getNumOfProvinces(); ++j) {
                    if (CFG.game_NextTurnUpdate.getDistanceFromAToB_PercOfMax(CFG.game.getCiv(this.getCivID()).getProvinceID(j), i) * ((CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(j)).getContinent() == CFG.game.getProvince(i).getContinent()) ? 0.715f : 1.0f) < (tempDis + tempDis * 0.325f * (1.0f - Math.min(Math.abs(CFG.game.getProvince(CFG.game.getCiv(this.getCivID()).getProvinceID(j)).getCenterY() - CFG.game.getProvince(i).getCenterY()) / (CFG.map.getMapBG().getHeight() / 10.0f), 1.0f))) * CFG.game.getCiv(this.getCivID()).getTechnologyLevel()) {
                        this.savePlayer.metProvince.set(i, true);
                        this.savePlayer.metCivilization.set(CFG.game.getProvince(i).getCivID(), true);
                        break;
                    }
                }
            }
        }
    }
    
    protected final void loadPlayersFlag(final Image tFlag) {
        this.disposePlayersFlag();
        this.flagOfCivilization = tFlag;
    }
    
    protected final void loadPlayersFlag() {
        this.disposePlayersFlag();
        if (CFG.game.getCiv(this.savePlayer.iCivID).getCivTag().indexOf(59) > 0) {
            CFG.unionFlagsToGenerate_Manager.lFlags.add(new UnionFlagsToGenerate());
            final int tGenerateID = CFG.unionFlagsToGenerate_Manager.lFlags.size() - 1;
            final String[] tempD = CFG.game.getCiv(this.savePlayer.iCivID).getCivTag().split(";");
            for (int i = 0; i < tempD.length; ++i) {
                CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).lTags.add(tempD[i]);
            }
            CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).typeOfAction = UnionFlagsToGenerate_TypesOfAction.PLAYER_ID;
            CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).iID = this.getCivID();
            return;
        }
        try {
            try {
                this.flagOfCivilization = new Image(new Texture(Gdx.files.internal("game/flagsH/" + CFG.game.getCiv(this.savePlayer.iCivID).getCivTag() + ".png")), Texture.TextureFilter.Linear);
            }
            catch (GdxRuntimeException e) {
                if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.savePlayer.iCivID).getIdeologyID()).REVOLUTIONARY) {
                    this.flagOfCivilization = new Image(new Texture(Gdx.files.internal("game/flagsH/rb" + (CFG.game.getCiv(this.savePlayer.iCivID).getCivID() + CFG.game.getCiv(this.savePlayer.iCivID).getCivTag().charAt(0)) % 6 + ".png")), Texture.TextureFilter.Nearest);
                    return;
                }
                try {
                    this.flagOfCivilization = new Image(new Texture(Gdx.files.internal("game/flagsH/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + ".png")), Texture.TextureFilter.Linear);
                }
                catch (GdxRuntimeException exr) {
                    if (CFG.isAndroid()) {
                        try {
                            this.flagOfCivilization = new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                        }
                        catch (GdxRuntimeException eq) {
                            this.flagOfCivilization = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                        }
                        return;
                    }
                    this.flagOfCivilization = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                }
            }
        }
        catch (GdxRuntimeException ex) {
            this.disposePlayersFlag();
        }
        catch (OutOfMemoryError e2) {
            this.disposePlayersFlag();
        }
        catch (RuntimeException e3) {
            this.disposePlayersFlag();
        }
    }
    
    protected final void disposePlayersFlag() {
        try {
            if (this.flagOfCivilization != null) {
                this.flagOfCivilization.getTexture().dispose();
                this.flagOfCivilization = null;
            }
        }
        catch (RuntimeException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final int getCivID() {
        return this.savePlayer.iCivID;
    }
    
    protected final void setCivID(final int nCivID) {
        try {
            if (this.savePlayer.iCivID >= 0 && this.savePlayer.iCivID < CFG.game.getCivsSize()) {
                CFG.game.getCiv(this.savePlayer.iCivID).setControlledByPlayer(false);
            }
            this.savePlayer.iCivID = nCivID;
            if (this.savePlayer.iCivID >= 0 && this.savePlayer.iCivID < CFG.game.getCivsSize()) {
                CFG.game.getCiv(this.savePlayer.iCivID).setControlledByPlayer(true);
                this.statistics_Civ_GameData = CFG.serviceRibbon_Manager.loadStatistics_Civ(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag());
            }
        }
        catch (IndexOutOfBoundsException ex) {
            this.savePlayer.iCivID = nCivID;
        }
        catch (NullPointerException e) {
            this.savePlayer.iCivID = nCivID;
        }
    }
    
    protected final void tryLoadStats() {
        this.statistics_Civ_GameData = CFG.serviceRibbon_Manager.loadStatistics_Civ(CFG.game.getCiv(this.savePlayer.iCivID).getCivTag());
    }
    
    protected final boolean getNoOrders() {
        return this.noOrders;
    }
    
    protected final void setNoOrders(final boolean noOrders) {
        this.noOrders = noOrders;
    }
    
    protected final Image getFlag() {
        return (this.flagOfCivilization == null) ? CFG.game.getCiv(this.savePlayer.iCivID).getFlag() : this.flagOfCivilization;
    }
    
    protected final boolean getMetProvince(final int i) {
        try {
            return this.savePlayer.metProvince.get(i);
        }
        catch (IndexOutOfBoundsException ex) {
            return true;
        }
    }
    
    protected final void setMetProvince(final int i, final boolean met) {
        try {
            this.savePlayer.metProvince.set(i, met);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final boolean getMetCivilization(final int i) {
        try {
            return this.savePlayer.metCivilization.get(i);
        }
        catch (IndexOutOfBoundsException ex) {
            return true;
        }
    }
    
    protected final void setMetCivilization(final int i, final boolean met) {
        try {
            this.savePlayer.metCivilization.set(i, met);
        }
        catch (IndexOutOfBoundsException ex) {}
    }
    
    protected final void addMetCivilization(final boolean metCiv) {
        this.savePlayer.metCivilization.add(metCiv);
    }
    
    protected final boolean getMetAlliance(final int nAllianceID) {
        for (int i = 0; i < CFG.game.getAlliance(nAllianceID).getCivilizationsSize(); ++i) {
            if (this.getMetCivilization(CFG.game.getAlliance(nAllianceID).getCivilization(i))) {
                return true;
            }
        }
        return false;
    }
    
    protected final boolean getFogOfWar(final int i) {
        try {
            return this.fogOfWar.get(i);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return true;
        }
    }
    
    protected final void setFogOfWar(final int i, final boolean isVisible) {
        try {
            this.fogOfWar.set(i, isVisible);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
    }
    
    protected final void setFogOfWar_ExtraCheck(final int i, final boolean isVisible) {
        try {
            this.fogOfWar.set(i, isVisible || CFG.game.getProvince(i).getArmyCivID(this.getCivID()) > 0);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
        }
    }
}
