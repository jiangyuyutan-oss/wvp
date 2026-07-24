// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.Iterator;
import com.badlogic.gdx.graphics.Texture;
import java.util.ArrayList;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import java.util.List;

class Map
{
    private int iActiveMapID;
    private List<String> sMAP_TAGS;
    private List<String> sMAP_LANG_KEY;
    private List<Integer> iMAP_NUM_OF_PROVINCES;
    private List<Integer> iMAP_SCALE;
    private List<Integer> iMAP_DEFAULT_SCALE;
    private List<String> sMAP_BACKGROUND_NAME;
    private List<String> sMAP_CONTINENTS_PACKAGE_TAG;
    private List<String> sMAP_REGIONS_PACKAGE_TAG;
    private List<String> sMAP_AUTHOR;
    private List<Boolean> MAP_WORLD_MAP;
    private List<String> MAP_SCENARIO;
    private List<String> sMAP_WIKI;
    private List<Image> iMAP_ICON;
    private Map_BG mapBG;
    private Map_Coordinates mapCoordinates;
    private Map_TouchManager mapTouchManager;
    private Map_Scroll mapScroll;
    private Map_Scale mapScale;
    private Map_Continents mapContinents;
    private Map_Regions mapRegions;
    protected int iNumOfBasins;
    protected static boolean GAME_CRASHED_LOADED_MIN_SCALE;
    
    protected Map() {
        this.iActiveMapID = 0;
        this.mapBG = null;
        this.mapCoordinates = null;
        this.mapTouchManager = null;
        this.mapScroll = null;
        this.mapScale = null;
        this.mapContinents = null;
        this.mapRegions = null;
        this.iNumOfBasins = 0;
        Config data = new Config();
        final Json json = new Json();
        json.setElementType(Config.class, "Map", Maps.class);
        data = json.fromJson(Config.class, Gdx.files.internal("map/Age_of_Civilizations.json").reader("UTF8"));
        this.sMAP_TAGS = new ArrayList<String>();
        for (final Object e : data.Map) {
            final Maps tempMapFolder = (Maps)e;
            this.sMAP_TAGS.add(tempMapFolder.Folder);
        }
        this.sMAP_LANG_KEY = new ArrayList<String>();
        this.iMAP_NUM_OF_PROVINCES = new ArrayList<Integer>();
        this.iMAP_SCALE = new ArrayList<Integer>();
        this.iMAP_DEFAULT_SCALE = new ArrayList<Integer>();
        this.sMAP_BACKGROUND_NAME = new ArrayList<String>();
        this.sMAP_AUTHOR = new ArrayList<String>();
        this.sMAP_WIKI = new ArrayList<String>();
        this.sMAP_CONTINENTS_PACKAGE_TAG = new ArrayList<String>();
        this.sMAP_REGIONS_PACKAGE_TAG = new ArrayList<String>();
        this.iMAP_ICON = new ArrayList<Image>();
        this.MAP_WORLD_MAP = new ArrayList<Boolean>();
        this.MAP_SCENARIO = new ArrayList<String>();
        for (int i = 0, iSize = this.sMAP_TAGS.size(); i < iSize; ++i) {
            data = new Config();
            json.setElementType(Config.class, "Map", MapInformations.class);
            data = json.fromJson(Config.class, Gdx.files.internal("map/" + this.sMAP_TAGS.get(i) + "/" + "config" + ".json").reader("UTF8"));
            final Iterator iterator2 = data.Map.iterator();
            if (iterator2.hasNext()) {
                final Object e2 = iterator2.next();
                final MapInformations tempMapFolder2 = (MapInformations)e2;
                this.sMAP_LANG_KEY.add(tempMapFolder2.MapName);
                this.sMAP_AUTHOR.add(tempMapFolder2.Author);
                this.sMAP_BACKGROUND_NAME.add(tempMapFolder2.BackgroundName);
                this.sMAP_CONTINENTS_PACKAGE_TAG.add(tempMapFolder2.ContinentsPackage);
                this.sMAP_REGIONS_PACKAGE_TAG.add(tempMapFolder2.RegionsPackage);
                this.iMAP_NUM_OF_PROVINCES.add(tempMapFolder2.NumberOfProvinces);
                this.iMAP_SCALE.add(tempMapFolder2.MapScale + (CFG.isDesktop() ? (CFG.XHDPI ? 1 : 0) : (CFG.isAndroid() ? ((CFG.XXXXHDPI || CFG.XXXHDPI || CFG.XXHDPI) ? 2 : (CFG.XHDPI ? 1 : 0)) : 0)));
                this.iMAP_DEFAULT_SCALE.add(tempMapFolder2.MapScale);
                this.MAP_WORLD_MAP.add(tempMapFolder2.WorldMap);
                this.MAP_SCENARIO.add(tempMapFolder2.Scenario);
                this.sMAP_WIKI.add(tempMapFolder2.Wiki);
            }
            this.iMAP_ICON.add(new Image(new Texture(Gdx.files.internal("map/" + this.sMAP_TAGS.get(i) + "/" + "ico.png"))));
        }
        this.mapBG = new Map_BG();
        this.mapCoordinates = new Map_Coordinates();
        this.mapTouchManager = new Map_TouchManager();
        this.mapScroll = new Map_Scroll();
        this.mapScale = new Map_Scale();
    }
    
