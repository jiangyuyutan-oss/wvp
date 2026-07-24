// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class SettingsManager implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected String LANGUAGE_TAG;
    protected int FONT_MAIN_SIZE;
    protected int FONT_BORDER_SIZE;
    protected int FONT_ARMY_SIZE;
    protected float VOLUME_MUSIC;
    protected float VOLUME_SOUNDS;
    protected float VOLUME_MASTER;
    protected int FONT_BORDER_WIDTH_OF_BORDER;
    protected int PROVINCE_ALPHA;
    protected int OCCUPIED_PROVINCE_ALPHA;
    protected float OCCUPIED_STRIPES_SIZE;
    protected boolean ENABLE_INNER_BORDERS;
    protected boolean DRAW_MOVE_UNITS_ARMY_IN_EVERYSINGLE_PROVINCE;
    protected boolean CONFIRM_END_TURN;
    protected boolean CONFIRM_NO_ORDERS;
    protected boolean CONFIRM_NEXT_PLAYER_TURN;
    protected boolean DRAW_CIVILIZATIONS_NAMES_OVER_PRPOVINCES_IN_GAME;
    protected int PERCETANGE_OF_CITIES_ON_MAP;
    protected int TURNS_BETWEEN_AUTOSAVE;
    protected boolean CONTINUOUS_RENDERING;
    protected float CITIES_FONT_SCALE;
    protected final int CITIES_DEFAULT_FONT_SIZE = 10;
    protected Color_GameData civNamesFontColor;
    protected float civNamesFontColor_ALPHA;
    protected Color_GameData civNamesFontColorBorder;
    protected float civNamesFontColorBorder_ALPHA;
    protected float CIV_NAMES_MIN_SCALE_OF_FONT;
    protected int CIVILIZATIONS_NAMES_INTERVAL;
    protected Color_GameData COLOR_PROVINCE_BG_WASTELAND;
    protected float PROVINCE_ALPHA_WASTELAND;
    protected Color_GameData COLOR_PROVINCE_DISCOVERY;
    protected float COLOR_PROVINCE_DISCOVERY_ALPHA;
    protected String sMoveLine;
    protected String sHighlightLine;
    protected int GRAPH_DATA_LIMIT_PROVINCES;
    protected int GRAPH_DATA_LIMIT_POPULATION;
    protected int GRAPH_DATA_LIMIT_RANK;
    protected int GRAPH_DATA_LIMIT_TECH_LEVEL;
    protected int GRAPH_DATA_LIMIT_PLAYER_DATA;
    protected float STOP_SCALING_ARMY;
    protected boolean showNextPlayerView;
    protected boolean showOrderOfMovesView;
    protected boolean loadCursor;
    protected boolean gameRated;
    protected boolean randomLeaders;
    
    SettingsManager() {
        this.LANGUAGE_TAG = null;
        this.FONT_MAIN_SIZE = -1;
        this.FONT_BORDER_SIZE = 36;
        this.FONT_ARMY_SIZE = -1;
        this.VOLUME_MUSIC = 0.4f;
        this.VOLUME_SOUNDS = 0.55f;
        this.VOLUME_MASTER = 1.0f;
        this.FONT_BORDER_WIDTH_OF_BORDER = 1;
        this.PROVINCE_ALPHA = 100;
        this.OCCUPIED_PROVINCE_ALPHA = 100;
        this.OCCUPIED_STRIPES_SIZE = 2.0f;
        this.ENABLE_INNER_BORDERS = true;
        this.DRAW_MOVE_UNITS_ARMY_IN_EVERYSINGLE_PROVINCE = true;
        this.CONFIRM_END_TURN = false;
        this.CONFIRM_NO_ORDERS = false;
        this.CONFIRM_NEXT_PLAYER_TURN = true;
        this.DRAW_CIVILIZATIONS_NAMES_OVER_PRPOVINCES_IN_GAME = true;
        this.PERCETANGE_OF_CITIES_ON_MAP = 24;
        this.TURNS_BETWEEN_AUTOSAVE = 50;
        this.CONTINUOUS_RENDERING = false;
        this.CITIES_FONT_SCALE = 0.35f;
        this.civNamesFontColor = new Color_GameData(0.0f, 0.0f, 0.0f);
        this.civNamesFontColor_ALPHA = 0.85f;
        this.civNamesFontColorBorder = new Color_GameData(0.58f, 0.58f, 0.58f);
        this.civNamesFontColorBorder_ALPHA = 0.45f;
        this.CIV_NAMES_MIN_SCALE_OF_FONT = 0.5f;
        this.CIVILIZATIONS_NAMES_INTERVAL = 1000;
        this.COLOR_PROVINCE_BG_WASTELAND = new Color_GameData(0.7882353f, 0.64705884f, 0.5137255f);
        this.PROVINCE_ALPHA_WASTELAND = 0.2f;
        this.COLOR_PROVINCE_DISCOVERY = new Color_GameData(0.039215688f, 0.039215688f, 0.11764706f);
        this.COLOR_PROVINCE_DISCOVERY_ALPHA = 0.11764706f;
        this.sMoveLine = "default";
        this.sHighlightLine = "62";
        this.GRAPH_DATA_LIMIT_PROVINCES = 100;
        this.GRAPH_DATA_LIMIT_POPULATION = 100;
        this.GRAPH_DATA_LIMIT_RANK = 75;
        this.GRAPH_DATA_LIMIT_TECH_LEVEL = 50;
        this.GRAPH_DATA_LIMIT_PLAYER_DATA = 100;
        this.STOP_SCALING_ARMY = 2.0f;
        this.showNextPlayerView = false;
        this.showOrderOfMovesView = false;
        this.loadCursor = false;
        this.gameRated = false;
        this.randomLeaders = false;
    }
    
    protected final void updateCitiesFontScale() {
        this.CITIES_FONT_SCALE = 10.0f / this.FONT_MAIN_SIZE;
    }
}