    protected final void loadSettings_ActiveMap() {
        try {
            try {
                final FileHandle file = Gdx.files.local("settings_map");
                final SaveActiveMap_GameData tempActiveMapData = (SaveActiveMap_GameData)CFG.deserialize(file.readBytes());
                if (tempActiveMapData.iActiveMapID >= 0 && tempActiveMapData.iActiveMapID < this.getNumOfMaps()) {
                    CFG.map.setMapScale(tempActiveMapData.iActiveMapID, tempActiveMapData.iActiveMapScale);
                    CFG.map.setActiveMapID(tempActiveMapData.iActiveMapID);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle file2 = Gdx.files.internal("settings_map");
                final SaveActiveMap_GameData tempActiveMapData2 = (SaveActiveMap_GameData)CFG.deserialize(file2.readBytes());
                if (tempActiveMapData2.iActiveMapID >= 0 && tempActiveMapData2.iActiveMapID < this.getNumOfMaps()) {
                    CFG.map.setMapScale(tempActiveMapData2.iActiveMapID, tempActiveMapData2.iActiveMapScale);
                    CFG.map.setActiveMapID(tempActiveMapData2.iActiveMapID);
                }
            }
        }
        catch (GdxRuntimeException ex2) {}
        catch (ClassNotFoundException ex3) {}
        catch (IOException ex4) {}
        try {
            try {
                final FileHandle file = Gdx.files.local("status");
                final SaveActiveMap_Status_GameData tempActiveMapData3 = (SaveActiveMap_Status_GameData)CFG.deserialize(file.readBytes());
                this.load_MinScale();
            }
            catch (GdxRuntimeException ex) {
                final FileHandle file2 = Gdx.files.internal("status");
                final SaveActiveMap_Status_GameData tempActiveMapData4 = (SaveActiveMap_Status_GameData)CFG.deserialize(file2.readBytes());
                this.load_MinScale();
            }
        }
        catch (GdxRuntimeException ex5) {}
        catch (ClassNotFoundException ex6) {}
        catch (IOException ex7) {}
    }
    
    protected final void load_MinScale() {
        final FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_Map_Path(this.getActiveMapID()) + "data/" + "scales/" + "provinces/" + "Age_of_Civilizations");
        final String tempT = tempFileT.readString();
        final String[] tagsSPLITED = tempT.split(";");
        CFG.map.setMapScale(this.getActiveMapID(), Integer.parseInt(tagsSPLITED[0]));
        this.load_DeleteStatusFile();
        Map.GAME_CRASHED_LOADED_MIN_SCALE = true;
    }
    
    protected final void load_DeleteStatusFile() {
        try {
            Gdx.files.local("status").delete();
        }
        catch (GdxRuntimeException ex) {
            try {
                Gdx.files.internal("status").delete();
            }
            catch (GdxRuntimeException ex2) {}
        }
    }
    
    protected final void initMapContinents() {
        this.mapContinents = new Map_Continents(this.sMAP_CONTINENTS_PACKAGE_TAG.get(this.getActiveMapID()));
    }
    
    protected final void initMapRegions() {
        this.mapRegions = new Map_Regions(this.sMAP_REGIONS_PACKAGE_TAG.get(this.getActiveMapID()));
    }
    
    protected final void update() {
        this.mapScale.update();
        this.mapScroll.update();
        this.mapCoordinates.update();
    }
    
    protected final void drawMap(final SpriteBatch oSB) {
        if (this.mapBG.requestToDisposeMinimap) {
            this.mapBG.disposeMinimapOfCivilizations_Real();
        }
        this.mapBG.drawMinimapTexture_Generate(oSB);
        this.mapBG.drawMap(oSB, this.mapCoordinates.getPosX(), this.mapCoordinates.getPosY());
        this.mapBG.drawMapBorder(oSB, this.mapCoordinates.getPosX(), this.mapCoordinates.getPosY());
    }
    
    protected final String getFile_ActiveMap_Path() {
        return this.sMAP_TAGS.get(this.iActiveMapID) + "/";
    }
    
    protected final String getFile_Map_Path(final int nMapID) {
        return this.sMAP_TAGS.get(nMapID) + "/";
    }
    
    protected final String getMapName_Just(final int i) {
        return CFG.langManager.get(this.getMapLangKey(i));
    }
    
    protected final String getMapName(final int i) {
        return CFG.langManager.get(this.getMapLangKey(i)) + " | " + this.getMapNumOfProvinces(i) + " " + CFG.langManager.get("Provinces");
    }
    
    protected final void updateWorldMap() {
        this.mapBG.updateWorldMap();
        this.mapCoordinates.updateWorldMap();
    }
    
    protected final Map_BG getMapBG() {
        return this.mapBG;
    }
    
    protected final Map_Coordinates getMapCoordinates() {
        return this.mapCoordinates;
    }
    
    protected final Map_TouchManager getMapTouchManager() {
        return this.mapTouchManager;
    }
    
    protected final Map_Scroll getMapScroll() {
        return this.mapScroll;
    }
    
    protected final Map_Scale getMapScale() {
        return this.mapScale;
    }
    
    protected final Map_Continents getMapContinents() {
        return this.mapContinents;
    }
    
    protected final Map_Regions getMapRegions() {
        return this.mapRegions;
    }
    
    protected final int getActiveMapID() {
        return this.iActiveMapID;
    }
    
    protected final void setActiveMapID(final int iActiveMapID) {
        if (this.iActiveMapID != iActiveMapID) {
            this.iActiveMapID = iActiveMapID;
            this.updateWorldMap();
        }
    }
    
    protected final String getMapLangKey(final int i) {
        return this.sMAP_LANG_KEY.get(i);
    }
    
    protected final int getMapNumOfProvinces(final int i) {
        return this.iMAP_NUM_OF_PROVINCES.get(i);
    }
    
    protected final int getNumOfMaps() {
        return this.sMAP_TAGS.size();
    }
    
    protected final Image getIcon(final int i) {
        return this.iMAP_ICON.get(i);
    }
    
    protected final String getMapBackgroundName(final int i) {
        return this.sMAP_BACKGROUND_NAME.get(i);
    }
    
    protected final String getMapAuthor(final int i) {
        return this.sMAP_AUTHOR.get(i);
    }
    
    protected final String getMapWiki(final int i) {
        return this.sMAP_WIKI.get(i);
    }
    
    protected final int setMapScale(final int i, final int nMapScale) {
        return this.iMAP_SCALE.set(i, nMapScale);
    }
    
    protected final int getMapScale(final int i) {
        return this.iMAP_SCALE.get(i);
    }
    
    protected final int getMapDefaultScale(final int i) {
        return this.iMAP_DEFAULT_SCALE.get(i);
    }
    
    protected final String getMapContinentsPackageTag(final int i) {
        return this.sMAP_CONTINENTS_PACKAGE_TAG.get(i);
    }
    
    protected final String getMapRegionsPackageTag(final int i) {
        return this.sMAP_REGIONS_PACKAGE_TAG.get(i);
    }
    
    protected final boolean getMapWorldMap(final int i) {
        return this.MAP_WORLD_MAP.get(i);
    }
    
    protected final String getMapDefaultScenario(final int i) {
        return this.MAP_SCENARIO.get(i);
    }
    
    static {
        Map.GAME_CRASHED_LOADED_MIN_SCALE = false;
    }
    
    protected static class Config
    {
        private String Age_of_Civilizations;
        private ArrayList Map;
        
        protected void setMapData(final ArrayList nMap) {
            this.Map = nMap;
        }
    }
    
    protected static class Maps
    {
        private String Folder;
    }
    
    protected static class Mapsrr
    {
        private String Folder;
    }
    
    protected static class MapInformations
    {
        private String MapName;
        private String Author;
        private String BackgroundName;
        private String ContinentsPackage;
        private String RegionsPackage;
        private int NumberOfProvinces;
        private int MapScale;
        private boolean WorldMap;
        private String Scenario;
        private String Wiki;
    }
}
