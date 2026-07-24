// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.OutputStream;
import java.io.IOException;
import java.util.ArrayList;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import java.util.List;
import java.util.Random;
import java.util.HashMap;
import com.badlogic.gdx.graphics.Color;

class CFG
{
    protected static boolean LOGS;
    protected static boolean DEBUG_MODE;
    protected static String sDEBUG;
    protected static final String AGE_OF_CIVLIZATIONS = "Age of Civilizations II";
    protected static final String VERSION = "1.01415_ELA";
    protected static int iAgeOfCivilizationsWidth;
    protected static final String sJakowski = "\u0141ukasz Jakowski";
    protected static final String sJakowski_2 = "Lukasz Jakowski";
    protected static final String sJakowskiGames = "\u0141ukasz Jakowski Games";
    protected static final String sJakowskiGames_2 = "Lukasz Jakowski Games";
    protected static int iJakowskiGamesWidth;
    protected static final String sJakowskiGames_Presents = "presents";
    protected static int iJakowskiGames_PresentsWidth;
    protected static boolean LANDSCAPE;
    protected static EditorManager editorManager;
    protected static final String FILE_UI_PATH = "UI/";
    protected static final String FILE_GAME_PATH = "game/";
    protected static final String FILE_MAP_PATH = "map/";
    protected static final String FILE_MAP_UPDATE_PATH = "update/";
    protected static final String FILE_MAPS_DATA_PATH = "data/";
    protected static final String FILE_MAP_BACKGROUND_PATH = "backgrounds/";
    protected static final String FILE_MAP_CONTINENTS_PATH = "continents/";
    protected static final String FILE_MAP_CONTINENTS_PACKGES_PATH = "packges/";
    protected static final String FILE_MAP_CONTINENTS_PACKGES_DATA_PATH = "packges_data/";
    protected static final String FILE_MAP_REGIONS_PATH = "regions/";
    protected static final String FILE_MAP_REGIONS_PACKGES_PATH = "packges/";
    protected static final String FILE_MAP_REGIONS_PACKGES_DATA_PATH = "packges_data/";
    protected static final String FILE_LANGUAGES_JUST_PATH = "languages/";
    protected static final String FILE_LANGUAGES_PATH = "languages/Bundle";
    protected static final String FILE_LANGUAGES_CIVS_PATH = "languages/civilizations/Bundle";
    protected static final String FILE_LANGUAGES_LOADING_PATH = "languages/loading/Bundle";
    protected static final String FILE_SETTINGS = "settings";
    protected static final String FILE_SETTINGS_LAST_ACTIVE_MAP = "settings_map";
    protected static final String FILE_SETTINGS_LOADING_STATUS = "status";
    protected static final String FILE_CONFIG = "config.ini";
    protected static final String FILE_UI_FONTS_PATH = "fonts/";
    protected static final String FILE_UI_FONT_CHARACTERS_MAIN_PATH = "characters_main";
    protected static final String FILE_UI_ICONS_PATH = "icons/";
    protected static final String FILE_UI_CROWNS_PATH = "crowns/";
    protected static final String FILE_UI_MOVE_STYLES_PATH = "move_styles/";
    protected static final String FILE_UI_ICONS_RELIGIONS_PATH = "religions/";
    protected static final String FILE_UI_BUTTONS_PATH = "buttons/";
    protected static final String FILE_UI_SR_PATH = "sr/";
    protected static final String FILE_UI_SR_OVER_PATH = "sr_over/";
    protected static final String FILE_UI_TOPBAR_PATH = "top/";
    protected static final String FILE_UI_BOTBAR_PATH = "bot/";
    protected static final String FILE_UI_LINES_PATH = "lines/";
    protected static final String FILE_UI_LOADING_PATH = "loading/";
    protected static final String FILE_UI_FLAGS_PATH = "flags/";
    protected static final String FILE_UI_TERRAIN_PATH = "terrain/";
    protected static final String FILE_UI_BOTTOM_PATH = "bottom/";
    protected static final String FILE_UI_EDITOR_PATH = "editor/";
    protected static final String FILE_UI_DIALOG_PATH = "dialog/";
    protected static final String FILE_UI_TITLE_PATH = "title/";
    protected static final String FILE_UI_MAIN_MENU_PATH = "main_menu/";
    protected static final String FILE_UI_NEW_GAME_PATH = "new_game/";
    protected static final String FILE_UI_SLIDE_PATH = "slide/";
    protected static final String FILE_UI_PICKER_PATH = "picker/";
    protected static final String FILE_UI_ARMY_PATH = "army/";
    protected static final String FILE_UI_DIFFICULTY_PATH = "difficulty/";
    protected static final String FILE_UI_GRAPH_PATH = "graph/";
    protected static final String FILE_UI_EVENTS_PATH = "events/";
    protected static final String FILE_UI_EVENTS_DEFAULT = "default.png";
    protected static final String FILE_GAME_LIST = "Age_of_Civilizations";
    protected static final String FILE_GAME_LIST_ACTIVE = "_Active";
    protected static final String FILE_MUSIC = "music/";
    protected static final String FILE_SOUNDS = "sounds/";
    protected static final String FILE_IDEOLOGIES_LIST = "Governments";
    protected static final String FILE_AGES_LIST = "Ages";
    protected static final String FILE_PLAGUES_LIST = "Diseases";
    protected static final String FILE_GAME_FLAGS_EDITOR_PATH = "flags_editor/";
    protected static final String FILE_GAME_FLAGS_EDITOR_DIVISIONS_PATH = "divisions/";
    protected static final String FILE_GAME_FLAGS_EDITOR_DIVISIONS_LIST = "divisions";
    protected static final String FILE_GAME_FLAGS_EDITOR_OVERLAYS_PATH = "overlays/";
    protected static final String FILE_GAME_FLAGS_EDITOR_OVERLAYS_LIST = "overlays";
    protected static final String FILE_GAME_UNIONS_PATH = "unions/";
    protected static final String FILE_GAME_UNIONS_DATA = "data";
    protected static final String FILE_GAME_CIVILIZATIONS_PATH = "civilizations/";
    protected static final String FILE_GAME_CIVILIZATIONS_COLORS_PATH = "civilizations_colors/";
    protected static final String FILE_GAME_CIVILIZATIONS_FLAGS_DATA_EXTRA_TAG = "_FD";
    protected static final String FILE_GAME_CIVILIZATIONS_FLAG_H_EXTRA_TAG = "_FLH.png";
    protected static final String FILE_GAME_CIVILIZATIONS_FLAG_EXTRA_TAG = "_FL.png";
    protected static final String FILE_GAME_CIVILIZATIONS_EDITOR_NAME = "_NM";
    protected static final String FILE_GAME_CIVILIZATIONS_WIKIPEDIA_INFO_PATH = "civilizations_informations/";
    protected static final String FILE_GAME_LEADERS_PATH = "leaders/";
    protected static final String FILE_GAME_LEADERS_IMG_PATH = "leadersIMG/";
    protected static final String FILE_GAME_CIVILIZATIONS_EDITOR_PATH = "civilizations_editor/";
    protected static final String FILE_GAME_PALLETS_OF_CIVS_COLORS_PATH = "pallets_of_civs_colors/";
    protected static final String FILE_GAME_FLAGS_PATH = "flags/";
    protected static final String FILE_GAME_FLAGSH_PATH = "flagsH/";
    protected static final String FILE_GAME_SCENARIOS_PATH = "scenarios/";
    protected static final String FILE_GAME_SCENARIOS_PROVINCE = "_PD";
    protected static final String FILE_GAME_SCENARIOS_HRE = "_HRE";
    protected static final String FILE_GAME_SCENARIOS_ARMIES = "_A";
    protected static final String FILE_GAME_SCENARIOS_DIPLOMACY = "_D";
    protected static final String FILE_GAME_SCENARIOS_WASTELAND = "_W";
    protected static final String FILE_GAME_SCENARIOS_CORES = "_C";
    protected static final String FILE_GAME_SCENARIOS_EVENTS = "_E";
    protected static final String FILE_GAME_SCENARIOS_INFO = "_INFO";
    protected static final String FILE_GAME_SCENARIOS_PREVIEW = "preview.png";
    protected static final String FILE_GAME_SCENARIOS_EVENTS_IMAGES = "events/";
    protected static final String FILE_GAME_SAVE_TIMELINE_PATH = "TS/";
    protected static final String FILE_GAME_SAVE_TIMELINE_TURNCHANGES_PATH = "TURN/";
    protected static final String FILE_GAME_SAVE_TIMELINE = "_T";
    protected static final String FILE_GAME_SAVE_TIMELINE_OWNERS = "_O";
    protected static final String FILE_GAME_SAVE_TIMELINE_TURN_CHANGES = "_C";
    protected static final String FILE_GAME_SAVE_TIMELINE_STATS = "_S";
    protected static final String FILE_GAME_ALLIANCE_NAMES_PATH = "alliance_names/";
    protected static final String FILE_GAME_DIPLOMACY_COLORS_PATH = "diplomacy_colors/";
    protected static final String FILE_GAME_DIPLOMACY_COLORS_PACKAGES_PATH = "packages/";
    protected static final String FILE_GAME_LINES_PATH = "lines/";
    protected static final String FILE_GAME_RELIGIONS_PATH = "religions/";
    protected static final String FILE_GAME_TERRAIN_TYPES_PATH = "terrain_types/";
    protected static final String FILE_GAME_SERVICE_RIBBONS_PATH = "service_ribbons/";
    protected static final String FILE_GAME_STATISTICS_CIV_PATH = "saves/stats/civ/";
    protected static final String FILE_SAVES_PATH = "saves/games/";
    protected static final String FILE_MAP_INFORMATIONS = "config";
    protected static final String FILE_MAP_PROVINCE_NAMES = "province_names/";
    protected static final String FILE_MAP_PROVINCE_NAMES_FILE = "names";
    protected static final String FILE_MAP_SUGGESTED_OWNERS_PATH = "suggested_owners/";
    protected static final String FILE_MAP_PRE_DEFINED_BORDERS_PATH = "predefined_borders/";
    protected static final String FILE_MAP_DATA = "data/";
    protected static final String FILE_MAP_PROVINCES = "provinces/";
    protected static final String FILE_MAP_ROUTES = "sea_routes/";
    protected static final String FILE_MAP_WASTELAND_MAPS_PATH = "wasteland_maps/";
    protected static final String FILE_MAP_FORMABLE_CIVS_PATH = "formable_civs/";
    protected static final String FILE_MAP_CITIES_EDITOR = "cities/";
    protected static final String FILE_MAP_TRADE_ZONES_PATH = "trade_zones/";
    protected static final String FILE_MAP_TRADE_ZONES_ZONES_PATH = "zones/";
    protected static final String FILE_MAP_TRADE_ZONES_UPDATES_PATH = "zones_updates/";
    protected static final String FILE_MAP_TRADE_ZONES_ROUTES_PATH = "routes/";
    protected static final String FILE_MAP_ARMY_BOXES = "army_boxes/";
    protected static final String FILE_MAP_SCALES_BG = "scales/";
    protected static final String FILE_MAP_SCALE_PROVINCE_BG = "provinces/";
    protected static final String FILE_MAP_CENTER_ARMY = "center";
    protected static final String FILE_MAP_CITIES = "cities/";
    protected static final String FILE_MAP_CITIES_0_JSON = "cities.json";
    protected static final String FILE_MAP_CITIES_1_JSON = "cities_1.json";
    protected static final String FILE_MAP_CITIES_2_JSON = "cities_2.json";
    protected static final String FILE_MAP_CITIES_3_JSON = "cities_3.json";
    protected static final String FILE_MAP_CITIES_4_JSON = "cities_4.json";
    protected static final String FILE_MAP_WONDERS = "wonders/";
    protected static final String FILE_MAP_WONDERS_IMAGES = "images/";
    protected static final String FILE_MAP_WONDERS_JSON = "wonders.json";
    protected static final String FILE_MAP_MOUNTAINS_JSON = "mountains.json";
    protected static final String FILE_MAP_REGIONS = "regions";
    protected static final String FILE_MAP_ICON = "ico.png";
    protected static final String WWW_WIKI = "https://en.wikipedia.org/wiki/";
    protected static final String WWW_LUKASZJAKOWSKI = "http://lukaszjakowski.pl";
    protected static final String WWW_AOC_FACEBOOK = "https://www.facebook.com/AgeofCivilizationsJakowski/";
    protected static int GAME_WIDTH;
    protected static int GAME_HEIGHT;
    protected static int iNumOfFPS;
    protected static final int MIN_NUM_OF_FPS = 22;
    protected static final Color BACKGROUND_COLOR;
    protected static final Color COLOR_MINIMAP_BORDER;
    protected static PalletOfCivsColors_Data editorPalletOfCivsColors_Data;
    protected static Terrain_GameData3 editorTerrain_Data2;
    protected static float GUI_SCALE;
    protected static float DENSITY;
    protected static boolean XHDPI;
    protected static boolean XXHDPI;
    protected static boolean XXXHDPI;
    protected static boolean XXXXHDPI;
    protected static boolean RENDER;
    protected static boolean RENDER2;
    protected static boolean RENDER3;
    private static RenderUpdate renderUpdate_3;
    protected static int PALETTE_ID;
    protected static int NUM_OF_PROVINCES_IN_VIEW;
    protected static int NUM_OF_SEA_PROVINCES_IN_VIEW;
    protected static int NUM_OF_WASTELAND_PROVINCES_IN_VIEW;
    protected static int NUM_OF_REGIONS_IN_VIEW;
    protected static final int PROVINCE_OWNER_COLOR_INTERVAL = 725;
    protected static final int PROVINCE_VIEW_COLOR_INTERVAL = 250;
    protected static HashMap<String, Long> PROVINCE_BORDER_ANIMATION_TIME;
    protected static SettingsManager settingsManager;
    protected static int PADDING;
    protected static int BUTTON_HEIGHT;
    protected static int BUTTON_WIDTH;
    protected static int PREVIEW_HEIGHT;
    protected static final int RESIZE_PADDING_XY = 6;
    protected static int CIV_COLOR_WIDTH;
    protected static int CIV_NAME_BG_EXTRA_WIDTH;
    protected static int CIV_NAME_BG_EXTRA_HEIGHT;
    protected static int CIV_NAME_BG_EXTRA_WIDTH_ARMY;
    protected static int CIV_NAME_BG_EXTRA_HEIGHT_ARMY;
    protected static int ARMY_BG_EXTRA_WIDTH;
    protected static int ARMY_BG_EXTRA_HEIGHT;
    protected static final Color COLOR_TEXT_PROVINCE_OWNER;
    protected static final Color COLOR_TEXT_PROVINCE_OWNER_HOVER;
    protected static final Color COLOR_TEXT_PROVINCE_OWNER_ACTIVE;
    protected static final Color COLOR_TEXT_RESEARCH;
    protected static final Color COLOR_TEXT_DEVELOPMENT;
    protected static final Color COLOR_TEXT_POPULATION;
    protected static final Color COLOR_TEXT_POPULATION_HOVER;
    protected static final Color COLOR_TEXT_POPULATION_ACTIVE;
    protected static final Color COLOR_TEXT_POPULATION_GROWTHRATE_MIN;
    protected static final Color COLOR_TEXT_POPULATION_GROWTHRATE_MAX;
    protected static final float PROVINCE_ALPHA_HAPPINESS = 0.5f;
    protected static final Color COLOR_TEXT_HAPPINESS_MIN;
    protected static final Color COLOR_TEXT_HAPPINESS_MAX;
    protected static final Color COLOR_TEXT_RECRUITABLE_MIN;
    protected static final Color COLOR_TEXT_RECRUITABLE_MAX;
    protected static final Color COLOR_TEXT_REVOLUTION_MIN;
    protected static final Color COLOR_TEXT_REVOLUTION_MIN_0;
    protected static final Color COLOR_TEXT_REVOLUTION_MAX;
    protected static final Color COLOR_TEXT_PROVINCE_STABILITY_MIN;
    protected static final Color COLOR_TEXT_PROVINCE_STABILITY_MIN_0;
    protected static final Color COLOR_TEXT_PROVINCE_STABILITY_MAX;
    protected static final Color COLOR_DISTANCE_MIN;
    protected static final Color COLOR_DISTANCE_MAX;
    protected static final Color COLOR_TEXT_HAPPINESS_HOVER;
    protected static final Color COLOR_TEXT_HAPPINESS_ACTIVE;
    protected static final Color COLOR_TEXT_CHECKBOX_TRUE;
    protected static final Color COLOR_TEXT_CHECKBOX_FALSE;
    protected static final Color COLOR_TEXT_ECONOMY;
    protected static final Color COLOR_TEXT_ECONOMY_HOVER;
    protected static final Color COLOR_TEXT_ECONOMY_ACTIVE;
    protected static final Color COLOR_TEXT_TECHNOLOGY;
    protected static final Color COLOR_TEXT_CIV_INFO;
    protected static final Color COLOR_TEXT_CIV_INFO_HOVER;
    protected static final Color COLOR_TEXT_CIV_INFO_ACTIVE;
    protected static final Color COLOR_TEXT_CIV_INFO_TITLE;
    protected static final Color COLOR_TEXT_TOP_VIEWS;
    protected static final Color COLOR_TEXT_TOP_VIEWS_HOVER;
    protected static final Color COLOR_TEXT_TOP_VIEWS_ACTIVE;
    protected static final Color COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE;
    protected static final Color COLOR_COLOR_PICKER_RGB_BG;
    protected static final Color COLOR_LOADING_SPLIT_ACTIVE;
    protected static final Color COLOR_LOADING_SPLIT;
    protected static final Color COLOR_NEW_GAME_EDGE_LINE;
    protected static final Color COLOR_FLAG_FRAME;
    protected static final Color COLOR_TEXT_CIV_NAME;
    protected static final Color COLOR_TEXT_CIV_NAME_HOVERED;
    protected static final Color COLOR_TEXT_CIV_NAME_ACTIVE;
    protected static final Color COLOR_TEXT_RANK;
    protected static final Color COLOR_TEXT_RANK_HOVER;
    protected static final Color COLOR_TEXT_RANK_ACTIVE;
    protected static final Color COLOR_SLIDER_LEFT_BG;
    protected static final Color COLOR_SLIDER_RIGHT_BG;
    protected static final Color COLOR_SLIDER_LEFT_BG2;
    protected static final Color COLOR_SLIDER_LEFT_BG3;
    protected static final Color COLOR_SLIDER_LEFT_INSTANTLY;
    protected static final Color COLOR_CREATE_NEW_GAME_BOX_PLAYERS;
    protected static final Color COLOR_GRADIENT_DARK_BLUE;
    protected static final Color COLOR_GRADIENT_LIGHTER_DARK_BLUE;
    protected static final Color COLOR_GRADIENT_DIPLOMACY;
    protected static final Color COLOR_TEXT_MODIFIER_NEGATIVE;
    protected static final Color COLOR_TEXT_MODIFIER_NEGATIVE2;
    protected static final Color COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
    protected static final Color COLOR_TEXT_MODIFIER_NEGATIVE_ACTTIVE;
    protected static final Color COLOR_TEXT_MODIFIER_NEUTRAL;
    protected static final Color COLOR_TEXT_MODIFIER_NEUTRAL2;
    protected static final Color COLOR_TEXT_MODIFIER_POSITIVE;
    protected static final Color COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
    protected static final Color COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
    protected static final Color COLOR_TEXT_FREE_MOVE;
    protected static final Color COLOR_TEXT_FREE_MOVE_ACTIVE;
    protected static final Color COLOR_TEXT_FREE_MOVE_HOVER;
    protected static final Color COLOR_TEXT_PROVINCE_VALUE;
    protected static final Color COLOR_TEXT_PROVINCE_VALUE_HOVER;
    protected static final Color COLOR_TEXT_PROVINCE_VALUE_ACTIVE;
    protected static final Color COLOR_TEXT_GREEN;
    protected static final float GRAPH_DESC_TEXT_SCALE = 0.7f;
    protected static final Color COLOR_TEXT_CNG_TOP_SCENARIO_NAME;
    protected static final Color COLOR_TEXT_CNG_TOP_SCENARIO_NAME_HOVER;
    protected static final Color COLOR_TEXT_CNG_TOP_SCENARIO_INFO;
    protected static final Color COLOR_TEXT_OPTIONS_NS;
    protected static final Color COLOR_TEXT_OPTIONS_NS_HOVER;
    protected static final Color COLOR_TEXT_OPTIONS_NS_ACTIVE;
    protected static final Color COLOR_TEXT_OPTIONS_LEFT_NS;
    protected static final Color COLOR_TEXT_OPTIONS_LEFT_NS_HOVER;
    protected static final Color COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE;
    protected static Graph_CircleDraw graphCircleDraw;
    protected static final Color COLOR_STARTINGMONEY_MIN;
    protected static final Color COLOR_STARTINGMONEY_0;
    protected static final Color COLOR_STARTINGMONEY_MAX;
    protected static final Color COLOR_BUTTON_MENU_HOVER_BG;
    protected static final Color COLOR_BUTTON_MENU_ACTIVE_BG;
    protected static final Color COLOR_BUTTON_MENU_TEXT;
    protected static final Color COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE;
    protected static final Color COLOR_BUTTON_MENU_TEXT_HOVERED;
    protected static final Color COLOR_BUTTON_MENU_TEXT_ACTIVE;
    protected static final Color COLOR_BUTTON_GAME_TEXT;
    protected static final Color COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE;
    protected static final Color COLOR_BUTTON_GAME_TEXT_ACTIVE;
    protected static final Color COLOR_BUTTON_GAME_TEXT_HOVERED;
    protected static final Color COLOR_BUTTON_GAME_TEXT_IMPORTANT;
    protected static final Color COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER;
    protected static final Color COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE;
    protected static final Color COLOR_TEXT_NUM_OF_PROVINCES;
    protected static final Color COLOR_TEXT_GOLDEN_AGE;
    protected static final Color COLOR_GRADIENT_TITLE_BLUE;
    protected static final Color COLOR_MESSAGE_TITLE;
    protected static final Color COLOR_GRADIENT_TITLE_BLUE_LIGHT_ALLIANCE;
    protected static boolean reverseDirectionX;
    protected static boolean reverseDirectionY;
    protected static int DIFFICULTY;
    protected static int FOG_OF_WAR;
    protected static boolean FILL_THE_MAP;
    protected static boolean RANDOM_PLACMENT;
    protected static boolean RANDOM_FILL;
    protected static boolean SANDBOX_MODE;
    protected static boolean SPECTATOR_MODE;
    protected static boolean TOTAL_WAR_MODE;
    protected static boolean NO_LIBERITY;
    protected static final int DEFAULT_ARMY_NOT_SET_UPED = -1;
    protected static final int DEFAULT_ARMY = 750;
    protected static final int DEFAULT_ARMY_MAX = 25000;
    protected static final int DEFAULT_POPULATION = 65000;
    protected static final int DEFAULT_POPULATION_MAX = 200000;
    protected static final int DEFAULT_ECONOMY = 32000;
    protected static final int DEFAULT_ECONOMY_MAX = 100000;
    protected static final int DEFAULT_MONEY = 4500;
    protected static final int DEFAULT_MONEY_MIN = -10000;
    protected static final int DEFAULT_MONEY_MAX = 75000;
    protected static final int DEFAULT_MONEY_MIN2 = -100000;
    protected static final int DEFAULT_MONEY_MAX2 = 100000;
    protected static final int DEFAULT_MONEY_NOT_SET_UPED = -999999;
    protected static final Color RANDOM_CIVILIZATION_COLOR;
    protected static final String CIVILIZATION_FLAG_NOT_FOUND = "ran.png";
    protected static final int MIN_POPULATION_IN_A_PROVINCE = 92;
    protected static final int MIN_ECONOMY_IN_A_PROVINCE = 19;
    protected static final float DEFAULT_GOODS_LEVEL = 0.2f;
    protected static final float DEFAULT_RESEARACH_LEVEL = 0.0f;
    protected static final float DEFAULT_INVESTMENTS_LEVEL = 0.15f;
    protected static final int MAX_DIPLOMACY_POINTS = 85;
    protected static int PLAYER_TURNID;
    protected static boolean regroupArmyMode;
    protected static boolean chooseProvinceMode;
    protected static int chosenProvinceID;
    protected static boolean migrateMode;
    protected static boolean chooseProvinceMode_BEFORE;
    protected static int activeProvince_BEFORE;
    protected static int ACTIVE_PROVINCE_INFO;
    protected static int activeCivilizationArmyID;
    protected static boolean VIEW_SHOW_VALUES;
    protected static boolean SHOW_ALL_MOVES;
    protected static boolean SHOW_ONLY_COMBAT_MOVES;
    protected static final int NUM_OF_GAMES_WON_TON_UNLOCK_SANDBOX_MODE = 3;
    protected static final int COST_OF_RECRUIT_ARMY_MONEY = 5;
    protected static final int COST_OF_FORM_CIVILIZATION_GOLD = 1000;
    protected static final int COST_OF_FORM_CIVILIZATION_DIPLOMACY_POINTS = 24;
    protected static final String RANDOM_CIV_TAG = "ran";
    protected static String RANDOM_CIVILIZATION;
    protected static TopBox topBox;
    protected static float fTerrainMode_LinePercentage;
    protected static long lTerrainMode_LineTime;
    protected static String sLoading;
    protected static int iLoadingWidth;
    protected static String sVERSION;
    protected static String sAUTHOR;
    protected static String sTOTAL;
    protected static String sTOTAL_WORLDS_POPULATION;
    protected static Random oR;
    protected static String sLoadingText;
    protected static int iLoadingTextWidth;
    protected static long loadingTime;
    protected static float LOADING_TEXT_FONT_SCALE;
    protected static final int LOADING_CHANGE_TEXT_TIME = 2500;
    protected static float PRESENTS_GAMES_SCALE;
    protected static float PRESENTS_GAMES_SCALE2;
    protected static long PRESENTS_TIME;
    protected static final int PRESENTS_TIME_INVIEW = 3500;
    private static int activeCivInfo;
    private static Image activeCivFlag;
    protected static Image activeCivLeader;
    protected static int CIV_INFO_MENU_WIDTH;
    protected static Province_Cores_GameData province_Cores_GameData;
    protected static FormableCivs_GameData formableCivs_GameData;
    protected static Leader_GameData leader_GameData;
    protected static Line_GameData editorLine_GameData;
    protected static final float ALPHA_PROVINCE_REGIONS = 0.45f;
    protected static final float ALPHA_PROVINCE_CONTINENTS = 0.7f;
    protected static final float ALPHA_PROVINCE_TRADEZONES = 0.65f;
    protected static Region_GameData editor_Region_GameData;
    protected static Continent_GameData editor_Continent_GameData;
    protected static String EDITOR_ACTIVE_GAMEDATA_TAG;
    protected static String GO_TO_LINK;
    protected static Package_ContinentsData editor_Package_ContinentsData;
    protected static Package_RegionsData editor_Package_RegionsData;
    protected static String CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG;
    protected static final Color COLOR_BUTTON_EXTRA_DESCRIPTION;
    protected static final float PROVINCE_ALPHA_TERRAIN = 0.55f;
    protected static TerrainTypesManager terrainTypesManager;
    protected static final float PROVINCE_ALPHA_GROWTH_RATE = 0.75f;
    protected static final float PROVINCE_ALPHA_GROWTH_RATE_INGAME = 0.6f;
    protected static Color[] COLOR_GROWTH_RATE;
    protected static final float PROVINCE_ALPHA_DISEASES = 0.725f;
    protected static final float PROVINCE_ALPHA_ARMY = 0.575f;
    protected static final Color COLOR_PROVINCE_ARMY_MIN;
    protected static final Color COLOR_PROVINCE_ARMY_MAX;
    protected static final float PROVINCE_ALPHA_PROVINCE_VALUE = 0.75f;
    protected static int MAX_PROVINCE_VALUE;
    protected static final float PROVINCE_ALPHA_POPULATION = 0.6f;
    protected static Color[] COLOR_POPULATION;
    protected static Color[] COLOR_ECONOMY;
    protected static float PROVINCE_ALPHA_TECHNOLOGY_LEVEL;
    protected static Color[] COLOR_TECHNOLOGY_LEVEL;
    protected static String sACTIVE_DIPLOMACY_COLORS_TAG;
    protected static DiplomacyColors_GameData2 diplomacyColors_GameData;
    protected static float ALPHA_DIPLOMACY;
    protected static final int RELATION_AT_WAR = -100;
    protected static final int RELATION_WHITE_PEACE_AFTER = 0;
    protected static final Color COLOR_SLIDER_BORDER;
    protected static final Color COLOR_PORT_m1;
    protected static final Color COLOR_PORT_0;
    protected static final Color COLOR_PORT_1;
    protected static final Color COLOR_FORT_1;
    protected static final Color COLOR_FORT_2;
    protected static final Color COLOR_WATCH_TOWER;
    protected static final Color COLOR_BUILT;
    protected static final Color COLOR_FORTIFICATIONS_0;
    protected static final Color COLOR_FORTIFICATIONS_1;
    protected static final Color COLOR_FORTIFICATIONS_1_MOUNTAINS;
    protected static int PROVINCE_BORDER_THICKNESS;
    protected static int PROVINCE_BORDER_DASHED_THICKNESS;
    protected static final Color COLOR_PROVINCE_BORDER_CIV_REGION;
    protected static final float MAX_SCALE_DASHED = 4.0f;
    protected static Color COLOR_PROVINCE_DASHED;
    protected static Color COLOR_PROVINCE_STRAIGHT;
    protected static Color COLOR_PROVINCE_SEABYSEA;
    protected static Color COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER;
    protected static float fMOVE_MENU_PERCENTAGE;
    protected static long lMOVE_MENU_TIME;
    protected static Menu backToMenu;
    protected static Menu goToMenu;
    protected static Menu goToMenu2;
    protected static String CREATE_SCENARIO_GAME_DATA_TAG;
    protected static boolean CREATE_SCENARIO_IS_PART_OF_CAMPAIGN;
    protected static List<Integer> lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS;
    protected static String CREATE_SCENARIO_NAME;
    protected static String CREATE_SCENARIO_AUTHOR;
    protected static String CREATE_SCENARIO_WIKI;
    protected static int CREATE_SCENARIO_AGE;
    protected static int iCreateScenario_ActiveProvinceID;
    protected static int iCreateScenario_AssignProvinces_Civ;
    protected static List<List<Scenario_GameData_Technology>> lCreateScenario_TechnologyBContinents;
    protected static boolean RELOAD_SCENARIO;
    protected static List<Undo_AssignProvinceCiv> lCreateScenario_UndoAssignProvincesCivID;
    protected static String chosen_AlphabetCharachter;
    protected static String sSearch;
    protected static List<Integer> lCreateScenario_UndoWastelandProvinces;
    protected static boolean bSetWasteland_AvailableProvinces;
    protected static int iNumOfAvailableProvinces;
    protected static int iNumOfAvailableProvincesWidth;
    protected static int iNumOfWastelandProvinces;
    protected static int iNumOfWastelandProvincesWidth;
    protected static boolean MANAGE_DIPLOMACY_DRAW_HELP_LINE;
    protected static int MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID;
    protected static int MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID;
    protected static int MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2;
    protected static int MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1;
    protected static int MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2;
    protected static String sAtWar;
    protected static final int DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_PACT = 40;
    protected static final int DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_TRUCE = 50;
    protected static final int DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_DEFENSIVE_PACT = 40;
    protected static final int DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_GUARANTEE = 100;
    protected static final int DIPLOMACY_MAX_NUMBER_OF_TURNS_FOR_MILITARY_ACCESS = 40;
    protected static MenuManager menuManager;
    protected static UnionsManager unionsManager;
    protected static Map map;
    protected static LanguageManager langManager;
    protected static SoundsManager soundsManager;
    protected static EventsManager eventsManager;
    protected static Game game;
    protected static Game_Ages gameAges;
    protected static PlagueManager plagueManager;
    protected static Game_Action gameAction;
    protected static Game_NewGame gameNewGame;
    protected static Game_NextTurnUpdate game_NextTurnUpdate;
    protected static ViewsManager viewsManager;
    protected static HistoryManager historyManager;
    protected static LinesManager linesManager;
    protected static Toast toast;
    protected static Start_The_Game_Data startTheGameData;
    protected static Pallet_Manager palletManager;
    protected static Ideologies_Manager ideologiesManager;
    protected static AI oAI;
    protected static Report_Data reportData;
    protected static FlagManager flagManager;
    protected static RandomGame_Manager randomGameManager;
    protected static HolyRomanEmpire_Manager holyRomanEmpire_Manager;
    protected static UnionFlagsToGenerate_Manager unionFlagsToGenerate_Manager;
    protected static TimelapseManager timelapseManager;
    protected static TutorialManager tutorialManager;
    protected static PeaceTreaty_Data peaceTreatyData;
    protected static CreateVassal_Data createVassal_Data;
    protected static TradeRequest_GameData tradeRequest;
    protected static Ultimatum_GameData ultimatum;
    protected static boolean brushTool;
    protected static boolean selectMode;
    protected static int slidePosX;
    protected static int slidePosY;
    protected static Color COLOR_CITY_NAME;
    protected static GlyphLayout glyphLayout;
    protected static BitmapFont fontMain;
    protected static BitmapFont fontArmy;
    protected static BitmapFont fontBorder;
    protected static boolean loadedRobotoFont;
    protected static int ARMY_HEIGHT;
    protected static int TEXT_HEIGHT;
    protected static int iProvinceNameWidth;
    protected static final Color COLOR_ARMY_BG;
    protected static final Color COLOR_ARMY_CAPITAL_BG;
    protected static final Color COLOR_ARMY_BG_ACTIVE;
    protected static final Color COLOR_ARMY_BG_SEA;
    protected static final Color COLOR_ARMY_BG_ALLIANCE;
    protected static final Color COLOR_ARMY_TEXT_ALLIANCE;
    protected static final Color COLOR_ARMY_BG_VASSAL;
    protected static final Color COLOR_ARMY_BG_MOVEUNITS;
    protected static final Color COLOR_ARMY_TEXT;
    protected static final Color COLOR_ARMY_TEXT_ACTIVE;
    protected static final Color COLOR_ARMY_TEXT_CAPITAL_ACTIVE;
    protected static final Color COLOR_ARMY_TEXT_SEA;
    protected static final Color COLOR_ARMY_TEXT_SEA_ACTIVE;
    protected static final float TEXT_SCALE_TOP_VIEWS = 0.6f;
    protected static final Color COLOR_INGAME_GOLD;
    protected static final Color COLOR_INGAME_GOLD_HOVER;
    protected static final Color COLOR_INGAME_GOLD_ACTIVE;
    protected static final Color COLOR_INGAME_MOVEMENT;
    protected static final Color COLOR_INGAME_MOVEMENT_HOVER;
    protected static final Color COLOR_INGAME_MOVEMENT_ACTIVE;
    protected static final Color COLOR_INGAME_MOVEMENT_ZERO;
    protected static final Color COLOR_INGAME_MOVEMENT_ZERO_HOVER;
    protected static final Color COLOR_INGAME_MOVEMENT_ZERO_ACTIVE;
    protected static final Color COLOR_INGAME_DIPLOMACY_POINTS;
    protected static final Color COLOR_INGAME_DIPLOMACY_POINTS_HOVER;
    protected static final Color COLOR_INGAME_DIPLOMACY_POINTS_ACTIVE;
    protected static final Color COLOR_BG_GAME_MENU_SHADOW;
    protected static final int REBELS_FLAGS_SIZE = 6;
    protected static String keyboardMessage;
    protected static Keyboard_Action keyboardSave;
    protected static Keyboard_Action keyboardDelete;
    protected static Keyboard_Action_Write keyboardWrite;
    protected static Menu_FlagPixel_Color FlagPixelColor;
    protected static int CIV_FLAG_WIDTH;
    protected static int CIV_FLAG_HEIGHT;
    protected static final int CIV_FLAG_WIDTH_FINAL = 27;
    protected static final int CIV_FLAG_HEIGHT_FINAL = 18;
    protected static boolean FLIP_Y_CIV_FLAG;
    protected static byte FLIP_Y_CIV_FLAG_COUNTER;
    protected static final byte FLIP_Y_CIV_FLAG_COUNTER_TRIC = 3;
    protected static int flagR;
    protected static int flagG;
    protected static int flagB;
    protected static FlagEditorMode flagEditorMode;
    protected static final Color COLOR_INFO_BOX_GRADIENT;
    protected static Dialog dialogType;
    protected static int iSelectCivilizationPlayerID;
    protected static Alliances_Names_GameData editorAlliancesNames_GameData;
    protected static int EDIT_ALLIANCE_NAMES_BUNDLE_ID;
    protected static String CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG;
    protected static List<String> lRandomAlliancesNamesPackagesTags;
    protected static Civilization_GameData3 editorCivilization_GameData;
    protected static Achievement_Data achievement_Data;
    protected static ServiceRibbon_Manager serviceRibbon_Manager;
    protected static ServiceRibbon_GameData editorServiceRibbon_GameData;
    protected static List<Color> editorServiceRibbon_Colors;
    protected static int SERVICE_RIBBON_WIDTH;
    protected static int SERVICE_RIBBON_HEIGHT;
    protected static City editorCity;
    private static ByteArrayInputStream b;
    private static ObjectInputStream o;
    
    protected static String getLukaszJakowski() {
        if (CFG.loadedRobotoFont) {
            return "\u0141ukasz Jakowski";
        }
        return "Lukasz Jakowski";
    }
    
    protected static String getLukaszJakowskiGames() {
        if (CFG.loadedRobotoFont) {
            return "\u0141ukasz Jakowski Games";
        }
        return "Lukasz Jakowski Games";
    }
    
    protected static final boolean isAndroid() {
        return Gdx.app.getType() == Application.ApplicationType.Android;
    }
    
    protected static final boolean isDesktop() {
        return Gdx.app.getType() == Application.ApplicationType.Desktop;
    }
    
    protected static final boolean readLocalFiles() {
        switch (Gdx.app.getType()) {
            case Android: {
                return true;
            }
            case Desktop: {
                return false;
            }
            default: {
                return false;
            }
        }
    }
    
    protected static final void wikiInormationsLink(final String sCivTag) {
        try {
            try {
                final FileHandle readFile = Gdx.files.internal("game/civilizations_informations/" + sCivTag);
                final String sLine = readFile.readString();
                Gdx.net.openURI("https://en.wikipedia.org/wiki/" + sLine);
            }
            catch (GdxRuntimeException e) {
                final FileHandle readFile2 = Gdx.files.internal("game/civilizations_informations/" + CFG.ideologiesManager.getRealTag(sCivTag));
                final String sLine2 = readFile2.readString();
                Gdx.net.openURI("https://en.wikipedia.org/wiki/" + sLine2);
            }
        }
        catch (GdxRuntimeException ex) {
            CFG.toast.setInView(CFG.langManager.get("NoData"));
        }
    }
    
    protected static final String getWikiInormationsLink(final String sCivTag) {
        try {
            try {
                final FileHandle readFile = Gdx.files.internal("game/civilizations_informations/" + sCivTag);
                final String sLine = readFile.readString();
                return "https://en.wikipedia.org/wiki/" + sLine;
            }
            catch (GdxRuntimeException e) {
                final FileHandle readFile2 = Gdx.files.internal("game/civilizations_informations/" + CFG.ideologiesManager.getRealTag(sCivTag));
                final String sLine2 = readFile2.readString();
                return "https://en.wikipedia.org/wiki/" + sLine2;
            }
        }
        catch (GdxRuntimeException ex) {
            return "/";
        }
    }
    
    protected static final String getWikiInormationsLink_Clear(final String sCivTag) {
        try {
            try {
                final FileHandle readFile = Gdx.files.internal("game/civilizations_informations/" + sCivTag);
                final String sLine = readFile.readString();
                return sLine;
            }
            catch (GdxRuntimeException e) {
                final FileHandle readFile2 = Gdx.files.internal("game/civilizations_informations/" + CFG.ideologiesManager.getRealTag(sCivTag));
                final String sLine2 = readFile2.readString();
                return sLine2;
            }
        }
        catch (GdxRuntimeException ex) {
            return CFG.langManager.get("NoData");
        }
    }
    
    protected static final List<String> getFileNames(final String nPath) {
        Gdx.app.log("AoC2", "getFileNames: " + nPath);
        final List<String> filesNames = new ArrayList<String>();
        FileHandle dirHandle;
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            dirHandle = Gdx.files.internal(nPath);
        }
        else {
            dirHandle = Gdx.files.internal(nPath);
        }
        for (final FileHandle entry : dirHandle.list()) {
            filesNames.add(entry.name());
        }
        return filesNames;
    }
    
    protected static final int getFileNames_Length(final String nPath) {
        FileHandle dirHandle;
        if (Gdx.app.getType() == Application.ApplicationType.Android) {
            dirHandle = Gdx.files.internal(nPath);
        }
        else {
            dirHandle = Gdx.files.internal(nPath);
        }
        Gdx.app.log("AoC", "dirHandle.list()" + dirHandle.list().length);
        return dirHandle.list().length;
    }
    
    protected static final String getRescouresPath() {
        if (CFG.XXXXHDPI) {
            return "XXXXH/";
        }
        if (CFG.XXXHDPI) {
            return "XXXH/";
        }
        if (CFG.XXHDPI) {
            return "XXH/";
        }
        if (CFG.XHDPI) {
            return "XH/";
        }
        return "H/";
    }
    
    protected static final int getUIScale() {
        if (CFG.XXXXHDPI) {
            return 4;
        }
        if (CFG.XXXHDPI) {
            return 3;
        }
        if (CFG.XXHDPI) {
            return 2;
        }
        if (CFG.XHDPI) {
            return 1;
        }
        return 0;
    }
    
    protected static Point_XY getRandomPointToCenterTheMap() {
        final Random oR = new Random();
        return new Point_XY(oR.nextInt(CFG.map.getMapBG().getWidth() / CFG.map.getMapBG().getMapScale()), oR.nextInt(CFG.map.getMapBG().getHeight() / CFG.map.getMapBG().getMapScale()));
    }
    
    protected static Color getRandomColor() {
        return new Color(CFG.oR.nextInt(256) / 255.0f, CFG.oR.nextInt(256) / 255.0f, CFG.oR.nextInt(256) / 255.0f, 1.0f);
    }
    
    protected static Color_GameData getRandomColorGameData() {
        return new Color_GameData(CFG.oR.nextInt(256) / 255.0f, CFG.oR.nextInt(256) / 255.0f, CFG.oR.nextInt(256) / 255.0f);
    }
    
    protected static final void updateRender(final boolean enable) {
        if (enable) {
            CFG.renderUpdate_3 = new RenderUpdate() {
                @Override
                public void update(final boolean nRENDER) {
                    CFG.RENDER3 = nRENDER;
                    CFG.RENDER2 = nRENDER;
                    CFG.RENDER = nRENDER;
                }
            };
            setRender_3(true);
        }
        else {
            CFG.renderUpdate_3 = new RenderUpdate() {
                @Override
                public void update(final boolean nRENDER) {
                    CFG.RENDER = (CFG.RENDER2 = (CFG.RENDER3 = false));
                }
            };
        }
    }
    
    protected static final void setRender_3(final boolean nRENDER) {
        CFG.renderUpdate_3.update(nRENDER);
    }
    
    protected static boolean getMetProvince(final int nProvinceID) {
        try {
            return CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(nProvinceID);
        }
        catch (NullPointerException ex) {
            return true;
        }
    }
    
    protected static boolean getMetCiv(final int nCivID) {
        try {
            return CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(nCivID);
        }
        catch (NullPointerException ex) {
            return true;
        }
    }
    
    protected static boolean getMetCiv_AllPlayers(final int nCivID) {
        for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
            if (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0 && CFG.game.getPlayer(i).getMetCivilization(nCivID)) {
                return true;
            }
        }
        return false;
    }
    
    protected static long getPROVINCE_BORDER_ANIMATION_TIME(final String nKey) {
        try {
            return CFG.PROVINCE_BORDER_ANIMATION_TIME.get(nKey);
        }
        catch (NullPointerException ex) {
            return 0L;
        }
    }
    
    protected static final void saveSettings_ActiveMap() {
        final OutputStream os = null;
        try {
            final FileHandle file = Gdx.files.local("settings_map");
            final SaveActiveMap_GameData tempLA = new SaveActiveMap_GameData();
            tempLA.iActiveMapID = CFG.map.getActiveMapID();
            tempLA.iActiveMapScale = CFG.map.getMapScale(CFG.map.getActiveMapID());
            file.writeBytes(serialize(tempLA), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex2) {
                    if (CFG.LOGS) {
                        exceptionStack(ex2);
                    }
                }
            }
        }
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {
                    if (CFG.LOGS) {
                        exceptionStack(ex3);
                    }
                }
            }
        }
    }
    
    protected static final void saveSettings_LoadingStatus() {
        final OutputStream os = null;
        try {
            final FileHandle file = Gdx.files.local("status");
            final SaveActiveMap_Status_GameData tempLStatus = new SaveActiveMap_Status_GameData();
            file.writeBytes(serialize(tempLStatus), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex2) {
                    if (CFG.LOGS) {
                        exceptionStack(ex2);
                    }
                }
            }
        }
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {
                    if (CFG.LOGS) {
                        exceptionStack(ex3);
                    }
                }
            }
        }
    }
    
    protected static final void saveSettings() {
        final OutputStream os = null;
        try {
            final FileHandle file = Gdx.files.local("settings");
            file.writeBytes(serialize(CFG.settingsManager), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex2) {
                    if (CFG.LOGS) {
                        exceptionStack(ex2);
                    }
                }
            }
        }
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {
                    if (CFG.LOGS) {
                        exceptionStack(ex3);
                    }
                }
            }
        }
    }
    
    protected static final void loadSettings() {
        try {
            final FileHandle fileCiv = Gdx.files.local("settings");
            CFG.settingsManager = (SettingsManager)deserialize(fileCiv.readBytes());
        }
        catch (GdxRuntimeException e) {
            try {
                final FileHandle fileCiv2 = Gdx.files.internal("settings");
                CFG.settingsManager = (SettingsManager)deserialize(fileCiv2.readBytes());
            }
            catch (GdxRuntimeException ex3) {}
            catch (IOException ex4) {}
            catch (ClassNotFoundException ex5) {}
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (ClassNotFoundException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
    }
    
    protected static Color getColor_CivInfo_Text(final boolean isActive, final boolean isHovered) {
        return isActive ? CFG.COLOR_TEXT_CIV_INFO_ACTIVE : (isHovered ? CFG.COLOR_TEXT_CIV_INFO_HOVER : CFG.COLOR_TEXT_CIV_INFO);
    }
    
    protected static Color getColor_CivInfo_InGame_Text(final boolean isActive, final boolean isHovered) {
        return isActive ? CFG.COLOR_TEXT_CIV_INFO_ACTIVE : (isHovered ? CFG.COLOR_TEXT_CIV_INFO_HOVER : CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
    }
    
    protected static final String getDifficultyName(final int i) {
        switch (i) {
            case 0: {
                return CFG.langManager.get("Beginner");
            }
            case 1: {
                return CFG.langManager.get("Normal");
            }
            case 2: {
                return CFG.langManager.get("Hard");
            }
            case 4: {
                return CFG.langManager.get("Legendary");
            }
            default: {
                return CFG.langManager.get("Extreme");
            }
        }
    }
    
    protected static final String getFogOfWarName(final int i) {
        switch (i) {
            case 0: {
                return CFG.langManager.get("Off");
            }
            case 2: {
                return CFG.langManager.get("Discovery");
            }
            default: {
                return CFG.langManager.get("Classic");
            }
        }
    }
    
    protected static final int getCostOfRecruitArmyMoney(final int nProvinceID) {
        return 5 - ((CFG.game.getProvince(nProvinceID).getLevelOfArmoury() > 0) ? 1 : 0);
    }
    
    protected static final int getCostOfRecruitArmyMoney_Instantly(final int nProvinceID) {
        return 10 - ((CFG.game.getProvince(nProvinceID).getLevelOfArmoury() > 0) ? 1 : 0);
    }
    
    protected static final void drawVersion_LEFT_BOT(final SpriteBatch oSB, final int iTranslateX) {
        CFG.fontMain.getData().setScale(0.7f);
        drawText(oSB, CFG.sVERSION + ": " + "1.01415_ELA", CFG.PADDING + iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7f), new Color(1.0f, 1.0f, 1.0f, 0.25f));
        CFG.fontMain.getData().setScale(1.0f);
        drawText(oSB, langManager.get("Version") + ": 1.0", PADDING + iTranslateX, -35 + PADDING + ((int)((float)TEXT_HEIGHT * 0.7f) * 4 + PADDING * 3), new Color(1.0f, 1.0f, 1.0f, 0.25f));
    }
    
    protected static final void drawJakowskiGames_RIGHT_BOT(final SpriteBatch oSB, final int iTranslateX) {
        CFG.fontMain.getData().setScale(0.75f);
        drawText(oSB, getLukaszJakowskiGames(), CFG.GAME_WIDTH - CFG.PADDING - (int)(CFG.iJakowskiGamesWidth * 0.75f) + iTranslateX, CFG.GAME_HEIGHT - (int)(CFG.TEXT_HEIGHT * 0.75f) - CFG.PADDING, new Color(1.0f, 1.0f, 1.0f, 0.25f));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected static final void drawJakowskiGames_RIGHT_BOT(final SpriteBatch oSB, final int iTranslateX, float nPerc) {
        nPerc = 0.75f + 0.1f * (1.0f - Math.min(nPerc * 2.0f, 1.0f));
        CFG.fontMain.getData().setScale(nPerc);
        drawText(oSB, getLukaszJakowskiGames(), CFG.GAME_WIDTH - CFG.PADDING - (int)(CFG.iJakowskiGamesWidth * nPerc) + iTranslateX, CFG.GAME_HEIGHT - (int)(CFG.TEXT_HEIGHT * nPerc) - CFG.PADDING, new Color(1.0f, 1.0f, 1.0f, 0.25f));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected static final float getLoadingPadding() {
        return (isAndroid() && !CFG.LANDSCAPE) ? 0.1f : 0.2f;
    }
    
    protected static final void drawLoading(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final float nProgress) {
        if (System.currentTimeMillis() - 2500L > CFG.loadingTime) {
            try {
                CFG.sLoadingText = CFG.langManager.getLoading("L" + CFG.oR.nextInt(CFG.langManager.iLoading_NumOfTexts)) + "..";
                CFG.loadingTime = System.currentTimeMillis();
                CFG.glyphLayout.setText(CFG.fontMain, CFG.sLoadingText);
                CFG.iLoadingTextWidth = (int)(CFG.glyphLayout.width * CFG.LOADING_TEXT_FONT_SCALE);
            }
            catch (IllegalArgumentException ex) {
                if (CFG.LOGS) {
                    exceptionStack(ex);
                }
            }
        }
        if (CFG.PRESENTS_TIME == 0L) {
            CFG.PRESENTS_TIME = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() < CFG.PRESENTS_TIME + 3500L) {
            oSB.setColor(Color.BLACK);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, 0, -ImageManager.getImage(Images.pix255_255_255).getHeight(), CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
            oSB.setColor(Color.WHITE);
            CFG.fontMain.getData().setScale(CFG.PRESENTS_GAMES_SCALE);
            drawText(oSB, getLukaszJakowskiGames(), CFG.GAME_WIDTH / 2 - (int)(CFG.iJakowskiGamesWidth * CFG.PRESENTS_GAMES_SCALE / 2.0f), CFG.GAME_HEIGHT / 2 - (int)(CFG.TEXT_HEIGHT * CFG.PRESENTS_GAMES_SCALE) - CFG.PADDING, CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.fontMain.getData().setScale(CFG.PRESENTS_GAMES_SCALE2);
            drawText(oSB, "presents", CFG.GAME_WIDTH / 2 - (int)(CFG.iJakowskiGames_PresentsWidth * CFG.PRESENTS_GAMES_SCALE2 / 2.0f), CFG.GAME_HEIGHT / 2 + CFG.PADDING, CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.fontMain.getData().setScale(1.0f);
            oSB.setColor(Color.WHITE);
        }
        if (System.currentTimeMillis() < CFG.PRESENTS_TIME + 437L) {
            return;
        }
        oSB.setColor(new Color(0.019607844f, 0.02745098f, 0.03529412f, 0.75f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), (int)(nWidth * nProgress), nHeight);
        oSB.setColor(new Color(0.043137256f, 0.05882353f, 0.07450981f, 0.65f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + (int)(nWidth * nProgress), nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth - (int)(nWidth * nProgress), nHeight);
        oSB.setColor(CFG.COLOR_LOADING_SPLIT);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + (int)(nWidth * nProgress), nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), 1, nHeight);
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.loading_rect_edge).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.loading_rect_edge).getHeight(), nWidth - ImageManager.getImage(Images.loading_rect_edge).getWidth(), nHeight - ImageManager.getImage(Images.loading_rect_edge).getHeight());
        ImageManager.getImage(Images.loading_rect_edge).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.loading_rect_edge).getWidth(), nPosY - ImageManager.getImage(Images.loading_rect_edge).getHeight(), ImageManager.getImage(Images.loading_rect_edge).getWidth(), nHeight - ImageManager.getImage(Images.loading_rect_edge).getHeight(), true);
        ImageManager.getImage(Images.loading_rect_edge).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.loading_rect_edge).getHeight() * 2, nWidth - ImageManager.getImage(Images.loading_rect_edge).getWidth(), ImageManager.getImage(Images.loading_rect_edge).getHeight(), false, true);
        ImageManager.getImage(Images.loading_rect_edge).draw(oSB, nPosX + nWidth - ImageManager.getImage(Images.loading_rect_edge).getWidth(), nPosY + nHeight - ImageManager.getImage(Images.loading_rect_edge).getHeight(), true, true);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.45f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth, 1);
        CFG.fontMain.getData().setScale(CFG.LOADING_TEXT_FONT_SCALE);
        drawTextWithShadow(oSB, CFG.sLoadingText, nPosX + nWidth / 2 - CFG.iLoadingTextWidth / 2, nPosY + (nHeight - (int)(CFG.TEXT_HEIGHT * CFG.LOADING_TEXT_FONT_SCALE)) / 2, new Color(0.7019608f, 0.5568628f, 0.23921569f, 1.0f));
        CFG.fontMain.getData().setScale(0.8f);
        drawTextWithShadow(oSB, CFG.sLoading + " " + (int)(nProgress * 100.0f) + "%", nPosX, nPosY - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.8f), new Color(0.7019608f, 0.5568628f, 0.23921569f, 1.0f));
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.35f));
        ImageManager.getImage(Images.gameLogo).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.gameLogo).getWidth(), nPosY - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getHeight() * 2, ImageManager.getImage(Images.gameLogo).getWidth(), ImageManager.getImage(Images.gameLogo).getHeight());
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.gameLogo).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.gameLogo).getWidth(), nPosY - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getHeight() * 2, (int)(ImageManager.getImage(Images.gameLogo).getWidth() * nProgress), ImageManager.getImage(Images.gameLogo).getHeight());
    }
    
    protected static final void drawLogo_Square(final SpriteBatch oSB, final int nPosX, final int nPosY, final int tempSize) {
        oSB.setColor(Color.BLACK);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), tempSize, tempSize);
        oSB.setColor(Color.WHITE);
        CFG.map.getMapBG().drawMap_LogoSquare(oSB, nPosX, nPosY, tempSize, tempSize);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 1.0f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), tempSize, (int)(tempSize * 0.15f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight() + tempSize - (int)(tempSize * 0.15f), tempSize, (int)(tempSize * 0.15f), false, true);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(tempSize * 0.15f), tempSize, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + tempSize - (int)(tempSize * 0.15f), nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), (int)(tempSize * 0.15f), tempSize, true, false);
        oSB.setColor(CFG.COLOR_FLAG_FRAME);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 1, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, tempSize - 2, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 1, nPosY + tempSize - ImageManager.getImage(Images.pix255_255_255).getHeight() - 2, tempSize - 2, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 1, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, 1, tempSize - 2);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + tempSize - 2, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, 1, tempSize - 2);
        oSB.setColor(Color.WHITE);
        if (ImageManager.getImage(Images.gameLogo).getWidth() > tempSize * 0.5f) {
            ImageManager.getImage(Images.gameLogo).draw(oSB, nPosX + tempSize - CFG.PADDING - (int)(ImageManager.getImage(Images.gameLogo).getWidth() * 0.5f), nPosY + tempSize - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getHeight() - (int)(ImageManager.getImage(Images.gameLogo).getHeight() * 0.5f), (int)(ImageManager.getImage(Images.gameLogo).getWidth() * 0.5f), (int)(ImageManager.getImage(Images.gameLogo).getHeight() * 0.5f));
        }
        else {
            ImageManager.getImage(Images.gameLogo).draw(oSB, nPosX + tempSize - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getWidth(), nPosY + tempSize - CFG.PADDING - ImageManager.getImage(Images.gameLogo).getHeight());
        }
    }
    
    protected static final int getActiveCivInfo_BasedOnActiveProvinceID(final int nProvinceID) {
        if (nProvinceID < 0) {
            return CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
        }
        if (CFG.FOG_OF_WAR == 2) {
            if (CFG.game.getProvince(nProvinceID).getCivID() > 0 && getMetProvince(nProvinceID)) {
                return CFG.game.getProvince(nProvinceID).getCivID();
            }
            return CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
        }
        else {
            if (CFG.game.getProvince(nProvinceID).getCivID() > 0) {
                return CFG.game.getProvince(nProvinceID).getCivID();
            }
            return CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
        }
    }
    
    protected static final int getActiveCivInfo() {
        return CFG.activeCivInfo;
    }
    
    protected static final void setActiveCivInfoFlag(final Image nFlag) {
        try {
            disposeActiveCivFlag();
            CFG.activeCivFlag = nFlag;
        }
        catch (NullPointerException ex) {
            exceptionStack(ex);
        }
    }
    
    protected static final void setActiveCivInfo(final int nActiveCivInfo) {
        try {
            disposeActiveCivFlag();
            CFG.activeCivInfo = nActiveCivInfo;
            if (CFG.game.getCiv(CFG.activeCivInfo).getCivTag().indexOf(59) > 0) {
                CFG.unionFlagsToGenerate_Manager.lFlags.add(new UnionFlagsToGenerate());
                final int tGenerateID = CFG.unionFlagsToGenerate_Manager.lFlags.size() - 1;
                final String[] tempD = CFG.game.getCiv(CFG.activeCivInfo).getCivTag().split(";");
                for (int i = 0; i < tempD.length; ++i) {
                    CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).lTags.add(tempD[i]);
                }
                CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).typeOfAction = UnionFlagsToGenerate_TypesOfAction.ACTIVE_CIV_INFO;
                return;
            }
            try {
                Label_0684: {
                    try {
                        CFG.activeCivFlag = new Image(new Texture(Gdx.files.internal("game/flagsH/" + CFG.game.getCiv(CFG.activeCivInfo).getCivTag() + ".png")), Texture.TextureFilter.Linear);
                    }
                    catch (GdxRuntimeException e) {
                        if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nActiveCivInfo).getIdeologyID()).REVOLUTIONARY) {
                            CFG.activeCivFlag = new Image(new Texture(Gdx.files.internal("game/flagsH/rb" + (CFG.game.getCiv(nActiveCivInfo).getCivID() + CFG.game.getCiv(nActiveCivInfo).getCivTag().charAt(0)) % 6 + ".png")), Texture.TextureFilter.Nearest);
                            return;
                        }
                        try {
                            CFG.activeCivFlag = new Image(new Texture(Gdx.files.internal("game/flagsH/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + ".png")), Texture.TextureFilter.Linear);
                        }
                        catch (GdxRuntimeException er) {
                            if (isAndroid()) {
                                try {
                                    CFG.activeCivFlag = new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                                }
                                catch (GdxRuntimeException erq) {
                                    CFG.activeCivFlag = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                                }
                                break Label_0684;
                            }
                            CFG.activeCivFlag = new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.activeCivInfo).getCivTag()) + "_FLH.png")), Texture.TextureFilter.Linear);
                        }
                    }
                }
            }
            catch (GdxRuntimeException ex) {
                CFG.activeCivFlag = null;
                if (CFG.LOGS) {
                    exceptionStack(ex);
                }
            }
            catch (OutOfMemoryError e2) {
                CFG.activeCivFlag = null;
                if (CFG.LOGS) {
                    exceptionStack(e2);
                }
            }
            catch (RuntimeException ex2) {
                CFG.activeCivFlag = null;
                if (CFG.LOGS) {
                    exceptionStack(ex2);
                }
            }
            if (CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData != null && CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getImage().length() > 0) {
                try {
                    try {
                        CFG.activeCivLeader = new Image(new Texture(Gdx.files.internal("game/leadersIMG/" + CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getImage())), Texture.TextureFilter.Linear);
                    }
                    catch (GdxRuntimeException e) {
                        CFG.activeCivLeader = new Image(new Texture(Gdx.files.local("game/leadersIMG/" + CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getImage())), Texture.TextureFilter.Linear);
                    }
                }
                catch (GdxRuntimeException ex) {
                    CFG.activeCivLeader = null;
                    if (CFG.LOGS) {
                        exceptionStack(ex);
                    }
                }
                catch (OutOfMemoryError e2) {
                    CFG.activeCivLeader = null;
                    if (CFG.LOGS) {
                        exceptionStack(e2);
                    }
                }
                catch (RuntimeException ex2) {
                    CFG.activeCivLeader = null;
                    if (CFG.LOGS) {
                        exceptionStack(ex2);
                    }
                }
            }
        }
        catch (NullPointerException ex3) {
            if (CFG.LOGS) {
                exceptionStack(ex3);
            }
        }
    }
    
    protected static final void updateActiveCivInfo_CreateNewGame() {
        CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(1).setText("" + CFG.game.getCiv(CFG.activeCivInfo).getCivName());
        CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(0).setText("" + CFG.game.getCiv(CFG.activeCivInfo).getRankPosition());
        CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(3).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces());
        CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).setVisible(CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData != null && CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getName().length() > 0);
        if (CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).getVisible()) {
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).setText(CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getName());
        }
        if (CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).getVisible()) {
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(3).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT);
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT);
            int totalH = CFG.menuManager.getCreate_NewGame_Civ_Info().getHeight();
            final int elemH = (int)(CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT * 0.8f * 2.0f + CFG.PADDING * 2);
            totalH -= elemH;
            totalH = Math.min(totalH, CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(2).getPosY() * 2);
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(1).setPosY(totalH / 2);
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).setPosY(CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(3).setPosY((int)(CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(4).getPosY() + CFG.TEXT_HEIGHT * 0.8f + CFG.PADDING));
        }
        else {
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(3).setHeight(CFG.PADDING * 4 + CFG.TEXT_HEIGHT);
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(1).setPosY(CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(2).getPosY() + CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(2).getHeight() / 2 - (int)((CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT * 0.8f + CFG.PADDING * 2) / 2.0f));
            CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(3).setPosY(CFG.menuManager.getCreate_NewGame_Civ_Info().getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);
        }
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(1).setText("" + getNumberWithSpaces("" + CFG.game.getCiv(CFG.activeCivInfo).countPopulation()));
        try {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(3).setText("" + ((CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCitiesSize() > 0) ? CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getName()));
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(3).setText(CFG.langManager.get("NoData"));
        }
        try {
            int nLargestCity = CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(0);
            for (int i = 1; i < CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(nLargestCity).getPopulationData().getPopulation() < CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(i)).getPopulationData().getPopulation()) {
                    nLargestCity = CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(i);
                }
            }
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(5).setText((CFG.game.getProvince(nLargestCity).getCitiesSize() > 0) ? CFG.game.getProvince(nLargestCity).getCity(0).getCityName() : CFG.game.getProvince(nLargestCity).getName());
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(5).setCurrent(nLargestCity);
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(5).setText(CFG.langManager.get("NoData"));
        }
        final List<Integer> nCivs = new ArrayList<Integer>();
        final List<Integer> nData = new ArrayList<Integer>();
        boolean addNewData = true;
        for (int j = 0; j < CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces(); ++j) {
            for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getNationalitiesSize(); ++k) {
                addNewData = true;
                for (int l = 0; l < nCivs.size(); ++l) {
                    if (nCivs.get(l) == CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getCivID(k)) {
                        addNewData = false;
                        nData.set(l, nData.get(l) + CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getPopulationID(k));
                        break;
                    }
                }
                if (addNewData) {
                    nCivs.add(CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getCivID(k));
                    nData.add(CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getPopulationID(k));
                }
            }
        }
        if (nCivs.size() == 0) {
            nCivs.add(CFG.activeCivInfo);
            nData.add(1);
        }
        addNewData = CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(6).getIsInView();
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().setMenuElement(6, new Graph_Circle(CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(6).getPosX(), CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(6).getPosY(), nData, nCivs, null) {
            @Override
            protected void buildElementHover() {
                this.menuElementHover = CFG.game.getHover_PopulationOfCiv(CFG.getActiveCivInfo());
            }
        });
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(6).setIsInView(addNewData);
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(8).setText("" + (int)(CFG.game.getCiv(CFG.activeCivInfo).getTechnologyLevel() * 100.0f) / 100.0f);
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(10).setText("" + getNumberWithSpaces("" + CFG.game.getCiv(CFG.activeCivInfo).countEconomy()));
        final Random oR = new Random();
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(12).setCurrent(getCivDifficulty(CFG.activeCivInfo));
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(13).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getHappiness());
        CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getIdeologyID());
        if (CFG.game.getCiv(CFG.activeCivInfo).getIsPartOfHolyRomanEmpire()) {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setCurrent(-1);
            if (CFG.holyRomanEmpire_Manager.getHRE().getIsEmperor(CFG.activeCivInfo)) {
                CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setText(CFG.langManager.get("Emperor"));
            }
            else if (CFG.holyRomanEmpire_Manager.getHRE().getIsElector(CFG.activeCivInfo)) {
                CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setText(CFG.langManager.get("Elector"));
            }
            else {
                CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setText(CFG.langManager.get("Prince"));
            }
        }
        else {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getIdeologyID());
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(14).setText("" + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.activeCivInfo).getIdeologyID()).getName());
        }
        CFG.menuManager.rebuildCreate_NewGame_Civ_Info_Diplomacy();
        if (CFG.activeCivLeader != null) {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(0).setVisible(false);
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(2).setVisible(false);
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(4).setVisible(false);
        }
        else {
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(0).setVisible(true);
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(2).setVisible(true);
            CFG.menuManager.getCreate_NewGame_Civ_Info_Stats().getMenuElement(4).setVisible(true);
        }
    }
    
    protected static final int getCivDifficulty(final int nCivID) {
        float fOut = 5.0f;
        if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nCivID).getIdeologyID()).CAN_BECOME_CIVILIZED > 0) {
            fOut += 10.8f;
        }
        fOut += 65.0f * CFG.game.getCiv(nCivID).getRankPosition() / CFG.game.getCivsSize();
        final List<Integer> tempNeighboors = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getNeighboringProvincesSize(); ++j) {
                if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() > 0) {
                    boolean wasAdded = false;
                    for (int k = 0; k < tempNeighboors.size(); ++k) {
                        if (tempNeighboors.get(k) == CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID()) {
                            wasAdded = true;
                            break;
                        }
                    }
                    if (!wasAdded) {
                        tempNeighboors.add(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID());
                    }
                }
            }
        }
        fOut += tempNeighboors.size();
        for (int l = 0; l < tempNeighboors.size(); ++l) {
            fOut += 2.68f * Math.min(CFG.game.getCiv(tempNeighboors.get(l)).getRankScore() / (float)CFG.game.getCiv(nCivID).getRankScore(), 1.85f);
        }
        return Math.min((int)fOut, 100);
    }
    
    protected static final void updateActiveCivInfo_InGame() {
        CFG.menuManager.getInGame_CivInfo().getMenuElement(1).setText("" + CFG.game.getCiv(CFG.activeCivInfo).getCivName());
        CFG.menuManager.getInGame_CivInfo().getMenuElement(0).setText("" + CFG.game.getCiv(CFG.activeCivInfo).getRankPosition());
        CFG.menuManager.getInGame_CivInfo().getMenuElement(3).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces());
        CFG.menuManager.getInGame_CivInfo().getMenuElement(4).setVisible(CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData != null && CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getName().length() > 0);
        if (CFG.menuManager.getInGame_CivInfo().getMenuElement(4).getVisible()) {
            CFG.menuManager.getInGame_CivInfo().getMenuElement(4).setText(CFG.game.getCiv(CFG.activeCivInfo).civGameData.leaderData.getName());
        }
        if (CFG.menuManager.getInGame_CivInfo().getMenuElement(4).getVisible()) {
            CFG.menuManager.getInGame_CivInfo().getMenuElement(3).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT);
            CFG.menuManager.getInGame_CivInfo().getMenuElement(4).setHeight(CFG.PADDING * 2 + CFG.TEXT_HEIGHT);
            int totalH = CFG.menuManager.getInGame_CivInfo().getHeight();
            final int elemH = (int)(CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT * 0.8f * 2.0f + CFG.PADDING * 2);
            totalH -= elemH;
            totalH = Math.min(totalH, CFG.menuManager.getInGame_CivInfo().getMenuElement(2).getPosY() * 2);
            CFG.menuManager.getInGame_CivInfo().getMenuElement(1).setPosY(totalH / 2);
            CFG.menuManager.getInGame_CivInfo().getMenuElement(4).setPosY(CFG.menuManager.getInGame_CivInfo().getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);
            CFG.menuManager.getInGame_CivInfo().getMenuElement(3).setPosY((int)(CFG.menuManager.getInGame_CivInfo().getMenuElement(4).getPosY() + CFG.TEXT_HEIGHT * 0.8f + CFG.PADDING));
        }
        else {
            CFG.menuManager.getInGame_CivInfo().getMenuElement(3).setHeight(CFG.PADDING * 4 + CFG.TEXT_HEIGHT);
            CFG.menuManager.getInGame_CivInfo().getMenuElement(1).setPosY(CFG.menuManager.getInGame_CivInfo().getMenuElement(2).getPosY() + CFG.menuManager.getInGame_CivInfo().getMenuElement(2).getHeight() / 2 - (int)((CFG.TEXT_HEIGHT + CFG.TEXT_HEIGHT * 0.8f + CFG.PADDING * 2) / 2.0f));
            CFG.menuManager.getInGame_CivInfo().getMenuElement(3).setPosY(CFG.menuManager.getInGame_CivInfo().getMenuElement(1).getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING);
        }
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(1).setText("" + getNumberWithSpaces("" + CFG.game.getCiv(CFG.activeCivInfo).countPopulation()));
        try {
            if (CFG.FOG_OF_WAR == 2) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID())) {
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setText("" + ((CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCitiesSize() > 0) ? CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getName()));
                }
                else {
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setText(CFG.langManager.get("NoData"));
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setCurrent(-1);
                }
            }
            else {
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setText("" + ((CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCitiesSize() > 0) ? CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getCapitalProvinceID()).getName()));
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setText(CFG.langManager.get("NoData"));
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(3).setCurrent(-1);
        }
        try {
            int nLargestCity = CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(0);
            for (int i = 1; i < CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(nLargestCity).getPopulationData().getPopulation() < CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(i)).getPopulationData().getPopulation()) {
                    nLargestCity = CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(i);
                }
            }
            if (CFG.FOG_OF_WAR == 2) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(nLargestCity)) {
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setText((CFG.game.getProvince(nLargestCity).getCitiesSize() > 0) ? CFG.game.getProvince(nLargestCity).getCity(0).getCityName() : CFG.game.getProvince(nLargestCity).getName());
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setCurrent(nLargestCity);
                }
                else {
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setText(CFG.langManager.get("NoData"));
                    CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setCurrent(-1);
                }
            }
            else {
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setText((CFG.game.getProvince(nLargestCity).getCitiesSize() > 0) ? CFG.game.getProvince(nLargestCity).getCity(0).getCityName() : CFG.game.getProvince(nLargestCity).getName());
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setCurrent(nLargestCity);
            }
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setText(CFG.langManager.get("NoData"));
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(5).setCurrent(-1);
        }
        final List<Integer> nCivs = new ArrayList<Integer>();
        final List<Integer> nData = new ArrayList<Integer>();
        boolean addNewData = true;
        for (int j = 0; j < CFG.game.getCiv(CFG.activeCivInfo).getNumOfProvinces(); ++j) {
            for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getNationalitiesSize(); ++k) {
                addNewData = true;
                for (int l = 0; l < nCivs.size(); ++l) {
                    if (nCivs.get(l) == CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getCivID(k)) {
                        addNewData = false;
                        nData.set(l, nData.get(l) + CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getPopulationID(k));
                        break;
                    }
                }
                if (addNewData) {
                    nCivs.add(CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getCivID(k));
                    nData.add(CFG.game.getProvince(CFG.game.getCiv(CFG.activeCivInfo).getProvinceID(j)).getPopulationData().getPopulationID(k));
                }
            }
        }
        if (nCivs.size() == 0) {
            nCivs.add(CFG.activeCivInfo);
            nData.add(1);
        }
        addNewData = CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(6).getIsInView();
        CFG.menuManager.getInGame_CivInfo_Stats().setMenuElement(6, new Graph_Circle(CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(6).getPosX(), CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(6).getPosY(), nData, nCivs, null) {
            @Override
            protected void buildElementHover() {
                this.menuElementHover = CFG.game.getHover_PopulationOfCiv(CFG.getActiveCivInfo());
            }
        });
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(6).setIsInView(addNewData);
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(8).setText("" + (int)(CFG.game.getCiv(CFG.activeCivInfo).getTechnologyLevel() * 100.0f) / 100.0f);
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(10).setText("" + getNumberWithSpaces("" + CFG.game.getCiv(CFG.activeCivInfo).countEconomy()));
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(11).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getHappiness());
        CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(13).setCurrent((int)(CFG.game.getCiv(CFG.activeCivInfo).getStability() * 100.0f));
        if (CFG.game.getCiv(CFG.activeCivInfo).getIsPartOfHolyRomanEmpire()) {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setCurrent(-1);
            if (CFG.holyRomanEmpire_Manager.getHRE().getIsEmperor(CFG.activeCivInfo)) {
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setText(CFG.langManager.get("Emperor"));
            }
            else if (CFG.holyRomanEmpire_Manager.getHRE().getIsElector(CFG.activeCivInfo)) {
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setText(CFG.langManager.get("Elector"));
            }
            else {
                CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setText(CFG.langManager.get("Prince"));
            }
        }
        else {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setCurrent(CFG.game.getCiv(CFG.activeCivInfo).getIdeologyID());
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(12).setText("" + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.activeCivInfo).getIdeologyID()).getName());
        }
        CFG.menuManager.rebuildInGame_Civ_Info_Diplomacy();
        CFG.menuManager.setVisible_InGame_CivInfo_Decisions(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == CFG.activeCivInfo);
        if (CFG.menuManager.getVisible_InGame_CivInfo_Stats_Opinions()) {
            CFG.menuManager.rebuildInGame_Civ_Info_Opinions();
        }
        if (CFG.activeCivLeader != null) {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(0).setVisible(false);
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(2).setVisible(false);
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(4).setVisible(false);
        }
        else {
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(0).setVisible(true);
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(2).setVisible(true);
            CFG.menuManager.getInGame_CivInfo_Stats().getMenuElement(4).setVisible(true);
        }
    }
    
    protected static final void updateCreateAVassal_CivInfo() {
        if (CFG.createVassal_Data.sCivTag != null) {
            CFG.menuManager.getCreateAVassal_Info().getMenuElement(0).setText(CFG.langManager.getCiv(CFG.createVassal_Data.sCivTag));
        }
        CFG.menuManager.getCreateAVassal_Info().getMenuElement(2).setCurrent(CFG.game.getSelectedProvinces().getProvincesSize());
        int tempPopulation = 0;
        for (int i = 0; i < CFG.game.getSelectedProvinces().getProvincesSize(); ++i) {
            tempPopulation += CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i)).getPopulationData().getPopulation();
        }
        CFG.menuManager.getCreateAVassal_Stats().getMenuElement(1).setText("" + getNumberWithSpaces("" + tempPopulation));
        if (CFG.createVassal_Data.iCapitalProvinceID >= 0) {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(3).setText("" + ((CFG.game.getProvince(CFG.createVassal_Data.iCapitalProvinceID).getCitiesSize() > 0) ? CFG.game.getProvince(CFG.createVassal_Data.iCapitalProvinceID).getCity(0).getCityName() : CFG.game.getProvince(CFG.createVassal_Data.iCapitalProvinceID).getName()));
        }
        else {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(3).setText("-");
        }
        int nLargestCity = -1;
        if (CFG.game.getSelectedProvinces().getProvincesSize() > 0) {
            nLargestCity = 0;
            for (int j = 1; j < CFG.game.getSelectedProvinces().getProvincesSize(); ++j) {
                if (CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(nLargestCity)).getPopulationData().getPopulation() < CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(j)).getPopulationData().getPopulation()) {
                    nLargestCity = j;
                }
            }
        }
        if (nLargestCity >= 0) {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(5).setText((CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(nLargestCity)).getCitiesSize() > 0) ? CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(nLargestCity)).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(nLargestCity)).getName());
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(5).setCurrent(CFG.game.getSelectedProvinces().getProvince(nLargestCity));
        }
        else {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(5).setText("-");
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(5).setCurrent(-1);
        }
        final List<Integer> nCivs = new ArrayList<Integer>();
        final List<Integer> nData = new ArrayList<Integer>();
        boolean addNewData = true;
        if (CFG.game.getSelectedProvinces().getProvincesSize() > 0) {
            for (int k = 0; k < CFG.game.getSelectedProvinces().getProvincesSize(); ++k) {
                for (int l = 0; l < CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(k)).getPopulationData().getNationalitiesSize(); ++l) {
                    addNewData = true;
                    for (int m = 0; m < nCivs.size(); ++m) {
                        if (nCivs.get(m) == CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(k)).getPopulationData().getCivID(l)) {
                            addNewData = false;
                            nData.set(m, nData.get(m) + CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(k)).getPopulationData().getPopulationID(l));
                            break;
                        }
                    }
                    if (addNewData) {
                        nCivs.add(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(k)).getPopulationData().getCivID(l));
                        nData.add(CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(k)).getPopulationData().getPopulationID(l));
                    }
                }
            }
        }
        else {
            nCivs.add(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
            nData.add(1);
        }
        addNewData = CFG.menuManager.getCreateAVassal_Stats().getMenuElement(6).getIsInView();
        CFG.menuManager.getCreateAVassal_Stats().setMenuElement(6, new Graph_Circle(CFG.menuManager.getCreateAVassal_Stats().getMenuElement(6).getPosX(), CFG.menuManager.getCreateAVassal_Stats().getMenuElement(6).getPosY(), nData, nCivs, null) {
            @Override
            protected void buildElementHover() {
                this.menuElementHover = CFG.game.getHover_PopulationOfCiv_CreateAVassal();
            }
        });
        CFG.menuManager.getCreateAVassal_Stats().getMenuElement(6).setIsInView(addNewData);
        CFG.menuManager.getCreateAVassal_Stats().getMenuElement(8).setText("" + (int)(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getTechnologyLevel() * 0.72f * 100.0f) / 100.0f);
        int tempEconomy = 0;
        for (int i2 = 0; i2 < CFG.game.getSelectedProvinces().getProvincesSize(); ++i2) {
            tempEconomy += CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvince(i2)).getEconomy();
        }
        CFG.menuManager.getCreateAVassal_Stats().getMenuElement(10).setText("" + getNumberWithSpaces("" + tempEconomy));
        if (CFG.game.getSelectedProvinces().getProvincesSize() > 0) {
            float tHappiness = 0.0f;
            for (int i3 = 0; i3 < CFG.game.getSelectedProvinces().getProvincesSize(); ++i3) {
                tHappiness += CFG.game.getProvince(CFG.game.getSelectedProvinces().getProvincesSize()).getHappiness() * 100.0f;
            }
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(11).setCurrent((int)(tHappiness / CFG.game.getSelectedProvinces().getProvincesSize()));
        }
        else {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(11).setCurrent(0);
        }
        if (CFG.createVassal_Data.sCivTag != null) {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(12).setCurrent(CFG.ideologiesManager.getIdeologyID(CFG.createVassal_Data.sCivTag));
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(12).setText(CFG.ideologiesManager.getIdeology(CFG.ideologiesManager.getIdeologyID(CFG.createVassal_Data.sCivTag)).getName());
        }
        else {
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(12).setCurrent(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID());
            CFG.menuManager.getCreateAVassal_Stats().getMenuElement(12).setText(CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getName());
        }
    }
    
    protected static final void disposeActiveCivLeader() {
        try {
            if (CFG.activeCivLeader != null) {
                CFG.activeCivLeader.getTexture().dispose();
                CFG.activeCivLeader = null;
            }
        }
        catch (RuntimeException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
    }
    
    protected static final void disposeActiveCivFlag() {
        try {
            if (CFG.activeCivFlag != null) {
                CFG.activeCivFlag.getTexture().dispose();
                CFG.activeCivFlag = null;
                CFG.activeCivInfo = 0;
            }
            disposeActiveCivLeader();
        }
        catch (RuntimeException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
    }
    
    protected static final Image getActiveCivFlag() {
        return (CFG.activeCivFlag == null) ? CFG.game.getCiv(CFG.activeCivInfo).getFlag() : CFG.activeCivFlag;
    }
    
    protected static final String getPercentage(final int nA, final int nB, final int nPrecision) {
        final float nOut = nA / (float)nB * 100.0f;
        if (nOut - Math.floor(nOut) == 0.0) {
            return "" + (int)nOut;
        }
        return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
    }
    
    protected static final String getPercentage_Max100(final int nA, final int nB, final int nPrecision) {
        float nOut = nA / (float)nB * 100.0f;
        if (nOut > 100.0f) {
            nOut = 100.0f;
        }
        if (nOut - Math.floor(nOut) == 0.0) {
            return "" + (int)nOut;
        }
        return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
    }
    
    protected static final String getPercentage(final float nA, final float nB, final int nPrecision) {
        float nOut = nA / nB;
        if (nOut > 100.0f) {
            nOut = 100.0f;
        }
        return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
    }
    
    protected static final String getPercentage_Max100(final float nA, final float nB, final int nPrecision) {
        final float nOut = nA / nB;
        return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
    }
    
    protected static final String getPercentage_Max100_X100(final float nA, final float nB, final int nPrecision) {
        final float nOut = nA / nB * 100.0f;
        return ("" + nOut).substring(0, Math.min(nPrecision, ("" + nOut).length()));
    }
    
    protected static final int getMetersToFeet(final int nValue) {
        return (int)(nValue * 3.2808f);
    }
    
    protected static final String getNumberWithSpaces(final String nValue) {
        String nOut = "";
        for (int i = nValue.length(); i > 0; i -= 3) {
            nOut = " " + nValue.substring((i - 3 > 0) ? (i - 3) : 0, i) + nOut;
        }
        return (nOut.charAt(0) == ' ') ? nOut.substring(1, nOut.length()) : nOut;
    }
    
    protected static final String getNumber_SHORT(final int nValue) {
        if (nValue < 1000) {
            return "" + nValue;
        }
        if (nValue < 1000000) {
            final String outValue = "" + nValue / 1000.0f;
            try {
                Gdx.app.log("AoC", "" + outValue.charAt(outValue.indexOf(".") + 1));
                return "" + ((outValue.charAt(outValue.indexOf(".") + 1) == '0') ? ("" + nValue / 1000 + CFG.langManager.get("Value_Thousand")) : (outValue.substring(0, outValue.indexOf(".") + 2) + CFG.langManager.get("Value_Thousand")));
            }
            catch (IndexOutOfBoundsException ex) {
                return "" + nValue / 1000 + CFG.langManager.get("Value_Thousand");
            }
        }
        final String outValue = "" + nValue / 1000000.0f;
        try {
            return "" + ((outValue.charAt(outValue.indexOf(".") + 1) == '0') ? ("" + nValue / 1000 + CFG.langManager.get("Value_Million")) : (outValue.substring(0, outValue.indexOf(".") + 2) + CFG.langManager.get("Value_Million")));
        }
        catch (IndexOutOfBoundsException ex) {
            return "" + nValue / 1000 + CFG.langManager.get("Value_Million");
        }
    }
    
    protected static final int getHappinesImage(final int nHappinesss) {
        return (nHappinesss > 60) ? Images.happiness : ((nHappinesss > 35) ? Images.happiness1 : Images.happiness2);
    }
    
    protected static final boolean compareAlphabetic_TwoString(final String a, final String b) {
        for (int i = 0; i < a.length() && i < b.length(); ++i) {
            if (a.charAt(i) < b.charAt(i)) {
                return false;
            }
            if (a.charAt(i) != b.charAt(i)) {
                return true;
            }
        }
        return false;
    }
    
    protected static boolean getIsInFormableCiv(final int nProvinceID) {
        try {
            for (int i = 0; i < CFG.formableCivs_GameData.getProvincesSize(); ++i) {
                if (CFG.formableCivs_GameData.getProvinceID(i) == nProvinceID) {
                    return true;
                }
            }
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        return false;
    }
    
    protected static final String getContinentDataName(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/continents/packges_data/" + sTag);
            final Continent_GameData tempContinentGameData = (Continent_GameData)deserialize(file.readBytes());
            return tempContinentGameData.getName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return sTag;
    }
    
    protected static final String getRegionDataName(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/regions/packges_data/" + sTag);
            final Region_GameData tempRegionGameData = (Region_GameData)deserialize(file.readBytes());
            return tempRegionGameData.getName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return sTag;
    }
    
    protected static final Color getContinentDataColor(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/continents/packges_data/" + sTag);
            final Continent_GameData tempContinentGameData = (Continent_GameData)deserialize(file.readBytes());
            return new Color(tempContinentGameData.getR(), tempContinentGameData.getG(), tempContinentGameData.getB(), 0.7f);
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return new Color(1.0f, 1.0f, 1.0f, 0.7f);
    }
    
    protected static final Color getRegionDataColor(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/regions/packges_data/" + sTag);
            final Region_GameData tempRegionGameData = (Region_GameData)deserialize(file.readBytes());
            return new Color(tempRegionGameData.getR(), tempRegionGameData.getG(), tempRegionGameData.getB(), 0.45f);
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return new Color(1.0f, 1.0f, 1.0f, 0.45f);
    }
    
    protected static final String getPackageContinentDataName(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/continents/packges/" + sTag);
            final Package_ContinentsData tempPackageContinentGameData = (Package_ContinentsData)deserialize(file.readBytes());
            return tempPackageContinentGameData.getPackageName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return sTag;
    }
    
    protected static final String getPackageRegionDataName(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/regions/packges/" + sTag);
            final Package_RegionsData tempPackageRegionsGameData = (Package_RegionsData)deserialize(file.readBytes());
            return tempPackageRegionsGameData.getPackageName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return sTag;
    }
    
    protected static final String getPackageDiplomacyColorsDataName(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("game/diplomacy_colors/packages/" + sTag);
            final DiplomacyColors_GameData2 tempPackageGameData = (DiplomacyColors_GameData2)deserialize(file.readBytes());
            return tempPackageGameData.getName();
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return sTag;
    }
    
    protected static final String getPackageContinentData_AllNames(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/continents/packges/" + sTag);
            final Package_ContinentsData tempPackageContinentGameData = (Package_ContinentsData)deserialize(file.readBytes());
            String tempOutput = "";
            for (int i = 0; i < tempPackageContinentGameData.getContinentsTagsSize(); ++i) {
                tempOutput = tempOutput + getContinentDataName(tempPackageContinentGameData.getContinentTag(i)) + ((i < tempPackageContinentGameData.getContinentsTagsSize() - 1) ? ", " : "");
            }
            return tempOutput;
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return CFG.langManager.get("Error");
    }
    
    protected static final String getPackageRegionsData_AllNames(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("map/data/regions/packges/" + sTag);
            final Package_RegionsData tempPackageRegionGameData = (Package_RegionsData)deserialize(file.readBytes());
            String tempOutput = "";
            for (int i = 0; i < tempPackageRegionGameData.getRegionsTagsSize(); ++i) {
                tempOutput = tempOutput + getRegionDataName(tempPackageRegionGameData.getRegionTag(i)) + ((i < tempPackageRegionGameData.getRegionsTagsSize() - 1) ? ", " : "");
            }
            return tempOutput;
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return CFG.langManager.get("Error");
    }
    
    protected static final Color getGrowthRateColor(final int nGrowthRate, final float nAlpha) {
        switch (nGrowthRate / 10) {
            case 0: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[0], CFG.COLOR_GROWTH_RATE[1], nGrowthRate % 10, 10, nAlpha);
            }
            case 1: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[1], CFG.COLOR_GROWTH_RATE[2], nGrowthRate % 10, 10, nAlpha);
            }
            case 2: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[2], CFG.COLOR_GROWTH_RATE[3], nGrowthRate % 10, 10, nAlpha);
            }
            case 3: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[3], CFG.COLOR_GROWTH_RATE[4], nGrowthRate % 10, 10, nAlpha);
            }
            case 4: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[4], CFG.COLOR_GROWTH_RATE[5], nGrowthRate % 10, 10, nAlpha);
            }
            case 5: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[5], CFG.COLOR_GROWTH_RATE[6], nGrowthRate % 10, 10, nAlpha);
            }
            case 6: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[6], CFG.COLOR_GROWTH_RATE[7], nGrowthRate % 10, 10, nAlpha);
            }
            case 7: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[7], CFG.COLOR_GROWTH_RATE[8], nGrowthRate % 10, 10, nAlpha);
            }
            case 8: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[8], CFG.COLOR_GROWTH_RATE[9], nGrowthRate % 10, 10, nAlpha);
            }
            case 9: {
                return getColorStep(CFG.COLOR_GROWTH_RATE[9], CFG.COLOR_GROWTH_RATE[10], nGrowthRate % 10, 10, nAlpha);
            }
            case 10: {
                return new Color(CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].r, CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].g, CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].b, nAlpha);
            }
            default: {
                return new Color(CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].r, CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].g, CFG.COLOR_GROWTH_RATE[CFG.COLOR_GROWTH_RATE.length - 1].b, nAlpha);
            }
        }
    }
    
    protected static final void updateMAX_Army() {
        CFG.MAX_PROVINCE_VALUE = 0;
        if (CFG.FOG_OF_WAR == 0) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getProvinceArmy(i) > CFG.MAX_PROVINCE_VALUE) {
                    CFG.MAX_PROVINCE_VALUE = CFG.game.getProvinceArmy(i);
                }
            }
        }
        else {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getPlayer(CFG.PLAYER_TURNID).getFogOfWar(i) && CFG.game.getProvinceArmy(i) > CFG.MAX_PROVINCE_VALUE) {
                    CFG.MAX_PROVINCE_VALUE = CFG.game.getProvinceArmy(i);
                }
            }
        }
    }
    
    protected static final Color getProvinceArmyColor_Neutral(final int nData) {
        return new Color(CFG.COLOR_PROVINCE_ARMY_MAX.r, CFG.COLOR_PROVINCE_ARMY_MAX.g, CFG.COLOR_PROVINCE_ARMY_MAX.b, 0.2875f + 0.2875f * (nData / (float)CFG.MAX_PROVINCE_VALUE));
    }
    
    protected static final Color getProvinceArmyColor_Own(final int nData) {
        return new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES.getB(), 0.2875f + 0.2875f * (nData / (float)CFG.MAX_PROVINCE_VALUE));
    }
    
    protected static final Color getProvinceArmyColor_AtWar(final int nData) {
        return new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getB(), 0.2875f + 0.2875f * (nData / (float)CFG.MAX_PROVINCE_VALUE));
    }
    
    protected static final Color getProvinceArmyColor_Alliance(final int nData) {
        return new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getB(), 0.2875f + 0.2875f * (nData / (float)CFG.MAX_PROVINCE_VALUE));
    }
    
    protected static final void updateMAX_PROVINCE_VALUE() {
        CFG.MAX_PROVINCE_VALUE = 1;
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getSeaProvince() && CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getProvinceValue(i) > CFG.MAX_PROVINCE_VALUE) {
                CFG.MAX_PROVINCE_VALUE = CFG.game.getProvinceValue(i);
            }
        }
    }
    
    protected static final Color getProvinceValueColor(final int nData) {
        return getColorStep(new Color(1.0f, 1.0f, 0.8039216f, 0.75f), new Color(0.9098039f, 0.09411765f, 0.09411765f, 0.75f), nData, CFG.MAX_PROVINCE_VALUE, 0.67499995f + 0.075f * (nData / (float)CFG.MAX_PROVINCE_VALUE));
    }
    
    protected static final Color getPopulationColor(final int nData, final float nAlpha) {
        switch (nData / 10) {
            case 0: {
                return getColorStep(CFG.COLOR_POPULATION[0], CFG.COLOR_POPULATION[1], nData % 10, 10, nAlpha);
            }
            case 1: {
                return getColorStep(CFG.COLOR_POPULATION[1], CFG.COLOR_POPULATION[2], nData % 10, 10, nAlpha);
            }
            case 2: {
                return getColorStep(CFG.COLOR_POPULATION[2], CFG.COLOR_POPULATION[3], nData % 10, 10, nAlpha);
            }
            case 3: {
                return getColorStep(CFG.COLOR_POPULATION[3], CFG.COLOR_POPULATION[4], nData % 10, 10, nAlpha);
            }
            case 4: {
                return getColorStep(CFG.COLOR_POPULATION[4], CFG.COLOR_POPULATION[5], nData % 10, 10, nAlpha);
            }
            case 5: {
                return getColorStep(CFG.COLOR_POPULATION[5], CFG.COLOR_POPULATION[6], nData % 10, 10, nAlpha);
            }
            case 6: {
                return getColorStep(CFG.COLOR_POPULATION[6], CFG.COLOR_POPULATION[7], nData % 10, 10, nAlpha);
            }
            case 7: {
                return getColorStep(CFG.COLOR_POPULATION[7], CFG.COLOR_POPULATION[8], nData % 10, 10, nAlpha);
            }
            case 8: {
                return getColorStep(CFG.COLOR_POPULATION[8], CFG.COLOR_POPULATION[9], nData % 10, 10, nAlpha);
            }
            case 9: {
                return getColorStep(CFG.COLOR_POPULATION[9], CFG.COLOR_POPULATION[10], nData % 10, 10, nAlpha);
            }
            case 10: {
                return new Color(CFG.COLOR_POPULATION[10].r, CFG.COLOR_POPULATION[10].g, CFG.COLOR_POPULATION[10].b, nAlpha);
            }
            default: {
                return new Color(CFG.COLOR_POPULATION[10].r, CFG.COLOR_POPULATION[10].g, CFG.COLOR_POPULATION[10].b, nAlpha);
            }
        }
    }
    
    protected static final Color getEconomyColor(final int nData, final float nAlpha) {
        switch (nData / 10) {
            case 0: {
                return getColorStep(CFG.COLOR_ECONOMY[0], CFG.COLOR_ECONOMY[1], nData % 10, 10, nAlpha);
            }
            case 1: {
                return getColorStep(CFG.COLOR_ECONOMY[1], CFG.COLOR_ECONOMY[2], nData % 10, 10, nAlpha);
            }
            case 2: {
                return getColorStep(CFG.COLOR_ECONOMY[2], CFG.COLOR_ECONOMY[3], nData % 10, 10, nAlpha);
            }
            case 3: {
                return getColorStep(CFG.COLOR_ECONOMY[3], CFG.COLOR_ECONOMY[4], nData % 10, 10, nAlpha);
            }
            case 4: {
                return getColorStep(CFG.COLOR_ECONOMY[4], CFG.COLOR_ECONOMY[5], nData % 10, 10, nAlpha);
            }
            case 5: {
                return getColorStep(CFG.COLOR_ECONOMY[5], CFG.COLOR_ECONOMY[6], nData % 10, 10, nAlpha);
            }
            case 6: {
                return getColorStep(CFG.COLOR_ECONOMY[6], CFG.COLOR_ECONOMY[7], nData % 10, 10, nAlpha);
            }
            case 7: {
                return getColorStep(CFG.COLOR_ECONOMY[7], CFG.COLOR_ECONOMY[8], nData % 10, 10, nAlpha);
            }
            case 8: {
                return getColorStep(CFG.COLOR_ECONOMY[8], CFG.COLOR_ECONOMY[9], nData % 10, 10, nAlpha);
            }
            case 9: {
                return getColorStep(CFG.COLOR_ECONOMY[9], CFG.COLOR_ECONOMY[10], nData % 10, 10, nAlpha);
            }
            case 10: {
                return new Color(CFG.COLOR_ECONOMY[10].r, CFG.COLOR_ECONOMY[10].g, CFG.COLOR_ECONOMY[10].b, nAlpha);
            }
            default: {
                return new Color(CFG.COLOR_ECONOMY[10].r, CFG.COLOR_ECONOMY[10].g, CFG.COLOR_ECONOMY[10].b, nAlpha);
            }
        }
    }
    
    protected static final Color getTechnologyLevelColor(final int nData, final float nAlpha) {
        switch (nData / 10) {
            case 0: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[0], CFG.COLOR_TECHNOLOGY_LEVEL[1], nData % 10, 10, nAlpha);
            }
            case 1: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[1], CFG.COLOR_TECHNOLOGY_LEVEL[2], nData % 10, 10, nAlpha);
            }
            case 2: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[2], CFG.COLOR_TECHNOLOGY_LEVEL[3], nData % 10, 10, nAlpha);
            }
            case 3: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[3], CFG.COLOR_TECHNOLOGY_LEVEL[4], nData % 10, 10, nAlpha);
            }
            case 4: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[4], CFG.COLOR_TECHNOLOGY_LEVEL[5], nData % 10, 10, nAlpha);
            }
            case 5: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[5], CFG.COLOR_TECHNOLOGY_LEVEL[6], nData % 10, 10, nAlpha);
            }
            case 6: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[6], CFG.COLOR_TECHNOLOGY_LEVEL[7], nData % 10, 10, nAlpha);
            }
            case 7: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[7], CFG.COLOR_TECHNOLOGY_LEVEL[8], nData % 10, 10, nAlpha);
            }
            case 8: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[8], CFG.COLOR_TECHNOLOGY_LEVEL[9], nData % 10, 10, nAlpha);
            }
            case 9: {
                return getColorStep(CFG.COLOR_TECHNOLOGY_LEVEL[9], CFG.COLOR_TECHNOLOGY_LEVEL[10], nData % 10, 10, nAlpha);
            }
            case 10: {
                return new Color(CFG.COLOR_TECHNOLOGY_LEVEL[10].r, CFG.COLOR_TECHNOLOGY_LEVEL[10].g, CFG.COLOR_TECHNOLOGY_LEVEL[10].b, nAlpha);
            }
            default: {
                return new Color(CFG.COLOR_TECHNOLOGY_LEVEL[10].r, CFG.COLOR_TECHNOLOGY_LEVEL[10].g, CFG.COLOR_TECHNOLOGY_LEVEL[10].b, nAlpha);
            }
        }
    }
    
    protected static final void initEditdiplomacyColors_GameData() {
        CFG.diplomacyColors_GameData = new DiplomacyColors_GameData2();
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_OWN_PROVINCES = new Color_GameData(0.2f, 0.6f, 1.0f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR = new Color_GameData(0.8f, 0.0f, 0.0f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE = new Color_GameData(0.0f, 0.4f, 1.0f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT = new Color_GameData(1.0f, 1.0f, 0.6f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX = new Color_GameData(0.8f, 0.8f, 0.0f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_VASSAL = new Color_GameData(0.28235295f, 0.47843137f, 0.8627451f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_INDEPENDENCE = new Color_GameData(0.7254902f, 0.28235295f, 0.8627451f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL = new Color_GameData(0.9411765f, 0.9411765f, 0.9411765f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_MILITARY_ACCESS = new Color_GameData(0.9411765f, 0.9411765f, 0.9411765f);
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_DEFENSIVE_PACT = new Color_GameData(0.9411765f, 0.9411765f, 0.9411765f);
        final Color_GameData[] tempCOLOR_DIPLOMACY_NEGATIVE = { new Color_GameData(0.92941177f, 0.627451f, 0.5882353f), new Color_GameData(0.89411765f, 0.5568628f, 0.45490196f), new Color_GameData(0.85490197f, 0.48235294f, 0.32156864f), new Color_GameData(0.8039216f, 0.40784314f, 0.20784314f), new Color_GameData(0.77254903f, 0.3647059f, 0.2f), new Color_GameData(0.73333335f, 0.3254902f, 0.2f), new Color_GameData(0.69411767f, 0.28627452f, 0.2f), new Color_GameData(0.654902f, 0.2509804f, 0.2f), new Color_GameData(0.62352943f, 0.22352941f, 0.2f), new Color_GameData(0.6f, 0.2f, 0.2f) };
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE = tempCOLOR_DIPLOMACY_NEGATIVE;
        final Color_GameData[] tempCOLOR_DIPLOMACY_POSITIVE = { new Color_GameData(0.6f, 0.8f, 0.6f), new Color_GameData(0.5176471f, 0.7607843f, 0.43137255f), new Color_GameData(0.40392157f, 0.70980394f, 0.2627451f), new Color_GameData(0.3019608f, 0.654902f, 0.12156863f), new Color_GameData(0.20392157f, 0.5921569f, 0.003921569f), new Color_GameData(0.14901961f, 0.5647059f, 0.0f), new Color_GameData(0.09411765f, 0.5137255f, 0.0f), new Color_GameData(0.05490196f, 0.46666667f, 0.0f), new Color_GameData(0.023529412f, 0.42745098f, 0.0f), new Color_GameData(0.0f, 0.4f, 0.0f) };
        CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE = tempCOLOR_DIPLOMACY_POSITIVE;
    }
    
    protected static final void loadDiplomacyColors_GameData(final String sTag) {
        try {
            final FileHandle file = Gdx.files.internal("game/diplomacy_colors/packages/" + sTag);
            CFG.diplomacyColors_GameData = (DiplomacyColors_GameData2)deserialize(file.readBytes());
            return;
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        initEditdiplomacyColors_GameData();
    }
    
    protected static final Color getRelationColor(final int nRelation, final float nAlpha) {
        switch (nRelation / 10) {
            case 0: {
                if (nRelation > 0) {
                    return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getB(), nAlpha), nRelation % 10, 10, nAlpha);
                }
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEUTRAL.getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case 1: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[0].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 2: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[1].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 3: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[2].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 4: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[3].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 5: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[4].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 6: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[5].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 7: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[6].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 8: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[7].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 9: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[8].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_POSITIVE[9].getB(), nAlpha), nRelation % 10, 10, nAlpha);
            }
            case 10: {
                return new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_ALLIANCE.getB(), nAlpha);
            }
            case -1: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[0].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -2: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[1].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -3: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[2].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -4: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[3].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -5: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[4].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -6: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[5].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -7: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[6].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -8: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[7].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -9: {
                return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[8].getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_NEGATIVE[9].getB(), nAlpha), -nRelation % 10, 10, nAlpha);
            }
            case -10: {
                return new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_AT_WAR.getB(), nAlpha);
            }
            default: {
                return new Color(0.0f, 0.0f, 0.0f, CFG.ALPHA_DIPLOMACY);
            }
        }
    }
    
    protected static final Color getPactColor(final int nNumOfTurns, final float nAlpha) {
        return getColorStep(new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT.getB(), nAlpha), new Color(CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getR(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getG(), CFG.diplomacyColors_GameData.COLOR_DIPLOMACY_PACT_MAX.getB(), nAlpha), nNumOfTurns, 40, nAlpha);
    }
    
    protected static final Color getTruceColor(final float nAlpha) {
        return new Color(1.0f, 1.0f, 1.0f, nAlpha);
    }
    
    protected static void updateColorDashed() {
        try {
            if (CFG.map.getMapScale().getCurrentScale() > 1.0f) {
                if (CFG.map.getMapScale().getCurrentScale() < 4.0f) {
                    CFG.COLOR_PROVINCE_DASHED = new Color(CFG.COLOR_PROVINCE_DASHED.r, CFG.COLOR_PROVINCE_DASHED.g, CFG.COLOR_PROVINCE_DASHED.b, 0.65f - 0.1f * (CFG.map.getMapScale().getCurrentScale() / 4.0f));
                }
                else {
                    CFG.COLOR_PROVINCE_DASHED = new Color(CFG.COLOR_PROVINCE_DASHED.r, CFG.COLOR_PROVINCE_DASHED.g, CFG.COLOR_PROVINCE_DASHED.b, 0.54999995f);
                }
            }
            else {
                CFG.COLOR_PROVINCE_DASHED = new Color(CFG.COLOR_PROVINCE_DASHED.r, CFG.COLOR_PROVINCE_DASHED.g, CFG.COLOR_PROVINCE_DASHED.b, 0.65f);
            }
        }
        catch (NullPointerException ex) {
            CFG.COLOR_PROVINCE_DASHED = new Color(CFG.COLOR_PROVINCE_DASHED.r, CFG.COLOR_PROVINCE_DASHED.g, CFG.COLOR_PROVINCE_DASHED.b, 0.65f);
        }
    }
    
    protected static final String extraRandomTag() {
        final Random oR = new Random();
        String output = "";
        for (int i = 0; i < 8; ++i) {
            output += (char)(97 + oR.nextInt(26));
        }
        return output;
    }
    
    protected static final String extraRandm_UPDATE_KEY() {
        final Random oR = new Random();
        String output = "";
        for (int i = 0; i < 14; ++i) {
            output += (char)(97 + oR.nextInt(26));
        }
        return output;
    }
    
    protected static final void buildCreateScenario_TechnologyLevelsByContinents() {
        initCreateScenario_TechnologyLevelsByContinents_Civ();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.lCreateScenario_TechnologyBContinents.add(new ArrayList<Scenario_GameData_Technology>());
        }
    }
    
    protected static final void addCreateScenario_TechnologyLevelsByContinents_Civ() {
        CFG.lCreateScenario_TechnologyBContinents.add(new ArrayList<Scenario_GameData_Technology>());
        Gdx.app.log("AoC", "add: " + CFG.lCreateScenario_TechnologyBContinents.size());
    }
    
    protected static final void initCreateScenario_TechnologyLevelsByContinents_Civ() {
        if (CFG.lCreateScenario_TechnologyBContinents != null) {
            CFG.lCreateScenario_TechnologyBContinents.clear();
            CFG.lCreateScenario_TechnologyBContinents = null;
        }
        CFG.lCreateScenario_TechnologyBContinents = new ArrayList<List<Scenario_GameData_Technology>>();
    }
    
    protected static final void addCreateScenario_TechnologyLevelsByContinents_Civ(final List<Scenario_GameData_Technology> nData) {
        if (nData == null) {
            CFG.lCreateScenario_TechnologyBContinents.add(new ArrayList<Scenario_GameData_Technology>());
        }
        else {
            CFG.lCreateScenario_TechnologyBContinents.add(nData);
        }
    }
    
    protected static final void removeCreateScenario_TechnologyLevelsByContinents_Civ(final int i) {
        CFG.lCreateScenario_TechnologyBContinents.remove(i);
        Gdx.app.log("AoC", "remove: " + CFG.lCreateScenario_TechnologyBContinents.size());
    }
    
    protected static final void setCreateScenario_TechnologyLevelsByContinents_Continent(final int nCivID, final int nContinentID, final int nPercentage) {
        for (int i = 0; i < CFG.lCreateScenario_TechnologyBContinents.get(nCivID).size(); ++i) {
            if (nContinentID == CFG.lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getContinentID()) {
                CFG.lCreateScenario_TechnologyBContinents.get(nCivID).get(i).setPercentage(nPercentage);
                return;
            }
        }
        CFG.lCreateScenario_TechnologyBContinents.get(nCivID).add(new Scenario_GameData_Technology(nContinentID, nPercentage));
    }
    
    protected static final int getCreateScenario_TechnologyLevelsByContinents_Continent(final int nCivID, final int nContinentID) {
        try {
            for (int i = 0; i < CFG.lCreateScenario_TechnologyBContinents.get(nCivID).size(); ++i) {
                if (nContinentID == CFG.lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getContinentID()) {
                    return CFG.lCreateScenario_TechnologyBContinents.get(nCivID).get(i).getPercentage();
                }
            }
            return 100;
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
            return 100;
        }
    }
    
    protected static final void addUndoAssignProvinces(final int iProvinceID, final int iCivID) {
        if (CFG.lCreateScenario_UndoAssignProvincesCivID.size() > 499) {
            CFG.lCreateScenario_UndoAssignProvincesCivID.remove(0);
        }
        CFG.lCreateScenario_UndoAssignProvincesCivID.add(new Undo_AssignProvinceCiv(iProvinceID, iCivID));
        CFG.menuManager.setCreate_Scenario_Assign_UndoButton(true);
    }
    
    protected static void removeUndoAssignProvinces() {
        if (CFG.lCreateScenario_UndoAssignProvincesCivID.size() > 0) {
            CFG.lCreateScenario_UndoAssignProvincesCivID.remove(CFG.lCreateScenario_UndoAssignProvincesCivID.size() - 1);
        }
        if (CFG.lCreateScenario_UndoAssignProvincesCivID.size() == 0) {
            CFG.menuManager.setCreate_Scenario_Assign_UndoButton(false);
        }
    }
    
    protected static final boolean canFormACiv(final int nCivID, final String nCivTag, final boolean bDisposeData) {
        if (!doesNotExists_FormableCiv(nCivTag)) {
            return false;
        }
        if (!CFG.game.isAtPeace(nCivID)) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getMoney() < 1000L) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getDiplomacyPoints() < 24) {
            return false;
        }
        if (CFG.game.getCiv(nCivID).getCivID() != CFG.game.getCiv(nCivID).getPuppetOfCivID()) {
            return false;
        }
        if (bDisposeData) {
            loadFormableCiv_GameData(nCivTag);
        }
        if (!ownAllProvinces_FormableCiv(nCivID)) {
            if (bDisposeData) {
                CFG.formableCivs_GameData = null;
            }
            return false;
        }
        if (bDisposeData) {
            CFG.formableCivs_GameData = null;
        }
        return true;
    }
    
    protected static final void createUnion(int nCivA, int nCivB) {
        if (nCivA == nCivB || nCivA <= 0 || nCivB <= 0 || nCivA >= CFG.game.getCivsSize() || nCivB >= CFG.game.getCivsSize() || CFG.game.getCivsAtWar(nCivA, nCivB)) {
            return;
        }
        Gdx.app.log("AoC", "createUnion: 000000");
        if (!CFG.game.getCiv(nCivA).getControlledByPlayer()) {
            if (CFG.game.getCiv(nCivB).getControlledByPlayer() || CFG.game.getCiv(nCivA).getNumOfProvinces() < CFG.game.getCiv(nCivB).getNumOfProvinces()) {
                final int tempD = nCivA;
                nCivA = nCivB;
                nCivB = tempD;
            }
        }
        Gdx.app.log("AoC", "createUnion: 111111");
        final int i = 0;
        while (i < CFG.game.getCiv(nCivB).getNumOfProvinces()) {
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getCore().addNewCore(nCivA, Game_Calendar.TURN_ID);
            for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().getNationalitiesSize(); ++j) {
                if (CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().getCivID(j) == nCivB) {
                    CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().setPopulationOfCivID(nCivA, CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().getPopulationOfCivID(nCivA) + CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().getPopulationOfCivID(nCivB));
                    CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getPopulationData().setPopulationOfCivID(nCivB, 0);
                }
            }
            final int nProvID = CFG.game.getCiv(nCivB).getProvinceID(i);
            final int nArmyA = CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getArmyCivID(nCivA);
            final int nArmyB = CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getArmyCivID(nCivB);
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).updateArmy(nCivA, 0);
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).updateArmy(nCivB, 0);
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).setTrueOwnerOfProvince(nCivA);
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).setCivID(nCivA, false);
            CFG.game.getProvince(nProvID).updateArmy(nCivA, nArmyA + nArmyB);
        }
        Gdx.app.log("AoC", "createUnion: 2222");
        String nUnionTag = CFG.unionsManager.getUnionTag(CFG.game.getCiv(nCivA).getCivTag() + ";" + CFG.game.getCiv(nCivB).getCivTag());
        boolean generateFlag = false;
        if (nUnionTag.length() == 0) {
            nUnionTag = CFG.game.getCiv(nCivA).getCivTag() + ";" + CFG.game.getCiv(nCivB).getCivTag();
            generateFlag = true;
            CFG.game.getCiv(nCivA).setR((int)(CFG.game.getCiv(nCivA).getR() / 2.0f + CFG.game.getCiv(nCivB).getR() / 2.0f));
            CFG.game.getCiv(nCivA).setG((int)(CFG.game.getCiv(nCivA).getG() / 2.0f + CFG.game.getCiv(nCivB).getG() / 2.0f));
            CFG.game.getCiv(nCivA).setB((int)(CFG.game.getCiv(nCivA).getB() / 2.0f + CFG.game.getCiv(nCivB).getB() / 2.0f));
            CFG.game.getCiv(nCivA).setCivTag(nUnionTag);
        }
        else {
            CFG.game.getCiv(nCivA).setCivTag(nUnionTag);
            CFG.palletManager.loadCivilizationStandardColor(nCivA);
        }
        Gdx.app.log("AoC", "createUnion: 3333");
        for (int k = 1; k < CFG.game.getCivsSize(); ++k) {
            if (CFG.game.getCiv(k).getPuppetOfCivID() == nCivB && nCivB != k) {
                CFG.game.getCiv(k).setPuppetOfCivID(nCivA);
            }
        }
        if (CFG.game.getActiveProvinceID() >= 0) {
            final int tD = CFG.game.getActiveProvinceID();
            CFG.game.setActiveProvinceID(-1);
            CFG.game.setActiveProvinceID(tD);
        }
        if (CFG.game.getCiv(nCivB).getAllianceID() > 0) {
            CFG.game.getAlliance(CFG.game.getCiv(nCivB).getAllianceID()).removeCivilization(nCivB);
            CFG.game.getCiv(nCivB).setAllianceID(0);
        }
        CFG.game.buildCivilizationRegions(nCivA);
        Gdx.app.log("AoC", "createUnion: 444");
        for (int k = 0; k < CFG.game.getCiv(nCivA).getNumOfProvinces(); ++k) {
            CFG.game.getProvince(CFG.game.getCiv(nCivA).getProvinceID(k)).setFromCivID(0);
        }
        for (int k = 0; k < CFG.game.getCiv(nCivB).getArmyInAnotherProvinceSize(); ++k) {
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getArmyInAnotherProvince(k)).updateArmy(nCivA, CFG.game.getProvince(CFG.game.getCiv(nCivB).getArmyInAnotherProvince(k)).getArmyCivID(nCivA) + CFG.game.getProvince(CFG.game.getCiv(nCivB).getArmyInAnotherProvince(k)).getArmyCivID(nCivB));
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getArmyInAnotherProvince(k)).updateArmy(nCivB, 0);
        }
        CFG.game.getCiv(nCivA).setNumOfUnits(0);
        CFG.game.getCiv(nCivB).setNumOfUnits(0);
        CFG.game.getCiv(nCivA).buildNumOfUnits();
        Gdx.app.log("AoC", "createUnion: 5555");
        if (CFG.game.getPlayerID_ByCivID(nCivB) >= 0) {
            CFG.game.removePlayer(CFG.game.getPlayerID_ByCivID(nCivB));
            CFG.game.getCiv(nCivB).setControlledByPlayer(false);
            CFG.PLAYER_TURNID = CFG.game.getPlayerID_ByCivID(nCivA);
        }
        Gdx.app.log("AoC", "createUnion: 6666");
        for (int k = 0; k < CFG.game.getCiv(nCivB).getMoveUnitsSize(); ++k) {
            CFG.game.getCiv(nCivA).newMove(CFG.game.getCiv(nCivB).getMoveUnits(k).getFromProvinceID(), CFG.game.getCiv(nCivB).getMoveUnits(k).getToProvinceID(), CFG.game.getCiv(nCivB).getMoveUnits(k).getNumOfUnits(), true);
        }
        for (int k = 0; k < CFG.game.getCiv(nCivB).getMoveUnitsPlunderSize(); ++k) {
            CFG.game.getCiv(nCivA).newPlunder(CFG.game.getCiv(nCivB).getMoveUnits_Plunder(k).getFromProvinceID(), CFG.game.getCiv(nCivB).getMoveUnits_Plunder(k).getNumOfUnits());
        }
        for (int k = 0; k < CFG.game.getCiv(nCivB).getRecruitArmySize(); ++k) {
            CFG.game.getCiv(nCivA).recruitArmy(CFG.game.getCiv(nCivB).getRecruitArmy(k).getProvinceID(), CFG.game.getCiv(nCivB).getRecruitArmy(k).getArmy());
        }
        for (int k = 0; k < CFG.game.getCiv(nCivB).getConstructionsSize(); ++k) {
            CFG.game.getCiv(nCivA).addNewConstruction(CFG.game.getCiv(nCivB).getConstruction(k));
        }
        Gdx.app.log("AoC", "createUnion: 7777");
        CFG.game.getCiv(nCivB).clearConstructions();
        CFG.game.getCiv(nCivB).clearMoveUnits();
        CFG.game.getCiv(nCivB).clearMoveUnits_Plunder();
        CFG.game.getCiv(nCivB).clearRegroupArmy();
        CFG.game.getCiv(nCivB).clearRecruitArmy();
        CFG.game.getCiv(nCivA).setMoney(CFG.game.getCiv(nCivA).getMoney() + CFG.game.getCiv(nCivB).getMoney());
        CFG.game.getCiv(nCivB).setMoney(0L);
        CFG.gameNewGame.updateFormableCivilizations(nCivA);
        CFG.gameNewGame.updateFormableCivilizations(nCivB);
        if (CFG.game.getCiv(nCivB).getCapitalProvinceID() >= 0) {
            for (int l = 0; l < CFG.game.getProvince(CFG.game.getCiv(nCivB).getCapitalProvinceID()).getCitiesSize(); ++l) {
                if (CFG.game.getProvince(CFG.game.getCiv(nCivB).getCapitalProvinceID()).getCity(l).getCityLevel() == getEditorCityLevel(0)) {
                    CFG.game.getProvince(CFG.game.getCiv(nCivB).getCapitalProvinceID()).getCity(l).setCityLevel(getEditorCityLevel(1));
                }
            }
            CFG.game.getProvince(CFG.game.getCiv(nCivB).getCapitalProvinceID()).setIsCapital(false);
        }
        Gdx.app.log("AoC", "createUnion: 8888");
        for (int k = 1; k < CFG.game.getCivsSize(); ++k) {
            if (k != nCivB && k != nCivA && CFG.game.getCiv(k).getNumOfProvinces() > 0) {
                if (CFG.game.getCivsAtWar(k, nCivB)) {
                    final int nWarID = CFG.game.getWarID(k, nCivB);
                    if (nWarID >= 0 && nWarID < CFG.game.getWarsSize()) {
                        if (CFG.game.getCivsAtWar(k, nCivA)) {
                            CFG.game.getWar(nWarID).updateAfterUnion(nCivA, nCivB);
                        }
                        else {
                            CFG.game.war_CheckDiplomacy(k, nCivA);
                            CFG.game.setCivRelation_OfCivB(k, nCivA, -100.0f);
                            CFG.game.setCivRelation_OfCivB(nCivA, k, -100.0f);
                            CFG.game.getWar(nWarID).updateAfterUnion(nCivA, nCivB);
                        }
                    }
                }
                else if (!CFG.game.getCivsAtWar(k, nCivA)) {
                    CFG.game.setCivRelation_OfCivB(nCivA, k, (CFG.game.getCivRelation_OfCivB(nCivA, k) + CFG.game.getCivRelation_OfCivB(nCivB, k)) / 2.0f);
                    CFG.game.setCivRelation_OfCivB(k, nCivA, (CFG.game.getCivRelation_OfCivB(k, nCivA) + CFG.game.getCivRelation_OfCivB(k, nCivB)) / 2.0f);
                }
            }
        }
        Gdx.app.log("AoC", "createUnion: 9999");
        if (!CFG.game.getCiv(nCivA).getControlledByPlayer()) {
            CFG.game.getCiv(nCivA).buildCivPersonality();
        }
        for (int k = 0; k < CFG.game.getCiv(nCivB).getLoansSize(); ++k) {
            CFG.game.getCiv(nCivA).addLoan(CFG.game.getCiv(nCivB).getLoan(k).iGoldPerTurn, CFG.game.getCiv(nCivB).getLoan(k).iTurnsLeft);
        }
        CFG.game.getCiv(nCivB).clearLoans();
        for (int k = CFG.game.getCiv(nCivB).getFestivalsSize() - 1; k >= 0; --k) {
            CFG.game.getCiv(nCivA).addFestival(CFG.game.getCiv(nCivB).getFestival(k));
            CFG.game.getCiv(nCivB).removeFestival(k);
        }
        for (int k = CFG.game.getCiv(nCivB).getAssimilatesSize() - 1; k >= 0; --k) {
            CFG.game.getCiv(nCivA).addAssimilate(CFG.game.getCiv(nCivB).getAssimilate(k));
            CFG.game.getCiv(nCivB).removeAssimilate(k);
        }
        for (int k = CFG.game.getCiv(nCivB).getInvestsSize() - 1; k >= 0; --k) {
            CFG.game.getCiv(nCivA).addInvest(CFG.game.getCiv(nCivB).getInvest(k));
            CFG.game.getCiv(nCivB).removeInvest(k);
        }
        if ((CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == nCivA || CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == nCivB) && CFG.FOG_OF_WAR > 0) {
            for (int k = 0; k < CFG.game.getProvincesSize(); ++k) {
                CFG.game.getProvince(k).updateDrawArmy();
            }
        }
        Gdx.app.log("AoC", "createUnion: 10");
        try {
            if (CFG.holyRomanEmpire_Manager.holyRomanEmpire.getIsEmperor(nCivB)) {
                CFG.holyRomanEmpire_Manager.holyRomanEmpire.setEmperor(nCivA);
            }
        }
        catch (NullPointerException ex) {
            exceptionStack(ex);
        }
        catch (IndexOutOfBoundsException ex2) {
            exceptionStack(ex2);
        }
        Gdx.app.log("AoC", "createUnion: 11");
        CFG.gameAction.buildRank_Score(nCivA);
        CFG.gameAction.buildRank_Score(nCivB);
        CFG.gameAction.buildRank_Positions();
        Gdx.app.log("AoC", "createUnion: 12");
        if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == nCivA || CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() == nCivB) {
            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
        }
        Gdx.app.log("AoC", "createUnion: 13");
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
            setActiveCivInfo(getActiveCivInfo());
        }
        Gdx.app.log("AoC", "createUnion: 14");
        if (CFG.gameAction.getActiveTurnState() == Game_Action.TurnStates.INPUT_ORDERS) {
            CFG.game.getCiv(nCivA).loadFlag();
        }
        else {
            CFG.unionFlagsToGenerate_Manager.addFlagToLoad(nCivA);
        }
        Gdx.app.log("AoC", "createUnion: 15");
        if (generateFlag) {
            for (int k = 0; k < CFG.game.getPlayersSize(); ++k) {
                if (CFG.game.getPlayer(k).getCivID() == nCivA || CFG.game.getPlayer(k).getCivID() == nCivB) {
                    CFG.unionFlagsToGenerate_Manager.lFlags.add(new UnionFlagsToGenerate());
                    final int tGenerateID = CFG.unionFlagsToGenerate_Manager.lFlags.size() - 1;
                    final String[] tempD2 = CFG.game.getCiv(CFG.game.getPlayer(k).getCivID()).getCivTag().split(";");
                    for (int m = 0; m < tempD2.length; ++m) {
                        CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).lTags.add(tempD2[m]);
                    }
                    CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).typeOfAction = UnionFlagsToGenerate_TypesOfAction.PLAYER_ID;
                    CFG.unionFlagsToGenerate_Manager.lFlags.get(tGenerateID).iID = CFG.game.getPlayer(k).getCivID();
                }
            }
        }
        else {
            for (int k = 0; k < CFG.game.getPlayersSize(); ++k) {
                if (CFG.game.getPlayer(k).getCivID() == nCivA || CFG.game.getPlayer(k).getCivID() == nCivB) {
                    CFG.game.getPlayer(k).loadPlayersFlag();
                }
            }
        }
        Gdx.app.log("AoC", "createUnion: 16");
        try {
            if (CFG.holyRomanEmpire_Manager.getHRE().getEmperor() == nCivB) {
                CFG.holyRomanEmpire_Manager.getHRE().addPrince(nCivA);
                CFG.holyRomanEmpire_Manager.getHRE().setEmperor(nCivA);
            }
        }
        catch (NullPointerException ex3) {}
        catch (IndexOutOfBoundsException ex4) {}
        if ((CFG.game.getCiv(nCivA).getControlledByPlayer() || CFG.game.getCiv(nCivB).getControlledByPlayer()) && isDesktop() && AoCGame.steamGame != null) {
            AoCGame.steamGame.uploadUnions();
        }
        CFG.historyManager.addHistoryLog(new HistoryLog_Union(nCivA));
        Gdx.app.log("AoC", "createUnion: END");
    }
    
    protected static final void formCiv(final int nCivID) {
        if (canFormACiv(nCivID, CFG.formableCivs_GameData.getFormableCivTag(), false)) {
            CFG.game.getCiv(nCivID).clearTagsCanForm();
            CFG.game.getCiv(nCivID).setCivTag(CFG.formableCivs_GameData.getFormableCivTag());
            CFG.game.getCiv(nCivID).setCivName(CFG.langManager.getCiv(CFG.game.getCiv(nCivID).getCivTag()));
            CFG.game.getCiv(nCivID).loadFlag();
            for (int i = 0; i < CFG.game.getCiv(nCivID).getCivRegionsSize(); ++i) {
                CFG.game.getCiv(nCivID).getCivRegion(i).buildScaleOfText();
            }
            if (CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getSeaProvince() && CFG.formableCivs_GameData.getCapitalProvinceID() != CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                if (CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
                    for (int k = 0; k < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCitiesSize(); ++k) {
                        if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCity(k).getCityLevel() == getEditorCityLevel(0)) {
                            CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCity(k).setCityLevel(getEditorCityLevel(1));
                        }
                    }
                    CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).setIsCapital(false);
                }
                CFG.game.getCiv(nCivID).setCapitalProvinceID(CFG.formableCivs_GameData.getCapitalProvinceID());
                CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).setIsCapital(true);
                if (CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
                    CFG.game.getCiv(nCivID).setCoreCapitalProvinceID(CFG.game.getCiv(nCivID).getCapitalProvinceID());
                    if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCitiesSize() > 0) {
                        CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCity(0).setCityLevel(getEditorCityLevel(0));
                    }
                }
            }
            CFG.game.getCiv(nCivID).updateCivilizationIdeology();
            CFG.game.getCiv(nCivID).setMoney(CFG.game.getCiv(nCivID).getMoney() - 1000L);
            CFG.game.getCiv(nCivID).setDiplomacyPoints(CFG.game.getCiv(nCivID).getDiplomacyPoints() - 24);
            try {
                try {
                    try {
                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.formableCivs_GameData.getFormableCivTag());
                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                        CFG.game.getCiv(nCivID).setR(tempCivData.getR());
                        CFG.game.getCiv(nCivID).setG(tempCivData.getG());
                        CFG.game.getCiv(nCivID).setB(tempCivData.getB());
                    }
                    catch (GdxRuntimeException e) {
                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()));
                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                        final int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(CFG.formableCivs_GameData.getFormableCivTag());
                        final Color tempColor = getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225f));
                        CFG.game.getCiv(nCivID).setR((int)(tempColor.r * 255.0f));
                        CFG.game.getCiv(nCivID).setG((int)(tempColor.g * 255.0f));
                        CFG.game.getCiv(nCivID).setB((int)(tempColor.b * 255.0f));
                    }
                }
                catch (GdxRuntimeException ex) {
                    try {
                        final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.formableCivs_GameData.getFormableCivTag());
                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                        CFG.game.getCiv(nCivID).setR(tempCivData.getR());
                        CFG.game.getCiv(nCivID).setG(tempCivData.getG());
                        CFG.game.getCiv(nCivID).setB(tempCivData.getB());
                    }
                    catch (GdxRuntimeException e2) {
                        try {
                            final FileHandle fileCiv = Gdx.files.local("game/civilizations/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()));
                            final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                            final int tempIdeologyID2 = CFG.ideologiesManager.getIdeologyID(CFG.formableCivs_GameData.getFormableCivTag());
                            final Color tempColor2 = getColorMixed(new Color(tempCivData.getR() / 255.0f, tempCivData.getG() / 255.0f, tempCivData.getB() / 255.0f, 0.775f), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID2).getColor().b, 0.225f));
                            CFG.game.getCiv(nCivID).setR((int)(tempColor2.r * 255.0f));
                            CFG.game.getCiv(nCivID).setG((int)(tempColor2.g * 255.0f));
                            CFG.game.getCiv(nCivID).setB((int)(tempColor2.b * 255.0f));
                        }
                        catch (GdxRuntimeException eee) {
                            try {
                                if (isAndroid()) {
                                    try {
                                        final FileHandle fileCiv = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()));
                                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                                        CFG.game.getCiv(nCivID).setR(tempCivData.getR());
                                        CFG.game.getCiv(nCivID).setG(tempCivData.getG());
                                        CFG.game.getCiv(nCivID).setB(tempCivData.getB());
                                    }
                                    catch (GdxRuntimeException erq) {
                                        final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()));
                                        final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                                        CFG.game.getCiv(nCivID).setR(tempCivData.getR());
                                        CFG.game.getCiv(nCivID).setG(tempCivData.getG());
                                        CFG.game.getCiv(nCivID).setB(tempCivData.getB());
                                    }
                                }
                                else {
                                    final FileHandle fileCiv = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()) + "/" + CFG.ideologiesManager.getRealTag(CFG.formableCivs_GameData.getFormableCivTag()));
                                    final Civilization_GameData3 tempCivData = (Civilization_GameData3)deserialize(fileCiv.readBytes());
                                    CFG.game.getCiv(nCivID).setR(tempCivData.getR());
                                    CFG.game.getCiv(nCivID).setG(tempCivData.getG());
                                    CFG.game.getCiv(nCivID).setB(tempCivData.getB());
                                }
                            }
                            catch (GdxRuntimeException ex2) {}
                        }
                    }
                }
            }
            catch (ClassNotFoundException e3) {
                if (CFG.LOGS) {
                    exceptionStack(e3);
                }
            }
            catch (IOException e4) {
                if (CFG.LOGS) {
                    exceptionStack(e4);
                }
            }
            if (CFG.game.getCiv(nCivID).getControlledByPlayer() && isDesktop() && AoCGame.steamGame != null) {
                AoCGame.steamGame.checkFormableAchievement(nCivID);
            }
            CFG.gameNewGame.updateFormableCivilizations(nCivID);
            for (int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).setFromCivID(0);
            }
        }
    }
    
    protected static final void loadFormableCiv_GameData(final String nCivTag) {
        try {
            try {
                final FileHandle file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "formable_civs/" + nCivTag);
                CFG.formableCivs_GameData = (FormableCivs_GameData)deserialize(file.readBytes());
            }
            catch (GdxRuntimeException ex) {
                final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "formable_civs/" + nCivTag);
                CFG.formableCivs_GameData = (FormableCivs_GameData)deserialize(file.readBytes());
            }
        }
        catch (ClassNotFoundException e) {
            if (CFG.LOGS) {
                exceptionStack(e);
            }
        }
        catch (IOException e2) {
            if (CFG.LOGS) {
                exceptionStack(e2);
            }
        }
    }
    
    protected static final boolean doesNotExists_FormableCiv(final String nCivTag) {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (nCivTag.equals(CFG.game.getCiv(i).getCivTag())) {
                return false;
            }
        }
        return true;
    }
    
    protected static final boolean ownAllProvinces_FormableCiv(final int nCivID) {
        for (int i = 0; i < CFG.formableCivs_GameData.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getWasteland() < 0 && CFG.game.getProvince(CFG.formableCivs_GameData.getProvinceID(i)).getCivID() != nCivID) {
                return false;
            }
        }
        return true;
    }
    
    protected static final boolean isInTheGame(final String nCivTag) {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (nCivTag.equals(CFG.game.getCiv(i).getCivTag())) {
                return true;
            }
        }
        return false;
    }
    
    protected static final boolean isInTheGame_Or_IsFormableCiv(final String nCivTag) {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (nCivTag.equals(CFG.game.getCiv(i).getCivTag())) {
                return true;
            }
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            for (int j = 0; j < CFG.game.getCiv(i).getTagsCanFormSize(); ++j) {
                if (nCivTag.equals(CFG.game.getCiv(i).getTagsCanForm(j))) {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected static final boolean isInFormableCivs(final String nCivTag) {
        if (CFG.formableCivs_GameData.getFormableCivTag() != null && CFG.formableCivs_GameData.getFormableCivTag().equals(nCivTag)) {
            return true;
        }
        for (int i = 0; i < CFG.formableCivs_GameData.getClaimantsSize(); ++i) {
            if (nCivTag.equals(CFG.formableCivs_GameData.getClaimant(i))) {
                return true;
            }
        }
        return false;
    }
    
    protected static final boolean isInLeaderCivs(final String nCivTag) {
        for (int i = 0; i < CFG.leader_GameData.getCivsSize(); ++i) {
            if (nCivTag.equals(CFG.leader_GameData.getCiv(i))) {
                return true;
            }
        }
        return false;
    }
    
    protected static final void addUndoWastelandProvince(final int iProvinceID) {
        if (CFG.lCreateScenario_UndoWastelandProvinces.size() > 99) {
            CFG.lCreateScenario_UndoWastelandProvinces.remove(0);
        }
        CFG.lCreateScenario_UndoWastelandProvinces.add(iProvinceID);
        if (CFG.menuManager.getInCreateScenario_Available_Provinces()) {
            CFG.menuManager.setCreate_Scenario_AvailableProvinces_UndoButton(true);
        }
        else if (CFG.menuManager.getInMapEditor_WastelandMaps_Edit()) {
            CFG.menuManager.setMapEditor_WastelandMaps_Edit_UndoButton(true);
        }
    }
    
    protected static void removeUndoWastelandProvince() {
        if (CFG.lCreateScenario_UndoWastelandProvinces.size() > 0) {
            CFG.lCreateScenario_UndoWastelandProvinces.remove(CFG.lCreateScenario_UndoWastelandProvinces.size() - 1);
        }
        if (CFG.lCreateScenario_UndoWastelandProvinces.size() == 0) {
            if (CFG.menuManager.getInCreateScenario_Available_Provinces()) {
                CFG.menuManager.setCreate_Scenario_AvailableProvinces_UndoButton(false);
            }
            else if (CFG.menuManager.getInMapEditor_WastelandMaps_Edit()) {
                CFG.menuManager.setMapEditor_WastelandMaps_Edit_UndoButton(false);
            }
        }
    }
    
    protected static final void updateNumOfAvailableProvinces() {
        CFG.iNumOfAvailableProvinces = (CFG.iNumOfWastelandProvinces = 0);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getSeaProvince()) {
                if (CFG.game.getProvince(i).getWasteland() >= 0) {
                    ++CFG.iNumOfWastelandProvinces;
                }
                else {
                    ++CFG.iNumOfAvailableProvinces;
                }
            }
        }
        CFG.glyphLayout.setText(CFG.fontMain, "" + CFG.iNumOfAvailableProvinces);
        CFG.iNumOfAvailableProvincesWidth = (int)CFG.glyphLayout.width;
        CFG.glyphLayout.setText(CFG.fontMain, "" + CFG.iNumOfWastelandProvinces);
        CFG.iNumOfWastelandProvincesWidth = (int)CFG.glyphLayout.width;
    }
    
    protected static final void resetManageDiplomacyIDs() {
        CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
        CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = -1;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = 1;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
    }
    
    protected static final void loadFontMain() {
        if (CFG.fontMain != null) {
            CFG.fontMain.dispose();
            CFG.fontMain = null;
        }
        String sFont = CFG.langManager.get("font");
        if (sFont.equals("font")) {
            sFont = "rbold.ttf";
        }
        CFG.loadedRobotoFont = sFont.equals("rbold.ttf");
        FreeTypeFontGenerator genarator = null;
        try {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/" + sFont));
        }
        catch (GdxRuntimeException ex) {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/rbold.ttf"));
        }
        final FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
        Gdx.app.log("AoC", CFG.langManager.get("charset"));
        params.characters = CFG.langManager.get("charset");
        params.size = Math.max(CFG.settingsManager.FONT_MAIN_SIZE, 6);
        params.color = Color.WHITE;
        params.minFilter = Texture.TextureFilter.Linear;
        params.magFilter = Texture.TextureFilter.Linear;
        CFG.fontMain = genarator.generateFont(params);
        genarator.dispose();
        CFG.glyphLayout.setText(CFG.fontMain, "Ay\u04cfdZOP38901ERLj");
        CFG.TEXT_HEIGHT = (int)CFG.glyphLayout.height;
        CFG.settingsManager.updateCitiesFontScale();
    }
    
    protected static final void loadFontArmy() {
        if (CFG.fontArmy != null) {
            CFG.fontArmy.dispose();
            CFG.fontArmy = null;
        }
        String sFont = CFG.langManager.get("fontArmy");
        if (sFont.equals("fontArmy")) {
            sFont = "rbold.ttf";
        }
        FreeTypeFontGenerator genaratorArmy = null;
        try {
            genaratorArmy = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/" + sFont));
        }
        catch (GdxRuntimeException ex) {
            genaratorArmy = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/rbold.ttf"));
        }
        final FreeTypeFontGenerator.FreeTypeFontParameter paramsArmy = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramsArmy.size = Math.max(CFG.settingsManager.FONT_ARMY_SIZE, 6);
        paramsArmy.color = Color.WHITE;
        paramsArmy.minFilter = Texture.TextureFilter.Linear;
        paramsArmy.magFilter = Texture.TextureFilter.Linear;
        paramsArmy.characters = "0123456789+-.,%?!";
        CFG.fontArmy = genaratorArmy.generateFont(paramsArmy);
        genaratorArmy.dispose();
        CFG.glyphLayout.setText(CFG.fontArmy, "-+1234567890");
        CFG.ARMY_HEIGHT = (int)CFG.glyphLayout.height;
    }
    
    protected static final void loadFontBorder() {
        if (CFG.fontBorder != null) {
            CFG.fontBorder.dispose();
            CFG.fontBorder = null;
        }
        String sFont = CFG.langManager.get("font2");
        if (sFont.equals("font2")) {
            sFont = "rbold.ttf";
        }
        FreeTypeFontGenerator genarator = null;
        try {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/" + sFont));
        }
        catch (GdxRuntimeException ex) {
            genarator = new FreeTypeFontGenerator(Gdx.files.internal("game/fonts/rbold.ttf"));
        }
        final FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
        params.characters = CFG.langManager.get("charset");
        params.size = CFG.settingsManager.FONT_BORDER_SIZE;
        params.color = new Color(CFG.settingsManager.civNamesFontColor.getR(), CFG.settingsManager.civNamesFontColor.getG(), CFG.settingsManager.civNamesFontColor.getB(), CFG.settingsManager.civNamesFontColor_ALPHA);
        params.minFilter = Texture.TextureFilter.Linear;
        params.magFilter = Texture.TextureFilter.Linear;
        params.borderColor = new Color(CFG.settingsManager.civNamesFontColorBorder.getR(), CFG.settingsManager.civNamesFontColorBorder.getG(), CFG.settingsManager.civNamesFontColorBorder.getB(), CFG.settingsManager.civNamesFontColorBorder_ALPHA);
        params.borderWidth = (float)CFG.settingsManager.FONT_BORDER_WIDTH_OF_BORDER;
        CFG.fontBorder = genarator.generateFont(params);
        genarator.dispose();
    }
    
    protected static final void drawText(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color) {
        try {
            CFG.fontMain.setColor(color);
            CFG.fontMain.draw(oSB, sText, (float)nPosX, (float)(-nPosY));
        }
        catch (NullPointerException ex) {}
        catch (IndexOutOfBoundsException ex2) {}
    }
    
    protected static final void drawTextBorder(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color) {
        try {
            CFG.fontBorder.setColor(color);
            CFG.fontBorder.draw(oSB, sText, (float)nPosX, (float)(-nPosY));
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
    }
    
    protected static final void drawTextWithShadow(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color) {
        try {
            CFG.fontMain.setColor(new Color(0.0f, 0.0f, 0.0f, 0.7f));
            CFG.fontMain.draw(oSB, sText, (float)(nPosX - 1), (float)(-nPosY - 1));
            CFG.fontMain.setColor(color);
            CFG.fontMain.draw(oSB, sText, (float)nPosX, (float)(-nPosY));
        }
        catch (NullPointerException ex) {}
        catch (IndexOutOfBoundsException ex2) {}
    }
    
    protected static final void drawTextWithShadowRotated(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color, final float rotate) {
        final Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
        try {
            final Matrix4 mx4Font = new Matrix4();
            mx4Font.rotate(new Vector3(0.0f, 0.0f, 1.0f), rotate);
            mx4Font.trn((float)nPosX, (float)(-nPosY), 0.0f);
            oSB.setTransformMatrix(mx4Font);
            CFG.fontMain.setColor(new Color(0.0f, 0.0f, 0.0f, 0.7f));
            CFG.fontMain.draw(oSB, sText, -1.0f, -1.0f);
            CFG.fontMain.setColor(color);
            CFG.fontMain.draw(oSB, sText, 0.0f, 0.0f);
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
        finally {
            oSB.setTransformMatrix(oldTransformMatrix);
        }
    }
    
    protected static final void drawTextRotated(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color, final float rotate) {
        final Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
        try {
            final Matrix4 mx4Font = new Matrix4();
            mx4Font.rotate(new Vector3(0.0f, 0.0f, 1.0f), rotate);
            mx4Font.trn((float)nPosX, (float)(-nPosY), 0.0f);
            oSB.setTransformMatrix(mx4Font);
            CFG.fontMain.setColor(color);
            CFG.fontMain.draw(oSB, sText, 0.0f, 0.0f);
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
        finally {
            oSB.setTransformMatrix(oldTransformMatrix);
        }
    }
    
    protected static final void drawTextRotatedBorder(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color, final float rotate) {
        final Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
        try {
            final Matrix4 mx4Font = new Matrix4();
            mx4Font.rotate(new Vector3(0.0f, 0.0f, 1.0f), rotate);
            mx4Font.trn((float)nPosX, (float)(-nPosY), 0.0f);
            oSB.setTransformMatrix(mx4Font);
            CFG.fontBorder.setColor(color);
            CFG.fontBorder.draw(oSB, sText, 0.0f, 0.0f);
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
        finally {
            oSB.setTransformMatrix(oldTransformMatrix);
        }
    }
    
    protected static final void drawArmyText(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color) {
        try {
            CFG.fontArmy.setColor(color);
            CFG.fontArmy.draw(oSB, sText, (float)nPosX, (float)(-nPosY));
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
    }
    
    protected static final void drawArmyText_WithShadow(final SpriteBatch oSB, final String sText, final int nPosX, final int nPosY, final Color color) {
        try {
            CFG.fontArmy.setColor(new Color(0.0f, 0.0f, 0.0f, 0.7f));
            CFG.fontArmy.draw(oSB, sText, (float)(nPosX - 1), (float)(-nPosY - 1));
            CFG.fontArmy.setColor(color);
            CFG.fontArmy.draw(oSB, sText, (float)nPosX, (float)(-nPosY));
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (IndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
    }
    
    protected static final int getDarker(final int iColor, final int iMod) {
        return Math.round((float)Math.max(0, iColor - iMod));
    }
    
    protected static final Color getDarker(final Color nColor, final int iMod, final float nAlpha) {
        return new Color((float)Math.round(Math.max(0.0f, nColor.r * 255.0f - iMod) / 255.0f), (float)Math.round(Math.max(0.0f, nColor.g * 255.0f - iMod) / 255.0f), (float)Math.round(Math.max(0.0f, nColor.b * 255.0f - iMod) / 255.0f), nAlpha);
    }
    
    protected static final float getColorStep(final int iOld, final int iNew, final int iColorStepID, final int numOfSteps) {
        return (iOld + ((iOld > iNew) ? ((iNew - iOld) * iColorStepID / (float)numOfSteps) : ((iNew - iOld) * iColorStepID / (float)numOfSteps))) / 255.0f;
    }
    
    protected static final Color getColorStep(final Color iOld, final Color iNew, final int iColorStepID, final int numOfSteps, final float fAlpha) {
        return new Color(iOld.r + ((iOld.r > iNew.r) ? ((iNew.r - iOld.r) * iColorStepID / numOfSteps) : ((iNew.r - iOld.r) * iColorStepID / numOfSteps)), iOld.g + ((iOld.g > iNew.g) ? ((iNew.g - iOld.g) * iColorStepID / numOfSteps) : ((iNew.g - iOld.g) * iColorStepID / numOfSteps)), iOld.b + ((iOld.b > iNew.b) ? ((iNew.b - iOld.b) * iColorStepID / numOfSteps) : ((iNew.b - iOld.b) * iColorStepID / numOfSteps)), fAlpha);
    }
    
    protected static final Color getColorStep_WithAlpha(final Color iOld, final Color iNew, final int iColorStepID, final int numOfSteps) {
        return new Color(iOld.r + ((iOld.r > iNew.r) ? ((iNew.r - iOld.r) * iColorStepID / numOfSteps) : ((iNew.r - iOld.r) * iColorStepID / numOfSteps)), iOld.g + ((iOld.g > iNew.g) ? ((iNew.g - iOld.g) * iColorStepID / numOfSteps) : ((iNew.g - iOld.g) * iColorStepID / numOfSteps)), iOld.b + ((iOld.b > iNew.b) ? ((iNew.b - iOld.b) * iColorStepID / numOfSteps) : ((iNew.b - iOld.b) * iColorStepID / numOfSteps)), iOld.a + ((iOld.a > iNew.a) ? ((iNew.a - iOld.a) * iColorStepID / numOfSteps) : ((iNew.a - iOld.a) * iColorStepID / numOfSteps)));
    }
    
    protected static final Color getColorMixed(final Color iOld, final Color iNew) {
        final float tA = 1.0f - (1.0f - iOld.a) * (1.0f - iNew.a);
        return new Color(iNew.r * iNew.a / tA + iOld.r * iOld.a * (1.0f - iNew.a) / tA, iNew.g * iNew.a / tA + iOld.g * iOld.a * (1.0f - iNew.a) / tA, iNew.b * iNew.a / tA + iOld.b * iOld.a * (1.0f - iNew.a) / tA, iOld.a);
    }
    
    protected static final float changeAnimationPos(final int animationStepID, float animationChangeViewPos, final boolean backAnimation, final int nWidth) {
        switch (animationStepID) {
            case 0:
            case 1:
            case 12: {
                animationChangeViewPos -= nWidth * 2.5f / 100.0f * (backAnimation ? -1 : 1);
                break;
            }
            case 2:
            case 3:
            case 10:
            case 11: {
                animationChangeViewPos -= nWidth * 5.0f / 100.0f * (backAnimation ? -1 : 1);
                break;
            }
            case 4:
            case 5:
            case 8:
            case 9: {
                animationChangeViewPos -= nWidth * 10.0f / 100.0f * (backAnimation ? -1 : 1);
                break;
            }
            case 6:
            case 7: {
                animationChangeViewPos -= nWidth * 15.0f / 100.0f * (backAnimation ? -1 : 1);
                break;
            }
            case 13: {
                animationChangeViewPos = (float)(-nWidth * (backAnimation ? -1 : 1));
                break;
            }
        }
        return animationChangeViewPos;
    }
    
    protected static final void showKeyboard() {
        showKeyboard(CFG.menuManager.getActiveMenuElementID());
    }
    
    protected static final void showKeyboard(final int nMenuElemenID) {
        showKeyboard(CFG.menuManager.getActiveSliderMenuID(), nMenuElemenID);
    }
    
    protected static final void showKeyboard(final int nActiveSliderMenuID, final int nMenuElemenID) {
        if (Keyboard.colorPickerMode || Keyboard.commandsMode) {
            Keyboard.colorPickerMode = false;
            Keyboard.commandsMode = false;
        }
        updateKeyboard_Actions();
        if (Keyboard.numbers) {
            Keyboard.numbers = false;
            CFG.menuManager.getKeyboard().actionClose();
        }
        CFG.menuManager.setKeyboardActiveSliderMenuID(nActiveSliderMenuID);
        CFG.menuManager.setKeyboardActiveMenuElementID(nMenuElemenID);
        CFG.keyboardMessage = CFG.menuManager.getActiveMenu().get(CFG.menuManager.getKeyboardActiveSliderMenuID()).getMenuElement(CFG.menuManager.getKeyboardActiveMenuElementID()).getText();
        CFG.menuManager.getKeyboard().setVisible(true);
    }
    
    protected static final void showKeyboard_ColorPickerRGB(final String nText) {
        if (!Keyboard.colorPickerMode) {
            Keyboard.colorPickerMode = true;
            Keyboard.commandsMode = false;
        }
        updateKeyboard_Actions();
        Keyboard.numbers = true;
        CFG.menuManager.getKeyboard().actionClose();
        CFG.keyboardMessage = nText;
        CFG.menuManager.getKeyboard().setVisible(true);
    }
    
    protected static final void showKeyboard_Commands() {
        if (!Keyboard.commandsMode) {
            Keyboard.commandsMode = true;
        }
        updateKeyboard_Actions();
        CFG.menuManager.setKeyboardActiveMenuElementID(CFG.menuManager.getActiveMenuElementID());
        CFG.keyboardMessage = "";
        CFG.menuManager.getKeyboard().setVisible(true);
    }
    
    protected static final void updateKeyboard_Actions() {
        if (Keyboard.colorPickerMode) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    CFG.menuManager.getColorPicker().RGBtoHSV((Keyboard.activeColor_RGB_ID == 0) ? getKeyboardMessage_RGB() : ((int)(CFG.menuManager.getColorPicker().getActiveColor().r * 255.0f)), (Keyboard.activeColor_RGB_ID == 1) ? getKeyboardMessage_RGB() : ((int)(CFG.menuManager.getColorPicker().getActiveColor().g * 255.0f)), (Keyboard.activeColor_RGB_ID == 2) ? getKeyboardMessage_RGB() : ((int)(CFG.menuManager.getColorPicker().getActiveColor().b * 255.0f)));
                    CFG.menuManager.getColorPicker().getColorPickerAction().update();
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 3) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                        if (CFG.keyboardMessage.length() == 3) {
                            CFG.keyboardMessage += 0;
                        }
                    }
                    CFG.keyboardSave.action();
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    try {
                        if (nChar.charAt(0) >= '0' && nChar.charAt(0) <= '9') {
                            if (CFG.keyboardMessage.length() > 2 && CFG.keyboardMessage.charAt(3) == '0') {
                                CFG.keyboardMessage = CFG.keyboardMessage.substring(0, 3) + nChar;
                            }
                            else {
                                CFG.keyboardMessage += nChar;
                            }
                            try {
                                if (CFG.keyboardMessage.length() > 2 && Integer.parseInt(CFG.keyboardMessage.substring(3, CFG.keyboardMessage.length())) > 255) {
                                    CFG.keyboardMessage = CFG.keyboardMessage.substring(0, 3) + "255";
                                }
                            }
                            catch (IllegalArgumentException ex2) {}
                            CFG.keyboardSave.action();
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {
                        CFG.keyboardMessage += nChar;
                    }
                }
            };
        }
        else if (Keyboard.commandsMode) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    Commands.execute(CFG.keyboardMessage);
                    CFG.keyboardMessage = "";
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                }
            };
            updateKeyboard_DefaultWrite();
        }
        else if (Keyboard.changeCivilizationNameMode > 0 && CFG.menuManager.getInGameView()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.game.getCiv(Keyboard.changeCivilizationNameMode).setCivName(CFG.keyboardMessage);
                        CFG.game.setActiveProvinceID(CFG.game.getActiveProvinceID());
                        for (int i = 0; i < CFG.game.getCiv(Keyboard.changeCivilizationNameMode).getCivRegionsSize(); ++i) {
                            CFG.game.getCiv(Keyboard.changeCivilizationNameMode).getCivRegion(i).buildScaleOfText();
                        }
                        if (CFG.menuManager.getInGameView()) {
                            CFG.updateActiveCivInfo_InGame();
                        }
                        else if (CFG.menuManager.getInCreateNewGame()) {
                            CFG.updateActiveCivInfo_CreateNewGame();
                        }
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                }
            };
            updateKeyboard_DefaultWrite();
        }
        else if (Keyboard.changeProvinceNameMode > 0 && CFG.menuManager.getInGameView()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.game.getProvince(Keyboard.changeProvinceNameMode).setName(CFG.keyboardMessage);
                        CFG.game.setActiveProvinceID(Keyboard.changeProvinceNameMode);
                        try {
                            if (Keyboard.changeCityNameIDToo >= 0) {
                                CFG.game.getProvince(Keyboard.changeProvinceNameMode).getCity(Keyboard.changeCityNameIDToo).setCityName(CFG.keyboardMessage);
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                }
            };
            updateKeyboard_DefaultWrite();
        }
        else if (CFG.menuManager.getInCreateScenario_Civilizations_Select()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Civilizations_SelectList();
                        CFG.menuManager.getCreateScenario_Civilizations_SelectAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Cores_AddCore()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCore_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCore_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Cores_AddCiv()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Cores_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Cores_AddCiv_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInUnions_AddCiv()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildUnions_AddCiv_List();
                        CFG.menuManager.getUnions_AddCiv_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateVassal_Select()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateVassal_SelectList();
                        CFG.menuManager.getCreateVassal_SelectAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_FormableCivs_SelectFormable()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInGameCivs()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildGameCivs_SelectList();
                        CFG.menuManager.getGameCivs_SelectAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_FormableCivs()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs();
                        CFG.menuManager.getMapEditor_FormableCivs_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInLeaders()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeaders();
                        CFG.menuManager.getLeaders_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInMapEditor_FormableCivs_SelectClaimant()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildMapEditor_FormableCivs_SelectClaimantList();
                        CFG.menuManager.getMapEditor_FormableCivs_SelectClaimantAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInLeader_Edit_SelectCivs()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildLeader_Edit_SelectCivs_List();
                        CFG.menuManager.getLeaders_SelectCivs_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInRandomGame_Civilizations_Select()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildRandomGame_Civilizations_SelectList();
                        CFG.menuManager.getRandomGame_Civilizations_SelectAlphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Events_SelectCiv()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_SelectCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateScenario_Events_AddCiv()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_AddCiv_Alphabet();
                    }
                }
            };
            CFG.keyboardWrite = new Keyboard_Action_Write() {
                @Override
                public void action(final String nChar) {
                    CFG.keyboardMessage += nChar;
                    if (CFG.keyboardMessage.length() > 0) {
                        CFG.sSearch = CFG.keyboardMessage;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_AddCiv_Alphabet();
                    }
                    else {
                        CFG.sSearch = null;
                        CFG.menuManager.rebuildCreateScenario_Events_AddCiv_List();
                        CFG.menuManager.getCreateScenario_Events_SelectCiv_Alphabet();
                    }
                }
            };
        }
        else if (CFG.menuManager.getInCreateCity()) {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    CFG.menuManager.getActiveMenu().get(CFG.menuManager.getKeyboardActiveSliderMenuID()).getMenuElement(CFG.menuManager.getKeyboardActiveMenuElementID()).setText(CFG.keyboardMessage);
                    CFG.editorCity.setCityName(CFG.keyboardMessage);
                    CFG.menuManager.getCreateCity_UpdateSaveButton();
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                    CFG.keyboardSave.action();
                    CFG.menuManager.getCreateCity_UpdateSaveButton();
                }
            };
            updateKeyboard_DefaultWrite();
        }
        else {
            CFG.keyboardSave = new Keyboard_Action() {
                @Override
                public void action() {
                    CFG.menuManager.getActiveMenu().get(CFG.menuManager.getKeyboardActiveSliderMenuID()).getMenuElement(CFG.menuManager.getKeyboardActiveMenuElementID()).setText(CFG.keyboardMessage);
                }
            };
            CFG.keyboardDelete = new Keyboard_Action() {
                @Override
                public void action() {
                    if (CFG.keyboardMessage.length() > 1) {
                        CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                    }
                    else {
                        CFG.keyboardMessage = "";
                    }
                }
            };
            updateKeyboard_DefaultWrite();
        }
    }
    
    private static final void updateKeyboard_DefaultWrite() {
        CFG.keyboardWrite = new Keyboard_Action_Write() {
            @Override
            public void action(final String nChar) {
                CFG.keyboardMessage += nChar;
            }
        };
    }
    
    private static final int getKeyboardMessage_RGB() {
        try {
            int nRGB = Integer.parseInt(CFG.keyboardMessage.substring(3, CFG.keyboardMessage.length()));
            if (nRGB > 255) {
                nRGB = 255;
            }
            else if (nRGB < 0) {
                nRGB = 0;
            }
            return nRGB;
        }
        catch (IllegalArgumentException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        catch (StringIndexOutOfBoundsException ex2) {
            if (CFG.LOGS) {
                exceptionStack(ex2);
            }
        }
        return 0;
    }
    
    protected static final void drawRect(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY, nWidth, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + 1, 1, nHeight - 2);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + nWidth, nPosY, 1, nHeight);
    }
    
    protected static final void drawRect_InfoBox_Right_Title(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.375f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, false, false);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.7f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY + nHeight - nHeight / 5 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
        oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, nWidth, 1, true, false);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + nHeight - 2 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawRect_InfoBox_Left_Title(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.7f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, false, false);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.375f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY + nHeight - nHeight / 5 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
        oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, false, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.55f);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, nWidth, 1, true, false);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + nHeight - 2 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, 1, true, false);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawRect_InfoBox_Left(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.375f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, false, false);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.475f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY + nHeight - nHeight / 5 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.475f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY + 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), 1, nHeight - 2);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.175f));
        drawRect(oSB, nPosX - 1, nPosY - 2, nWidth + 1, nHeight + 2);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawRect_InfoBox_Right(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth, nHeight);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.475f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, false, false);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.375f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 2, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 2, nHeight, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY + nHeight - nHeight / 5 - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nHeight / 5, false, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.475f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY + nHeight - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth, 1, true, false);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + nWidth - 1, nPosY + 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), 1, nHeight - 2);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.175f));
        drawRect(oSB, nPosX - 1, nPosY - 2, nWidth + 1, nHeight + 2);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawRect_NewGameBox_EDGE(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.new_game_top_edge).getHeight(), nWidth - ImageManager.getImage(Images.new_game_top_edge).getWidth(), nHeight - ImageManager.getImage(Images.new_game_top_edge).getHeight());
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.new_game_top_edge).getWidth(), nPosY - ImageManager.getImage(Images.new_game_top_edge).getHeight(), ImageManager.getImage(Images.new_game_top_edge).getWidth(), nHeight - ImageManager.getImage(Images.new_game_top_edge).getHeight(), true, false);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.new_game_top_edge).getHeight() * 2, nWidth - ImageManager.getImage(Images.new_game_top_edge).getWidth(), ImageManager.getImage(Images.new_game_top_edge).getHeight(), false, true);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.new_game_top_edge).getWidth(), nPosY + nHeight - ImageManager.getImage(Images.new_game_top_edge).getHeight() * 2, ImageManager.getImage(Images.new_game_top_edge).getWidth(), ImageManager.getImage(Images.new_game_top_edge).getHeight(), true, true);
    }
    
    protected static final void drawRect_NewGameBox(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        ImageManager.getImage(Images.new_game_box).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.new_game_box).getHeight(), nWidth - ImageManager.getImage(Images.new_game_box).getWidth(), nHeight - ImageManager.getImage(Images.new_game_box).getHeight());
        ImageManager.getImage(Images.new_game_box).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.new_game_box).getWidth(), nPosY - ImageManager.getImage(Images.new_game_box).getHeight(), ImageManager.getImage(Images.new_game_box).getWidth(), nHeight - ImageManager.getImage(Images.new_game_box).getHeight(), true);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.new_game_box).getHeight() - ImageManager.getImage(Images.new_game_box).getHeight(), nWidth - ImageManager.getImage(Images.new_game_box).getWidth(), ImageManager.getImage(Images.new_game_box).getHeight(), false, true);
        ImageManager.getImage(Images.new_game_box).draw(oSB, nPosX + nWidth - ImageManager.getImage(Images.new_game_box).getWidth(), nPosY + nHeight - ImageManager.getImage(Images.new_game_box).getHeight(), true, true);
    }
    
    protected static final void drawEditorTitle_Edge_R(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, true);
        oSB.setColor(new Color(0.025f, 0.03f, 0.092f, 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, iHeight - 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorTitle_Edge_R_Reflected(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, true);
        oSB.setColor(new Color(0.025f, 0.03f, 0.092f, 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, iHeight - 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorTitle_Edge_LR(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), ImageManager.getImage(Images.editor_top).getWidth(), iHeight + 1, false, true);
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX + ImageManager.getImage(Images.editor_top).getWidth(), nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth - ImageManager.getImage(Images.editor_top).getWidth(), iHeight + 1, true, true);
        oSB.setColor(new Color(0.025f, 0.03f, 0.092f, 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, iHeight - 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorTitle_Bot_Edge_LR(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), ImageManager.getImage(Images.editor_top).getWidth(), iHeight + 1, false, false);
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX + ImageManager.getImage(Images.editor_top).getWidth(), nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth - ImageManager.getImage(Images.editor_top).getWidth(), iHeight + 1, true, false);
        oSB.setColor(new Color(0.025f, 0.03f, 0.092f, 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.line_32_off1).getHeight() + 2, iWidth, iHeight - 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), iWidth, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorButtons_Bot_Edge_R(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - 1 - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, false);
        ImageManager.getImage(Images.editor_top_line).draw2(oSB, nPosX + iWidth - 1, nPosY - 2, ImageManager.getImage(Images.editor_top_line).getWidth(), iHeight + 1, false, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), iWidth - CFG.PADDING, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorButtons_Bot_Edge_R_Reflected(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - 1 - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, false);
        ImageManager.getImage(Images.editor_top_line).draw2(oSB, nPosX - 1, nPosY - 2, ImageManager.getImage(Images.editor_top_line).getWidth(), iHeight + 1, true, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.75f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + CFG.PADDING, nPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), iWidth - CFG.PADDING, 1, true, false);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void drawEditorButtons_Top_Edge_R(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, true, true);
        ImageManager.getImage(Images.editor_top_line).draw2(oSB, nPosX + iWidth - 1, nPosY - ImageManager.getImage(Images.editor_top_line).getHeight(), ImageManager.getImage(Images.editor_top_line).getWidth(), iHeight + 1, false, true);
    }
    
    protected static final void drawEditorButtons_Top_Edge_R_Reflected(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        ImageManager.getImage(Images.editor_top).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.editor_top).getHeight(), iWidth, iHeight + 1, false, true);
        ImageManager.getImage(Images.editor_top_line).draw2(oSB, nPosX - 1, nPosY - ImageManager.getImage(Images.editor_top_line).getHeight(), ImageManager.getImage(Images.editor_top_line).getWidth(), iHeight + 1, true, true);
    }
    
    protected static final void drawBG_WithGradient(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iWidth, final int iHeight) {
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.45f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), iWidth, iHeight);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.32f));
        ImageManager.getImage(Images.patt2).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.patt2).getHeight(), iWidth, iHeight);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.75f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), iWidth, iHeight / 4);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight() + iHeight - iHeight / 4, iWidth, iHeight, false, true);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), iWidth, 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), iWidth, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight() - 1, iWidth, 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, nPosX, nPosY + iHeight - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + 1, iWidth, 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected static final void setDialogType(final Dialog nDialogType) {
        CFG.dialogType = nDialogType;
        CFG.menuManager.getDialogMenu().getMenuElement(1).setClickable(true);
        CFG.menuManager.getDialogMenu().getMenuElement(2).setClickable(true);
        try {
            switch (CFG.dialogType) {
                case EXIT_GAME: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("ExitTheGame"));
                    break;
                }
                case SELECT_CIVILIZATION: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("PlayAs") + " " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName() + "?");
                    break;
                }
                case PAUSE_GAME: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + " " + CFG.langManager.get("ExitToMainMenu") + "?");
                    break;
                }
                case CREATE_RANDOM_GAME_EXIT_MAIN_MENU: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + " " + CFG.langManager.get("ExitToMainMenu") + "?");
                    break;
                }
                case PEACE_TREATY_BACK_ARE_YOU_SURE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Back") + "? " + CFG.langManager.get("AreYouSure"));
                    break;
                }
                case SEND_DEMANDS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SendDemands") + "?");
                    break;
                }
                case PEACE_TREARY_ACCEPT: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AcceptOffer") + "?");
                    break;
                }
                case PEACE_TREARY_REFUSE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Refuse") + "?");
                    break;
                }
                case ABADON: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AbandonProvince") + "? " + CFG.game.getProvince(Menu_InGame_Abadon.iProvinceID).getName());
                    break;
                }
                case COLONIZE_PROVINCE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Colonize") + "?");
                    break;
                }
                case END_GAME_SPECTACTOR: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SpectatorMode") + "?");
                    break;
                }
                case END_GAME_EXIT_MAIN_MENU: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("ExitToMainMenu") + "?");
                    break;
                }
                case END_GAME_ONE_MORE_TURN: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("JustOneMoreTurnIPromise") + "?");
                    break;
                }
                case CONTINUE_AFTER_END_GAME: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Back") + "?");
                    break;
                }
                case EXIT_CREATOR: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("ExitScenarioEditor") + "?");
                    break;
                }
                case PEACE_TREATY_TAKE_ALL: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).getCivName() + ". " + CFG.langManager.get("TakeAll") + "?");
                    break;
                }
                case CREATE_SCENARIO_REMOVE_CIVILIZATION: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + " " + CFG.game.getCiv(CFG.game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID()).getCivName() + "?");
                    break;
                }
                case CREATE_SCENARIO_ASSIGN_CIVILIZATION: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Select") + " " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName() + "?");
                    break;
                }
                case TRADE_REQUEST_SELECT_CIV: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Select") + " " + CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID()).getCivName() + "?");
                    break;
                }
                case SAVE_SCENARIO: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SaveScenario") + "?");
                    break;
                }
                case CREATE_SCENARIO_REMOVE_EVENT: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + "? " + CFG.eventsManager.getEvent(CFG.eventsManager.iCreateEvent_EditEventID) + "?");
                    break;
                }
                case CONFIRM_LANGUAGE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Language") + ": " + CFG.langManager.get("LANGUAGENAME") + "?");
                    break;
                }
                case CREATE_SCENARIO_EVENTS_EDIT_BACK: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Back") + "?");
                    break;
                }
                case CREATE_SCENARIO_EVENTS_EDIT_SAVE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SaveEvent") + "?");
                    break;
                }
                case SURRENDER: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Surrender") + "? " + CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName());
                    break;
                }
                case FORM_A_CIV: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("FormX", CFG.langManager.getCiv(CFG.formableCivs_GameData.getFormableCivTag())) + "?");
                    break;
                }
                case DESELET_ALL_SELECTED_PROVINCES:
                case DESELET_ALL_SELECTED_PROVINCES_CREATE_A_VASSAL:
                case DESELET_ALL_SELECTED_PROVINCES_CREATE_HOLY_ROMAN_EMPIRE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("DeselectAll") + "?");
                    break;
                }
                case NO_ORDERS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("NoOrders"));
                    break;
                }
                case REVERSE_WASTELAND: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Reverse") + "?");
                    break;
                }
                case CONFIRM_END_TURN: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SumbitOrders"));
                    break;
                }
                case START_TUTORIAL: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("StartTheTutorial"));
                    break;
                }
                case REMOVE_RANDOM_ALLIANCES_NAMES_BUNDLE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + "?");
                    break;
                }
                case REMOVE_TRADE_ZONE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + "?");
                    break;
                }
                case SAVE_THE_GAME:
                case SAVE_THE_GAME_OPTIONS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("SaveTheGame") + "?");
                    break;
                }
                case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST:
                case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST2: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AllNotSavedProgressFromLastGameWillBeLostContinue"));
                    break;
                }
                case GO_TO_WIKI: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Open") + " " + getWikiInormationsLink(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) + "?");
                    break;
                }
                case GO_TO_WIKI_SCENARIO: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Open") + " " + "https://en.wikipedia.org/wiki/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + "?");
                    break;
                }
                case GO_TO_LINK: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Open") + " " + CFG.GO_TO_LINK + "?");
                    break;
                }
                case RELEASE_A_VASSAL: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("ReleaseAVassal") + "?");
                    break;
                }
                case SHUFFLE_CIVILIZATIONS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("ShuffleCivilizations") + "?");
                    break;
                }
                case GENERATE_SUGGESTED_OWNERS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("GenerateSuggestedCivilizations") + "?");
                    break;
                }
                case GENERATE_PRE_DEFINED_BORDERS: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("GeneratePreDefinedBorders") + "?");
                    break;
                }
                case GENERATE_SEA_ROUTES: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("GenerateSeaRoutes") + "?");
                    break;
                }
                case MAP_EDITOR_WASTELANDMAPS_WORLD_FILL: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + "?");
                    break;
                }
                case DELETE_SAVEDGAME: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("DeleteSavedGame"));
                    break;
                }
                case MAP_EDITOR_SEA_ARMY_BOXES_ROMVE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + " " + (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 + 1) + "?");
                    break;
                }
                case REMOVE_PRINCE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + " " + CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID)).getCivName() + "?");
                    break;
                }
                case CONVERT_ARMY_POSITION_TO_ANOTHER_SCALE:
                case CONVERT_PORT_POSITION_TO_ANOTHER_SCALE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("AreYouSure") + "? " + CFG.langManager.get("Scale") + " " + CFG.map.getMapScale(CFG.map.getActiveMapID()) + " -> " + CFG.langManager.get("Scale") + " " + CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 + "?");
                    break;
                }
                case MANAGE_DIPLOMACY_REMOVE_CIVILIZATION_FROM_ALLIANCE: {
                    CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + " " + CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getCivName() + "?");
                    break;
                }
                case REMOVE_CITY: {
                    final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
                    try {
                        CFG.editorCity = (City)deserialize(fileData.readBytes());
                        CFG.menuManager.getDialogMenu().getMenuElement(3).setText(CFG.langManager.get("Remove") + " " + CFG.editorCity.getCityName() + "?");
                    }
                    catch (ClassNotFoundException ex2) {}
                    catch (IOException ex3) {}
                    break;
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {
            exceptionStack(ex);
        }
        CFG.menuManager.getDialogMenu().setVisible(true);
    }
    
    protected static final void dialog_True() {
        MenuElement_Hover_v2.resetAnimation();
        try {
            switch (CFG.dialogType) {
                case EXIT_GAME: {
                    System.exit(0);
                }
                case SELECT_CIVILIZATION: {
                    if (CFG.game.getPlayer(CFG.iSelectCivilizationPlayerID).getCivID() > 0) {
                        CFG.game.disableDrawCivilizationRegions(CFG.game.getPlayer(CFG.iSelectCivilizationPlayerID).getCivID());
                    }
                    CFG.game.getPlayer(CFG.iSelectCivilizationPlayerID).setCivID(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
                    CFG.game.enableDrawCivilizationRegions(CFG.game.getPlayer(CFG.iSelectCivilizationPlayerID).getCivID(), 0);
                    CFG.menuManager.setViewID(Menu.eNEWGAME_PLAYERS);
                    CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(CFG.game.getPlayer(CFG.iSelectCivilizationPlayerID).getCivID()).getCapitalProvinceID());
                    CFG.game.setActiveProvinceID(-1);
                }
                case SEND_DEMANDS: {
                    DiplomacyManager.sendPeaceTreaty(CFG.game.getWar(CFG.peaceTreatyData.peaceTreatyGameData.iWarID).getIsAggressor(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.peaceTreatyData.peaceTreatyGameData);
                    Menu_PeaceTreaty.backToInGame();
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                    if (CFG.menuManager.getVisibleInGame_WarDetails()) {
                        CFG.menuManager.setVisibleInGame_WarDetails(false);
                    }
                    CFG.toast.setInView(CFG.langManager.get("Sent") + "!", CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                    CFG.toast.setTimeInView(4500);
                }
                case PEACE_TREARY_ACCEPT: {
                    DiplomacyManager.acceptPeaceTreaty(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.sRespondToPeaceTreatyID);
                    Menu_PeaceTreaty_Response.backToInGame();
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                }
                case PEACE_TREARY_REFUSE: {
                    DiplomacyManager.declinePeaceTreaty(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.sRespondToPeaceTreatyID);
                    Menu_PeaceTreaty_Response.backToInGame();
                    CFG.toast.setInView(CFG.langManager.get("Refused"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                }
                case ABADON: {
                    if (CFG.gameAction.abadonProvince(Menu_InGame_Abadon.iProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                        CFG.toast.setInView(CFG.langManager.get("Abandoned") + "!", CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                        CFG.toast.setTimeInView(4500);
                        CFG.game.setActiveProvinceID(-1);
                        CFG.game.setActiveProvinceID(Menu_InGame_Abadon.iProvinceID);
                        if (CFG.menuManager.getInGame_ProvinceBuild_Visible()) {
                            CFG.menuManager.setVisible_InGame_ProvinceBuild(false, false);
                        }
                        CFG.gameAction.buildRank_Score(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        CFG.game.buildCivilizationRegions(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    }
                    updateActiveCivInfo_InGame();
                    CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    CFG.menuManager.setVisibleInGame_SendMessage(false);
                }
                case PAUSE_GAME: {
                    CFG.map.getMapScale().setNewCurrentScaleByButton2(0.175f);
                    CFG.menuManager.setViewID(Menu.eGAMES);
                    CFG.menuManager.setOrderOfMenu_Games();
                    CFG.map.getMapBG().updateWorldMap_Shaders();
                    CFG.viewsManager.disableAllViews();
                    CFG.tutorialManager.updateDrawTutorial(false);
                }
                case CREATE_RANDOM_GAME_EXIT_MAIN_MENU: {
                    Menu_RandomGame.backToGames();
                }
                case END_GAME_SPECTACTOR: {
                    try {
                        if (!CFG.SPECTATOR_MODE) {
                            int tNumOfPlayersInGame = 0;
                            for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                                if (CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0 && i != CFG.PLAYER_TURNID) {
                                    ++tNumOfPlayersInGame;
                                }
                            }
                            if (tNumOfPlayersInGame == 0) {
                                CFG.startTheGameData = new Start_The_Game_Data(true);
                                Menu_StartTheGame_Reverse.END_GAME_MODE = false;
                                CFG.menuManager.setViewID(Menu.eEND_THE_GAME);
                            }
                            else {
                                Menu_InGame_EndOfGame.clickBack();
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {
                        exceptionStack(ex);
                    }
                    catch (NullPointerException ex2) {
                        exceptionStack(ex2);
                    }
                }
                case END_GAME_EXIT_MAIN_MENU: {
                    CFG.startTheGameData = new Start_The_Game_Data(true);
                    Menu_StartTheGame_Reverse.END_GAME_MODE = true;
                    CFG.menuManager.setViewID(Menu.eEND_THE_GAME);
                }
                case END_GAME_ONE_MORE_TURN: {
                    Menu_InGame_EndOfGame.clickBack();
                }
                case EXIT_CREATOR: {
                    CFG.game.setActiveProvinceID(-1);
                    CFG.menuManager.setViewID(Menu.eEDITOR_SCENARIOS);
                    CFG.map.getMapCoordinates().centerToRandomMapPosition();
                    Menu_CreateScenario_Settings.disposePreview();
                }
                case COLONIZE_PROVINCE: {
                    final int nProvID = CFG.game.getActiveProvinceID();
                    if (DiplomacyManager.colonizeWastelandProvince(nProvID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                        CFG.menuManager.rebuildMenu_InGame_CityHaveBeenFounded(nProvID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    }
                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                    CFG.game.buildCivilizationRegions(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    CFG.soundsManager.playSound(SoundsManager.SOUND_MOVE_ARMY2);
                    CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                }
                case PEACE_TREATY_TAKE_ALL: {
                    for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.size(); ++j) {
                        if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).iCivID == CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID) {
                            for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).lProvincesLost.size(); ++k) {
                                if (CFG.peaceTreatyData.drawProvinceOwners.get(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).lProvincesLost.get(k)).isTaken < 0 && (CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).lProvincesLost.get(k)).getCivID() == CFG.peaceTreatyData.iBrushCivID || CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).lProvincesLost.get(k)).getTrueOwnerOfProvince() == CFG.peaceTreatyData.iBrushCivID)) {
                                    CFG.peaceTreatyData.takeProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Defenders.get(j).lProvincesLost.get(k), CFG.peaceTreatyData.iBrushCivID, CFG.game.getPlayer(CFG.peaceTreatyData.iPlayerTurnID).getCivID());
                                }
                            }
                            return;
                        }
                    }
                    for (int j = 0; j < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.size(); ++j) {
                        if (CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).iCivID == CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID) {
                            for (int k = 0; k < CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).lProvincesLost.size(); ++k) {
                                if (CFG.peaceTreatyData.drawProvinceOwners.get(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).lProvincesLost.get(k)).isTaken < 0 && (CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).lProvincesLost.get(k)).getCivID() == CFG.peaceTreatyData.iBrushCivID || CFG.game.getProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).lProvincesLost.get(k)).getTrueOwnerOfProvince() == CFG.peaceTreatyData.iBrushCivID)) {
                                    CFG.peaceTreatyData.takeProvince(CFG.peaceTreatyData.peaceTreatyGameData.lCivsData_Aggressors.get(j).lProvincesLost.get(k), CFG.peaceTreatyData.iBrushCivID, CFG.game.getPlayer(CFG.peaceTreatyData.iPlayerTurnID).getCivID());
                                }
                            }
                            return;
                        }
                    }
                }
                case PEACE_TREATY_BACK_ARE_YOU_SURE: {
                    Menu_PeaceTreaty.backToInGame();
                }
                case CONTINUE_AFTER_END_GAME: {
                    Menu_Victory.clickBack();
                    CFG.gameAction.hideExtraViews();
                    CFG.menuManager.setVisible_InGame_EndOfGame(true);
                }
                case RELEASE_A_VASSAL: {
                    try {
                        final List<Integer> tempProvinces = new ArrayList<Integer>();
                        for (int i = 0; i < CFG.game.getSelectedProvinces().getProvincesSize(); ++i) {
                            tempProvinces.add(CFG.game.getSelectedProvinces().getProvince(i));
                        }
                        final int nVassalID = CFG.game.releaseAVasssal(CFG.createVassal_Data.sCivTag, tempProvinces, CFG.createVassal_Data.iCapitalProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), false);
                        if (nVassalID >= 0) {
                            CFG.menuManager.rebuildMenu_InGame_VassalReleased(nVassalID);
                        }
                        if (CFG.createVassal_Data.playAsVassal) {
                            int nCivID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setControlledByPlayer(false);
                            for (int l = 1; l < CFG.game.getCivsSize(); ++l) {
                                if (CFG.game.getCiv(l).getCivTag().equals(CFG.createVassal_Data.sCivTag)) {
                                    nCivID = l;
                                    break;
                                }
                            }
                            CFG.game.getPlayer(CFG.PLAYER_TURNID).setCivID(nCivID);
                            CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setControlledByPlayer(true);
                            CFG.game.getPlayer(CFG.PLAYER_TURNID).loadPlayersFlag();
                            CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        }
                        CFG.gameAction.buildFogOfWar(CFG.PLAYER_TURNID);
                        CFG.brushTool = false;
                        CFG.menuManager.setViewID(Menu.eINGAME);
                        Game_Render_Province.updateDrawProvinces();
                        CFG.map.getMapBG().updateWorldMap_Shaders();
                        CFG.createVassal_Data.dispose();
                        CFG.createVassal_Data = null;
                        CFG.viewsManager.setActiveViewID(CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE);
                        CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                        CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                        if (CFG.menuManager.getVisibleInGame_Tribute()) {
                            CFG.menuManager.rebuildInGame_Tribute();
                        }
                        if (isDesktop() && AoCGame.steamGame != null) {
                            AoCGame.steamGame.uploadVassals();
                        }
                    }
                    catch (IndexOutOfBoundsException ex5) {
                        CFG.viewsManager.setActiveViewID(CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE);
                        CFG.menuManager.updateInGame_TOP_All(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    }
                }
                case GO_TO_WIKI: {
                    wikiInormationsLink(CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
                }
                case GO_TO_WIKI_SCENARIO: {
                    try {
                        Gdx.net.openURI("https://en.wikipedia.org/wiki/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
                    }
                    catch (GdxRuntimeException ex3) {
                        CFG.toast.setInView(CFG.langManager.get("NoData"));
                    }
                }
                case GO_TO_LINK: {
                    try {
                        Gdx.net.openURI(CFG.GO_TO_LINK);
                    }
                    catch (GdxRuntimeException ex3) {
                        CFG.toast.setInView(CFG.langManager.get("NoData"));
                    }
                }
                case CREATE_SCENARIO_REMOVE_CIVILIZATION: {
                    CFG.toast.setInView(CFG.game.getCiv(CFG.game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID()).getCivName() + " - " + CFG.langManager.get("Removed"));
                    CFG.toast.setTimeInView(3000);
                    CFG.game.disableDrawCivilizationRegions(CFG.game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID());
                    CFG.game.createScenarioRemoveCivilization(CFG.game.getProvince(CFG.iCreateScenario_ActiveProvinceID).getCivID());
                    updateCreateScenario_Civilizations();
                    CFG.menuManager.rebuildCreateScenario_Civilizations_Suggest();
                    CFG.game.setActiveProvinceID(CFG.game.getActiveProvinceID());
                }
                case CREATE_SCENARIO_ASSIGN_CIVILIZATION: {
                    CFG.game.disableDrawCivilizationRegions(CFG.iCreateScenario_AssignProvinces_Civ);
                    CFG.iCreateScenario_AssignProvinces_Civ = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
                    CFG.game.enableDrawCivilizationRegions(CFG.iCreateScenario_AssignProvinces_Civ, 0);
                }
                case CONFIRM_LANGUAGE: {
                    CFG.menuManager.getInSelectLanguage_OnBackPressed();
                }
                case SURRENDER: {
                    CFG.menuManager.setVisible_InGame_Options(false);
                    CFG.menuManager.setViewID(Menu.eDEFEAT);
                    CFG.map.getMapBG().updateWorldMap_Shaders();
                }
                case START_TUTORIAL: {
                    if (SaveManager.gameCanBeContinued) {
                        CFG.game.setActiveProvinceID(-1);
                        CFG.RANDOM_FILL = false;
                        CFG.RANDOM_PLACMENT = false;
                        CFG.PLAYER_TURNID = 0;
                        CFG.game.getPlayer(0).initMetProvince(true);
                        CFG.game.loadScenario(false);
                        CFG.game.initPlayers();
                        SaveManager.gameCanBeContinued = false;
                        Menu_Games.clickNewGame();
                        CFG.menuManager.rebuildCivilizations_Info_Players();
                        Game_Render_Province.updateDrawProvinces();
                    }
                    CFG.FOG_OF_WAR = 1;
                    CFG.SPECTATOR_MODE = false;
                    CFG.game.initPlayers();
                    CFG.PLAYER_TURNID = 0;
                    if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(0).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) {
                        for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                            if (CFG.game.getCiv(j).getNumOfProvinces() > 0 && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(j).getIdeologyID()).CAN_BECOME_CIVILIZED < 0) {
                                CFG.game.getPlayer(0).setCivID(j);
                                break;
                            }
                        }
                    }
                    if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).getLevelOfPort() >= 0) {
                        CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).setLevelOfPort(1);
                    }
                    for (int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).getNeighboringProvincesSize(); ++j) {
                        CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).getNeighboringProvinces(j)).setWasteland(-1);
                        CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).getNeighboringProvinces(j)).setCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), false, false);
                    }
                    CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).setLevelOfFarm(1);
                    if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoney() < 5000L) {
                        CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).setMoney(5000L);
                    }
                    int decWarOn = -1;
                    for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                        if (i != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                            decWarOn = i;
                            break;
                        }
                    }
                    if (decWarOn > 0) {
                        CFG.game.setCivTruce(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), decWarOn, 0);
                        CFG.game.setCivNonAggressionPact(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), decWarOn, 0);
                        CFG.game.declareWar(decWarOn, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), false);
                    }
                    CFG.game.setActiveProvinceID(CFG.game.getActiveProvinceID());
                    Menu_CreateNewGame.newGame();
                    CFG.tutorialManager.startTutorial();
                    if (CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).getArmy(0) <= 0) {
                        CFG.game.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID()).updateArmy(750);
                    }
                }
                case TRADE_REQUEST_SELECT_CIV: {
                    if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_LEFT_DECLAREWAR) {
                        CFG.tradeRequest.listLEFT.iDeclarWarOnCivID = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
                    }
                    else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_RIGHT_DECLAREWAR) {
                        CFG.tradeRequest.listRight.iDeclarWarOnCivID = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
                    }
                    else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_LEFT_COALITION) {
                        CFG.tradeRequest.listLEFT.iFormCoalitionAgainst = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
                    }
                    else if (Menu_InGame_TradeRequest_SelectCiv.typeOfAction == Menu_InGame_SelectProvinces.TypeOfAction.TRADE_RIGHT_COALITION) {
                        CFG.tradeRequest.listRight.iFormCoalitionAgainst = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
                    }
                    CFG.menuManager.setViewID(Menu.eINGAME);
                    CFG.menuManager.rebuildInGame_TradeRequest_Just();
                    Game_Render_Province.updateDrawProvinces();
                    CFG.viewsManager.setActiveViewID(CFG.game.getPlayer(CFG.PLAYER_TURNID).iACTIVE_VIEW_MODE);
                }
                case SAVE_SCENARIO: {
                    CFG.game.saveScenario();
                    CFG.backToMenu = Menu.eEDITOR_SCENARIOS;
                    CFG.menuManager.setViewID(Menu.eGENERATE_PREVIEW);
                    Menu_CreateScenario_Settings.disposePreview();
                }
                case CREATE_SCENARIO_REMOVE_EVENT: {
                    CFG.eventsManager.removeEvent(CFG.eventsManager.iCreateEvent_EditEventID);
                    CFG.menuManager.setVisibleCreateScenario_Events_Edit(false);
                }
                case CREATE_SCENARIO_EVENTS_EDIT_BACK: {
                    CFG.menuManager.setVisibleCreateScenario_Events_Edit(false);
                }
                case CREATE_SCENARIO_EVENTS_EDIT_SAVE: {
                    CFG.eventsManager.setEvent(CFG.eventsManager.iCreateEvent_EditEventID, CFG.eventsManager.lCreateScenario_Event);
                    CFG.menuManager.setVisibleCreateScenario_Events_Edit(false);
                }
                case FORM_A_CIV: {
                    formCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
                    setActiveCivInfo(CFG.activeCivInfo);
                    CFG.menuManager.setViewIDWithoutAnimation(Menu.eINGAME);
                    CFG.menuManager.setVisible_InGame_CivInfo(false);
                    CFG.map.getMapBG().updateWorldMap_Shaders();
                    CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID());
                    CFG.game.getPlayer(CFG.PLAYER_TURNID).loadPlayersFlag();
                }
                case CONFIRM_END_TURN: {
                    CFG.gameAction.nextTurn();
                }
                case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST: {
                    CFG.game.setActiveProvinceID(-1);
                    CFG.RANDOM_FILL = false;
                    CFG.RANDOM_PLACMENT = false;
                    CFG.PLAYER_TURNID = 0;
                    CFG.game.getPlayer(0).initMetProvince(true);
                    CFG.game.loadScenario(false);
                    CFG.game.initPlayers();
                    SaveManager.gameCanBeContinued = false;
                    Menu_Games.clickNewGame();
                    CFG.menuManager.rebuildCivilizations_Info_Players();
                    Game_Render_Province.updateDrawProvinces();
                }
                case ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST2: {
                    Menu_Games.clickRandomGame();
                }
                case NO_ORDERS: {
                    CFG.gameAction.nextTurn();
                }
                case REMOVE_RANDOM_ALLIANCES_NAMES_BUNDLE: {
                    CFG.editorAlliancesNames_GameData.removeBundle(CFG.EDIT_ALLIANCE_NAMES_BUNDLE_ID);
                    CFG.menuManager.setViewID(Menu.eGAME_EDITOR_ALLIANCE_NAMES_PACKAGE_CREATE);
                }
                case SAVE_THE_GAME: {
                    SaveManager.saveRequest = true;
                    CFG.toast.setInView(CFG.langManager.get("GameWillBeSavedInNextTurn"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    CFG.toast.setTimeInView(6000);
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                }
                case SAVE_THE_GAME_OPTIONS: {
                    SaveManager.saveRequest = true;
                    CFG.toast.setInView(CFG.langManager.get("GameWillBeSavedInNextTurn"), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    CFG.toast.setTimeInView(6000);
                    CFG.menuManager.setVisible_Menu_InGame_CurrentWars(true);
                    Menu_InGame_Options.clickBack();
                }
                case SHUFFLE_CIVILIZATIONS: {
                    CFG.game.shuffleCivilizations();
                    CFG.menuManager.setVisible_CreateNewGame_Options(false);
                }
                case GENERATE_SUGGESTED_OWNERS: {
                    CFG.menuManager.setViewID(Menu.eLOAD_GENERATE_SUGGESTED_OWNERS);
                }
                case GENERATE_PRE_DEFINED_BORDERS: {
                    CFG.menuManager.setViewID(Menu.eLOAD_GENERATE_PRE_DEFINED_BORDERS);
                }
                case GENERATE_SEA_ROUTES: {
                    CFG.game.deleteSeaPaths();
                    CFG.game.buildSeaPaths();
                    CFG.toast.setInView(CFG.langManager.get("Done"));
                }
                case MAP_EDITOR_SEA_ARMY_BOXES_ROMVE: {
                    CFG.game.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).getProvinceArmyBoxes().remove(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
                    CFG.toast.setInView(CFG.langManager.get("Removed"));
                    CFG.menuManager.setViewIDWithoutAnimation(Menu.eMAP_EDITOR_ARMY_SEA_BOXES_EDIT);
                }
                case CONVERT_ARMY_POSITION_TO_ANOTHER_SCALE: {
                    CFG.game.convertProvincesArmyPositionToAnotherScale(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
                    CFG.menuManager.setViewID(Menu.eMAP_EDITOR_ARMY_POSITION);
                    CFG.menuManager.setBackAnimation(true);
                    CFG.editorManager.setInUse(Editors.eSHIFT_ARMY);
                }
                case CONVERT_PORT_POSITION_TO_ANOTHER_SCALE: {
                    CFG.game.convertProvincesPortPositionToAnotherScale(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2);
                    CFG.menuManager.setViewID(Menu.eMAP_EDITOR_PORT_POSITION);
                    CFG.menuManager.setBackAnimation(true);
                    CFG.editorManager.setInUse(Editors.eSHIFT_PORT);
                }
                case MANAGE_DIPLOMACY_REMOVE_CIVILIZATION_FROM_ALLIANCE: {
                    if (CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 > 0) {
                        CFG.game.getCiv(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).setAllianceID(0);
                        CFG.game.getAlliance(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID).removeCivilization(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1);
                        CFG.menuManager.setViewIDWithoutAnimation(Menu.eCUSTOMIZE_ALLIANCE);
                    }
                    break;
                }
                case DESELET_ALL_SELECTED_PROVINCES: {
                    CFG.game.getSelectedProvinces().clearSelectedProvinces();
                    CFG.selectMode = true;
                }
                case DESELET_ALL_SELECTED_PROVINCES_CREATE_A_VASSAL: {
                    CFG.game.getSelectedProvinces().clearSelectedProvinces();
                    CFG.selectMode = true;
                    CFG.createVassal_Data.iCapitalProvinceID = -1;
                    updateCreateAVassal_CivInfo();
                }
                case DESELET_ALL_SELECTED_PROVINCES_CREATE_HOLY_ROMAN_EMPIRE: {
                    CFG.game.getSelectedProvinces().clearSelectedProvinces();
                    CFG.selectMode = true;
                    for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                        CFG.game.getProvince(j).setIsPartOfHolyRomanEmpire(false);
                    }
                    for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                        CFG.game.getCiv(j).setIsPartOfHolyRomanEmpire(false);
                    }
                    CFG.holyRomanEmpire_Manager.initHolyRomanEmpire();
                    CFG.menuManager.rebuildCreateScenario_HolyRomanEmpire_Princes();
                }
                case REMOVE_PRINCE: {
                    CFG.toast.setInView(CFG.langManager.get("Removed") + ": " + CFG.game.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getPrince(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID)).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
                    CFG.holyRomanEmpire_Manager.getHRE().removePrince(CFG.holyRomanEmpire_Manager.getHRE().getPrince(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID));
                    CFG.menuManager.rebuildCreateScenario_HolyRomanEmpire_Princes();
                }
                case REVERSE_WASTELAND: {
                    for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                        if (!CFG.game.getProvince(j).getSeaProvince()) {
                            if (CFG.game.getProvince(j).getWasteland() < 0) {
                                CFG.game.getProvince(j).setWasteland(0);
                            }
                            else {
                                CFG.game.getProvince(j).setWasteland(-1);
                            }
                        }
                    }
                    updateNumOfAvailableProvinces();
                    CFG.game.buildWastelandLevels();
                    CFG.toast.setInView(CFG.langManager.get("Done"));
                }
                case MAP_EDITOR_WASTELANDMAPS_WORLD_FILL: {
                    int tempWasteland = 0;
                    int tempPlayable = 0;
                    for (int m = 0; m < CFG.game.getProvincesSize(); ++m) {
                        if (CFG.game.getProvince(m).getWasteland() >= 0) {
                            ++tempWasteland;
                        }
                        else {
                            ++tempPlayable;
                        }
                    }
                    if (tempWasteland > tempPlayable) {
                        for (int m = 0; m < CFG.game.getProvincesSize(); ++m) {
                            if (!CFG.game.getProvince(m).getSeaProvince()) {
                                CFG.game.getProvince(m).setWasteland(-1);
                            }
                        }
                    }
                    else {
                        for (int m = 0; m < CFG.game.getProvincesSize(); ++m) {
                            if (!CFG.game.getProvince(m).getSeaProvince()) {
                                CFG.game.getProvince(m).setWasteland(0);
                            }
                        }
                        CFG.game.buildWastelandLevels();
                    }
                    CFG.toast.setInView(CFG.langManager.get("Done"));
                }
                case DELETE_SAVEDGAME: {
                    SaveManager.deleteSavedGame(CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID);
                    CFG.menuManager.setViewID(Menu.eLOADGAME);
                }
                case REMOVE_CITY: {
                    Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG).delete();
                    try {
                        final FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                        final String tempTags = file.readString();
                        final String[] tSplited = tempTags.split(";");
                        if (tSplited.length <= 1) {
                            Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations").delete();
                        }
                        else {
                            final FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                            fileSave.writeString("", false);
                            for (int i2 = 0, iSize = tSplited.length; i2 < iSize; ++i2) {
                                if (!tSplited[i2].equals(CFG.EDITOR_ACTIVE_GAMEDATA_TAG)) {
                                    fileSave.writeString(tSplited[i2] + ";", true);
                                }
                            }
                        }
                    }
                    catch (GdxRuntimeException ex4) {
                        if (CFG.LOGS) {
                            exceptionStack(ex4);
                        }
                    }
                    CFG.menuManager.setViewID(Menu.eEDITOR_CITIES);
                }
                default: {}
            }
        }
        catch (IndexOutOfBoundsException ex) {
            exceptionStack(ex);
        }
        catch (NullPointerException ex2) {
            exceptionStack(ex2);
        }
    }
    
    protected static final void dialog_False() {
        MenuElement_Hover_v2.resetAnimation();
        switch (CFG.dialogType) {
            case CONTINUE_AFTER_END_GAME: {
                if (TimelapseManager.PAUSE) {
                    CFG.timelapseManager.pauseUnpause();
                }
            }
            case ABADON: {
                CFG.menuManager.setVisibleInGame_SendMessage(false);
            }
            default: {}
        }
    }
    
    protected static final void updateCreateScenario_Civilizations() {
        if (CFG.game.getActiveProvinceID() >= 0) {
            if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() || CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() >= 0) {
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setClickable(false);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setClickable(false);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setClickable(false);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setClickable(false);
                CFG.menuManager.setVisible_CreateScenario_Civilizations_Suggest(false);
                CFG.menuManager.setVisible_CreateScenario_Civilizations_Ideologies(false);
            }
            else if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() > 0) {
                if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setClickable(false);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setClickable(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setClickable(false);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setClickable(true);
                    CFG.menuManager.setVisible_CreateScenario_Civilizations_Suggest(false);
                    CFG.menuManager.rebuildCreateScenario_Civilizations_Ideologies();
                }
                else {
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setClickable(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setClickable(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setClickable(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setVisible(true);
                    CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setClickable(true);
                    CFG.menuManager.setVisible_CreateScenario_Civilizations_Ideologies(false);
                    CFG.menuManager.rebuildCreateScenario_Civilizations_Suggest();
                }
            }
            else {
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setVisible(true);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setClickable(true);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setVisible(true);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setClickable(false);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setVisible(true);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setClickable(false);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setVisible(true);
                CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setClickable(false);
                CFG.menuManager.setVisible_CreateScenario_Civilizations_Ideologies(false);
                CFG.menuManager.rebuildCreateScenario_Civilizations_Suggest();
            }
        }
        else {
            CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(3).setVisible(false);
            CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(4).setVisible(false);
            CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(5).setVisible(false);
            CFG.menuManager.getCreateScenario_Civilizations().getMenuElement(6).setVisible(false);
            CFG.menuManager.setVisible_CreateScenario_Civilizations_Suggest(false);
            CFG.menuManager.setVisible_CreateScenario_Civilizations_Ideologies(false);
        }
    }
    
    protected static final String getAlliances_Random_Names_All_BundleID(final Alliances_Names_GameData nEditorAlliancesNames_GameData, final int iID) {
        String output = "";
        for (int i = 0; i < nEditorAlliancesNames_GameData.getBundle(iID).getWordsSize(); ++i) {
            output = output + nEditorAlliancesNames_GameData.getBundle(iID).getWord(i) + ((i < nEditorAlliancesNames_GameData.getBundle(iID).getWordsSize() - 1) ? ", " : "");
        }
        return output;
    }
    
    protected static final String getRandomAllianceName(final Alliances_Names_GameData nEditorAlliancesNames_GameData) {
        String output = "";
        try {
            final Random oR = new Random();
            for (int i = 0; i < nEditorAlliancesNames_GameData.getSize(); ++i) {
                output = output + nEditorAlliancesNames_GameData.getBundle(i).getWord(oR.nextInt(nEditorAlliancesNames_GameData.getBundle(i).getWordsSize())) + ((i < nEditorAlliancesNames_GameData.getSize() - 1) ? " " : "");
            }
        }
        catch (IllegalArgumentException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
        return output;
    }
    
    protected static final void loadRandomAlliancesNames() {
        CFG.lRandomAlliancesNamesPackagesTags = new ArrayList<String>();
        try {
            final FileHandle fileList = Gdx.files.internal("game/alliance_names/Age_of_Civilizations.json");
            final String fileContent = fileList.readString();
            final Json json = new Json();
            json.setElementType(ConfigAlliancesData.class, "Data_Random_Alliance_Names", Data_Random_Alliance_Names.class);
            ConfigAlliancesData data = new ConfigAlliancesData();
            data = json.fromJson(ConfigAlliancesData.class, fileContent);
            for (final Object e : data.Data_Random_Alliance_Names) {
                final Data_Random_Alliance_Names tempData = (Data_Random_Alliance_Names)e;
                if (tempData.Enabled) {
                    CFG.lRandomAlliancesNamesPackagesTags.add(tempData.Tag);
                }
            }
        }
        catch (GdxRuntimeException ex) {
            if (CFG.LOGS) {
                exceptionStack(ex);
            }
        }
    }
    
    protected static final String getRandomAllianceName(int inc) {
        if (inc++ > 100) {
            return "";
        }
        final Random oR = new Random();
        try {
            final FileHandle file = Gdx.files.internal("game/alliance_names/" + CFG.lRandomAlliancesNamesPackagesTags.get(oR.nextInt(CFG.lRandomAlliancesNamesPackagesTags.size())));
            final Alliances_Names_GameData tempGameData = (Alliances_Names_GameData)deserialize(file.readBytes());
            String output = "";
            for (int i = 0; i < tempGameData.getSize(); ++i) {
                output = output + tempGameData.getBundle(i).getWord(oR.nextInt(tempGameData.getBundle(i).getWordsSize())) + ((i == tempGameData.getSize() - 1) ? "" : " ");
            }
            for (int i = 0; i < CFG.game.getAlliancesSize(); ++i) {
                if (CFG.game.getAlliance(i).getAllianceName().equals(output)) {
                    return getRandomAllianceName(inc);
                }
            }
            return output;
        }
        catch (ClassNotFoundException ex) {}
        catch (IOException ex2) {}
        return "";
    }
    
    protected static final void editorServiceRibbon_Colors_Add() {
        if (CFG.editorServiceRibbon_Colors.size() == 0) {
            CFG.editorServiceRibbon_Colors.add(new Color(0.9843137f, 0.015686275f, 0.0f, 1.0f));
        }
        else if (CFG.editorServiceRibbon_Colors.size() == 1) {
            CFG.editorServiceRibbon_Colors.add(new Color(1.0f, 1.0f, 1.0f, 1.0f));
        }
        else if (CFG.editorServiceRibbon_Colors.size() == 2) {
            CFG.editorServiceRibbon_Colors.add(new Color(0.15294118f, 0.3019608f, 0.60784316f, 1.0f));
        }
        else if (CFG.editorServiceRibbon_Colors.size() == 3) {
            CFG.editorServiceRibbon_Colors.add(new Color(0.08627451f, 0.14901961f, 0.4509804f, 1.0f));
        }
        else {
            CFG.editorServiceRibbon_Colors.add(getRandomColor());
        }
    }
    
    protected static final String getCityLevelName(final int iLevel) {
        switch (iLevel) {
            case 0: {
                return CFG.langManager.get("Capital");
            }
            case 1: {
                return CFG.langManager.get("City");
            }
            case 2: {
                return CFG.langManager.get("Town");
            }
            case 3: {
                return CFG.langManager.get("Village");
            }
            case 4: {
                return CFG.langManager.get("Hamlet");
            }
            default: {
                return CFG.langManager.get("Hamlet");
            }
        }
    }
    
    protected static final int getEditorCityLevel(final int nLevel) {
        switch (nLevel) {
            case 0: {
                return Images.city;
            }
            case 1: {
                return Images.city2;
            }
            case 2: {
                return Images.city3;
            }
            case 3: {
                return Images.city4;
            }
            case 4: {
                return Images.city5;
            }
            default: {
                return Images.city2;
            }
        }
    }
    
    protected static final int getCityLevel_Population(final float nMax, final int nProvincePop, final int nCityID) {
        if (nProvincePop / nMax >= 0.85f + 0.2f * nCityID) {
            return Images.city2;
        }
        if (nProvincePop / nMax >= 0.55f + 0.2f * nCityID) {
            return Images.city3;
        }
        if (nProvincePop / nMax >= 0.325f + 0.2f * nCityID) {
            return Images.city4;
        }
        return Images.city5;
    }
    
    protected static final int getEditorCityLevel_Ref(final int nLevel) {
        if (nLevel == Images.city) {
            return 0;
        }
        if (nLevel == Images.city2) {
            return 1;
        }
        if (nLevel == Images.city3) {
            return 2;
        }
        if (nLevel == Images.city4) {
            return 3;
        }
        if (nLevel == Images.city5) {
            return 4;
        }
        return 2;
    }
    
    protected static final byte[] serialize(final Object obj) throws IOException {
        final ByteArrayOutputStream b = new ByteArrayOutputStream();
        final ObjectOutputStream o = new ObjectOutputStream(b);
        o.writeObject(obj);
        return b.toByteArray();
    }
    
    protected static final Object deserialize(final byte[] bytes) throws IOException, ClassNotFoundException {
        CFG.b = new ByteArrayInputStream(bytes);
        CFG.o = new ObjectInputStream(CFG.b);
        return CFG.o.readUnshared();
    }
    
    public static void exceptionStack(final Throwable e) {
        e.printStackTrace();
    }
    
    static {
        CFG.LOGS = false;
        CFG.DEBUG_MODE = false;
        CFG.sDEBUG = "#";
        CFG.iAgeOfCivilizationsWidth = -1;
        CFG.LANDSCAPE = false;
        CFG.GAME_WIDTH = 1;
        CFG.GAME_HEIGHT = 1;
        CFG.iNumOfFPS = 60;
        BACKGROUND_COLOR = new Color(0.0f, 0.0f, 0.0f, 1.0f);
        COLOR_MINIMAP_BORDER = new Color(0.251f, 0.192f, 0.09f, 1.0f);
        CFG.GUI_SCALE = 1.0f;
        CFG.DENSITY = 1.0f;
        CFG.XHDPI = false;
        CFG.XXHDPI = false;
        CFG.XXXHDPI = false;
        CFG.XXXXHDPI = false;
        CFG.RENDER = true;
        CFG.RENDER2 = true;
        CFG.RENDER3 = true;
        CFG.PALETTE_ID = 0;
        CFG.NUM_OF_PROVINCES_IN_VIEW = 0;
        CFG.NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
        CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
        CFG.NUM_OF_REGIONS_IN_VIEW = 0;
        CFG.settingsManager = new SettingsManager();
        CFG.PADDING = 5;
        CFG.BUTTON_HEIGHT = 68;
        CFG.BUTTON_WIDTH = 90;
        CFG.PREVIEW_HEIGHT = 194;
        CFG.CIV_COLOR_WIDTH = 3;
        CFG.CIV_NAME_BG_EXTRA_WIDTH = 8;
        CFG.CIV_NAME_BG_EXTRA_HEIGHT = 5;
        CFG.CIV_NAME_BG_EXTRA_WIDTH_ARMY = 6;
        CFG.CIV_NAME_BG_EXTRA_HEIGHT_ARMY = 4;
        CFG.ARMY_BG_EXTRA_WIDTH = 3;
        CFG.ARMY_BG_EXTRA_HEIGHT = 2;
        COLOR_TEXT_PROVINCE_OWNER = new Color(0.988f, 1.0f, 0.796f, 1.0f);
        COLOR_TEXT_PROVINCE_OWNER_HOVER = new Color(0.825f, 0.825f, 0.615f, 1.0f);
        COLOR_TEXT_PROVINCE_OWNER_ACTIVE = new Color(0.72f, 0.74f, 0.54f, 1.0f);
        COLOR_TEXT_RESEARCH = new Color(0.4f, 0.6f, 0.8f, 1.0f);
        COLOR_TEXT_DEVELOPMENT = new Color(0.19607843f, 0.19607843f, 0.39215687f, 1.0f);
        COLOR_TEXT_POPULATION = new Color(0.392f, 0.533f, 0.251f, 1.0f);
        COLOR_TEXT_POPULATION_HOVER = new Color(0.595f, 0.743f, 0.427f, 1.0f);
        COLOR_TEXT_POPULATION_ACTIVE = new Color(0.4f, 0.51f, 0.3f, 1.0f);
        COLOR_TEXT_POPULATION_GROWTHRATE_MIN = new Color(0.17254902f, 0.67058825f, 0.19607843f, 1.0f);
        COLOR_TEXT_POPULATION_GROWTHRATE_MAX = new Color(0.16862746f, 0.44313726f, 0.20784314f, 1.0f);
        COLOR_TEXT_HAPPINESS_MIN = new Color(0.7411765f, 0.19215687f, 0.30588236f, 1.0f);
        COLOR_TEXT_HAPPINESS_MAX = new Color(0.9843137f, 0.9843137f, 0.019607844f, 1.0f);
        COLOR_TEXT_RECRUITABLE_MIN = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        COLOR_TEXT_RECRUITABLE_MAX = new Color(0.11764706f, 0.13725491f, 0.29411766f, 1.0f);
        COLOR_TEXT_REVOLUTION_MIN = new Color(0.8235294f, 0.5882353f, 0.29411766f, 1.0f);
        COLOR_TEXT_REVOLUTION_MIN_0 = new Color(0.09019608f, 0.39215687f, 0.078431375f, 0.25f);
        COLOR_TEXT_REVOLUTION_MAX = new Color(0.50980395f, 0.13725491f, 0.078431375f, 1.0f);
        COLOR_TEXT_PROVINCE_STABILITY_MIN = new Color(0.5686275f, 0.13725491f, 0.09803922f, 1.0f);
        COLOR_TEXT_PROVINCE_STABILITY_MIN_0 = new Color(0.09019608f, 0.39215687f, 0.078431375f, 0.25f);
        COLOR_TEXT_PROVINCE_STABILITY_MAX = new Color(0.23529412f, 0.49019608f, 0.11764706f, 1.0f);
        COLOR_DISTANCE_MIN = new Color(0.8627451f, 0.84313726f, 0.1764706f, 1.0f);
        COLOR_DISTANCE_MAX = new Color(0.43137255f, 0.09803922f, 0.09803922f, 1.0f);
        COLOR_TEXT_HAPPINESS_HOVER = new Color(0.99607843f, 0.5137255f, 0.007843138f, 1.0f);
        COLOR_TEXT_HAPPINESS_ACTIVE = new Color(0.9843137f, 0.6901961f, 0.003921569f, 1.0f);
        COLOR_TEXT_CHECKBOX_TRUE = new Color(0.55f, 0.8f, 0.0f, 0.25f);
        COLOR_TEXT_CHECKBOX_FALSE = new Color(0.8f, 0.137f, 0.0f, 0.25f);
        COLOR_TEXT_ECONOMY = new Color(0.776f, 0.518f, 0.227f, 1.0f);
        COLOR_TEXT_ECONOMY_HOVER = new Color(0.708f, 0.448f, 0.173f, 1.0f);
        COLOR_TEXT_ECONOMY_ACTIVE = new Color(0.552f, 0.36f, 0.141f, 1.0f);
        COLOR_TEXT_TECHNOLOGY = new Color(0.8f, 0.8f, 0.8f, 1.0f);
        COLOR_TEXT_CIV_INFO = new Color(0.40392157f, 0.41960785f, 0.43137255f, 1.0f);
        COLOR_TEXT_CIV_INFO_HOVER = new Color(0.575f, 0.575f, 0.575f, 1.0f);
        COLOR_TEXT_CIV_INFO_ACTIVE = new Color(0.66f, 0.66f, 0.66f, 1.0f);
        COLOR_TEXT_CIV_INFO_TITLE = new Color(0.6862745f, 0.6862745f, 0.6862745f, 1.0f);
        COLOR_TEXT_TOP_VIEWS = new Color(0.37254903f, 0.37254903f, 0.37254903f, 1.0f);
        COLOR_TEXT_TOP_VIEWS_HOVER = new Color(0.44705883f, 0.4509804f, 0.45490196f, 1.0f);
        COLOR_TEXT_TOP_VIEWS_ACTIVE = new Color(0.85490197f, 0.7490196f, 0.36862746f, 1.0f);
        COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE = new Color(0.18431373f, 0.19215687f, 0.20784314f, 0.7f);
        COLOR_COLOR_PICKER_RGB_BG = new Color(0.047058824f, 0.0627451f, 0.078431375f, 0.55f);
        COLOR_LOADING_SPLIT_ACTIVE = new Color(0.96862745f, 0.76862746f, 0.41960785f, 0.65f);
        COLOR_LOADING_SPLIT = new Color(0.77254903f, 0.6117647f, 0.2627451f, 0.35f);
        COLOR_NEW_GAME_EDGE_LINE = new Color(0.451f, 0.329f, 0.11f, 1.0f);
        COLOR_FLAG_FRAME = new Color(0.76862746f, 0.6117647f, 0.2627451f, 1.0f);
        COLOR_TEXT_CIV_NAME = new Color(0.985f, 0.985f, 0.985f, 1.0f);
        COLOR_TEXT_CIV_NAME_HOVERED = new Color(0.784f, 0.784f, 0.784f, 1.0f);
        COLOR_TEXT_CIV_NAME_ACTIVE = new Color(0.725f, 0.725f, 0.725f, 1.0f);
        COLOR_TEXT_RANK = new Color(0.819f, 0.819f, 0.819f, 1.0f);
        COLOR_TEXT_RANK_HOVER = new Color(0.628f, 0.628f, 0.645f, 1.0f);
        COLOR_TEXT_RANK_ACTIVE = new Color(0.584f, 0.584f, 0.599f, 1.0f);
        COLOR_SLIDER_LEFT_BG = new Color(0.11764706f, 0.13725491f, 0.23529412f, 1.0f);
        COLOR_SLIDER_RIGHT_BG = new Color(0.98039216f, 0.98039216f, 0.98039216f, 1.0f);
        COLOR_SLIDER_LEFT_BG2 = new Color(0.078431375f, 0.23529412f, 0.039215688f, 1.0f);
        COLOR_SLIDER_LEFT_BG3 = new Color(0.29411766f, 0.09803922f, 0.13725491f, 1.0f);
        COLOR_SLIDER_LEFT_INSTANTLY = new Color(0.09803922f, 0.23529412f, 0.15686275f, 1.0f);
        COLOR_CREATE_NEW_GAME_BOX_PLAYERS = new Color(0.4509804f, 0.32941177f, 0.10980392f, 1.0f);
        COLOR_GRADIENT_DARK_BLUE = new Color(0.025f, 0.04f, 0.08f, 0.75f);
        COLOR_GRADIENT_LIGHTER_DARK_BLUE = new Color(0.043f, 0.102f, 0.157f, 0.75f);
        COLOR_GRADIENT_DIPLOMACY = new Color(0.09019608f, 0.16078432f, 0.26666668f, 0.75f);
        COLOR_TEXT_MODIFIER_NEGATIVE = new Color(0.98039216f, 0.15686275f, 0.15686275f, 1.0f);
        COLOR_TEXT_MODIFIER_NEGATIVE2 = new Color(0.7490196f, 0.18431373f, 0.14117648f, 1.0f);
        COLOR_TEXT_MODIFIER_NEGATIVE_HOVER = new Color(0.70980394f, 0.17254902f, 0.1254902f, 1.0f);
        COLOR_TEXT_MODIFIER_NEGATIVE_ACTTIVE = new Color(0.6509804f, 0.14117648f, 0.09411765f, 1.0f);
        COLOR_TEXT_MODIFIER_NEUTRAL = new Color(0.8f, 0.8f, 0.8f, 1.0f);
        COLOR_TEXT_MODIFIER_NEUTRAL2 = new Color(0.8627451f, 0.78431374f, 0.27450982f, 1.0f);
        COLOR_TEXT_MODIFIER_POSITIVE = new Color(0.007843138f, 0.5176471f, 0.011764706f, 1.0f);
        COLOR_TEXT_MODIFIER_POSITIVE_HOVER = new Color(0.003921569f, 0.4509804f, 0.007843138f, 1.0f);
        COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE = new Color(0.003921569f, 0.4f, 0.007843138f, 1.0f);
        COLOR_TEXT_FREE_MOVE = new Color(0.8980392f, 0.9254902f, 0.02745098f, 1.0f);
        COLOR_TEXT_FREE_MOVE_ACTIVE = new Color(0.6745098f, 0.68235296f, 0.007843138f, 1.0f);
        COLOR_TEXT_FREE_MOVE_HOVER = new Color(0.7607843f, 0.7764706f, 0.015686275f, 1.0f);
        COLOR_TEXT_PROVINCE_VALUE = new Color(0.784f, 0.588f, 0.196f, 1.0f);
        COLOR_TEXT_PROVINCE_VALUE_HOVER = new Color(0.668f, 0.473f, 0.152f, 1.0f);
        COLOR_TEXT_PROVINCE_VALUE_ACTIVE = new Color(0.605f, 0.414f, 0.132f, 1.0f);
        COLOR_TEXT_GREEN = new Color(0.173f, 0.671f, 0.196f, 1.0f);
        COLOR_TEXT_CNG_TOP_SCENARIO_NAME = new Color(0.9f, 0.9f, 0.9f, 1.0f);
        COLOR_TEXT_CNG_TOP_SCENARIO_NAME_HOVER = new Color(0.78f, 0.78f, 0.78f, 1.0f);
        COLOR_TEXT_CNG_TOP_SCENARIO_INFO = new Color(0.56f, 0.56f, 0.56f, 1.0f);
        COLOR_TEXT_OPTIONS_NS = new Color(0.7372549f, 0.7490196f, 0.7647059f, 1.0f);
        COLOR_TEXT_OPTIONS_NS_HOVER = new Color(0.57254905f, 0.58431375f, 0.5921569f, 1.0f);
        COLOR_TEXT_OPTIONS_NS_ACTIVE = new Color(0.5019608f, 0.5137255f, 0.5294118f, 1.0f);
        COLOR_TEXT_OPTIONS_LEFT_NS = new Color(0.8392157f, 0.8392157f, 0.8392157f, 1.0f);
        COLOR_TEXT_OPTIONS_LEFT_NS_HOVER = new Color(0.7137255f, 0.7137255f, 0.7137255f, 1.0f);
        COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE = new Color(0.6509804f, 0.6509804f, 0.6509804f, 1.0f);
        COLOR_STARTINGMONEY_MIN = new Color(0.6f, 0.20392157f, 0.023529412f, 1.0f);
        COLOR_STARTINGMONEY_0 = new Color(0.84705883f, 0.9411765f, 0.6509804f, 1.0f);
        COLOR_STARTINGMONEY_MAX = new Color(0.1254902f, 0.5254902f, 0.27058825f, 1.0f);
        COLOR_BUTTON_MENU_HOVER_BG = new Color(1.0f, 1.0f, 1.0f, 0.9f);
        COLOR_BUTTON_MENU_ACTIVE_BG = new Color(1.0f, 1.0f, 1.0f, 0.8f);
        COLOR_BUTTON_MENU_TEXT = new Color(0.82f, 0.82f, 0.82f, 1.0f);
        COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE = new Color(0.78f, 0.78f, 0.78f, 0.4f);
        COLOR_BUTTON_MENU_TEXT_HOVERED = new Color(0.71f, 0.715f, 0.72f, 1.0f);
        COLOR_BUTTON_MENU_TEXT_ACTIVE = new Color(0.1f, 0.1f, 0.1f, 1.0f);
        COLOR_BUTTON_GAME_TEXT = new Color(0.376f, 0.388f, 0.376f, 1.0f);
        COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE = new Color(0.674f, 0.09f, 0.066f, 0.5f);
        COLOR_BUTTON_GAME_TEXT_ACTIVE = new Color(0.768f, 0.608f, 0.263f, 1.0f);
        COLOR_BUTTON_GAME_TEXT_HOVERED = new Color(0.445f, 0.445f, 0.445f, 1.0f);
        COLOR_BUTTON_GAME_TEXT_IMPORTANT = new Color(0.548f, 0.562f, 0.548f, 1.0f);
        COLOR_BUTTON_GAME_TEXT_IMPORTANT_HOVER = new Color(0.665f, 0.682f, 0.665f, 1.0f);
        COLOR_BUTTON_GAME_TEXT_IMPORTANT_ACTIVE = new Color(0.78f, 0.78f, 0.78f, 1.0f);
        COLOR_TEXT_NUM_OF_PROVINCES = new Color(0.8039216f, 0.59607846f, 0.0f, 1.0f);
        COLOR_TEXT_GOLDEN_AGE = new Color(0.9882353f, 0.8117647f, 0.2509804f, 1.0f);
        COLOR_GRADIENT_TITLE_BLUE = new Color(0.105882354f, 0.16078432f, 0.2901961f, 0.775f);
        COLOR_MESSAGE_TITLE = new Color(0.2f, 0.6f, 0.4f, 0.775f);
        COLOR_GRADIENT_TITLE_BLUE_LIGHT_ALLIANCE = new Color(0.0f, 0.21960784f, 0.61960787f, 0.775f);
        CFG.reverseDirectionX = true;
        CFG.reverseDirectionY = true;
        CFG.DIFFICULTY = 1;
        CFG.FOG_OF_WAR = 1;
        CFG.FILL_THE_MAP = true;
        CFG.RANDOM_PLACMENT = false;
        CFG.RANDOM_FILL = false;
        CFG.SANDBOX_MODE = false;
        CFG.SPECTATOR_MODE = false;
        CFG.TOTAL_WAR_MODE = false;
        CFG.NO_LIBERITY = false;
        RANDOM_CIVILIZATION_COLOR = new Color(0.03f, 0.03f, 0.05f, 1.0f);
        CFG.PLAYER_TURNID = 0;
        CFG.regroupArmyMode = false;
        CFG.chooseProvinceMode = false;
        CFG.chosenProvinceID = -1;
        CFG.migrateMode = false;
        CFG.chooseProvinceMode_BEFORE = false;
        CFG.activeProvince_BEFORE = -1;
        CFG.activeCivilizationArmyID = 0;
        CFG.VIEW_SHOW_VALUES = true;
        CFG.SHOW_ALL_MOVES = false;
        CFG.SHOW_ONLY_COMBAT_MOVES = true;
        CFG.RANDOM_CIVILIZATION = null;
        CFG.topBox = new TopBox();
        CFG.sLoading = "Loading";
        CFG.sVERSION = "VERSION";
        CFG.sAUTHOR = null;
        CFG.oR = new Random();
        CFG.sLoadingText = "";
        CFG.iLoadingTextWidth = 0;
        CFG.loadingTime = 0L;
        CFG.LOADING_TEXT_FONT_SCALE = 0.7f;
        CFG.PRESENTS_GAMES_SCALE = 1.0f;
        CFG.PRESENTS_GAMES_SCALE2 = 0.7f;
        CFG.PRESENTS_TIME = 0L;
        CFG.activeCivInfo = 0;
        CFG.activeCivFlag = null;
        CFG.activeCivLeader = null;
        CFG.CIV_INFO_MENU_WIDTH = 240;
        CFG.province_Cores_GameData = null;
        CFG.formableCivs_GameData = null;
        CFG.leader_GameData = null;
        CFG.editorLine_GameData = null;
        CFG.editor_Region_GameData = null;
        CFG.editor_Continent_GameData = null;
        CFG.EDITOR_ACTIVE_GAMEDATA_TAG = null;
        CFG.GO_TO_LINK = "";
        CFG.editor_Package_ContinentsData = null;
        CFG.editor_Package_RegionsData = null;
        CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG = null;
        COLOR_BUTTON_EXTRA_DESCRIPTION = new Color(1.0f, 1.0f, 1.0f, 0.4f);
        CFG.COLOR_GROWTH_RATE = new Color[] { new Color(1.0f, 0.9764706f, 0.64705884f, 0.75f), new Color(0.99607843f, 0.9607843f, 0.0f, 0.75f), new Color(0.99607843f, 0.8901961f, 0.0f, 0.75f), new Color(0.99607843f, 0.7490196f, 0.0f, 0.75f), new Color(0.99607843f, 0.60784316f, 0.0f, 0.75f), new Color(0.99607843f, 0.42352942f, 0.0f, 0.75f), new Color(0.99607843f, 0.23529412f, 0.0f, 0.75f), new Color(0.8627451f, 0.0f, 0.0f, 0.75f), new Color(0.54901963f, 0.0f, 0.0f, 0.75f), new Color(0.39215687f, 0.0f, 0.0f, 0.75f), new Color(0.3137255f, 0.0f, 0.0f, 0.75f) };
        COLOR_PROVINCE_ARMY_MIN = new Color(0.7058824f, 0.7058824f, 0.78431374f, 0.575f);
        COLOR_PROVINCE_ARMY_MAX = new Color(0.96862745f, 0.9372549f, 0.39215687f, 0.575f);
        CFG.MAX_PROVINCE_VALUE = 10;
        CFG.COLOR_POPULATION = new Color[] { new Color(0.8627451f, 0.93333334f, 0.78039217f, 0.6f), new Color(0.8f, 0.92941177f, 0.7372549f, 0.6f), new Color(0.6901961f, 0.89411765f, 0.59607846f, 0.6f), new Color(0.6117647f, 0.8666667f, 0.49019608f, 0.6f), new Color(0.5647059f, 0.87058824f, 0.3137255f, 0.6f), new Color(0.41568628f, 0.7921569f, 0.23529412f, 0.6f), new Color(0.37254903f, 0.7294118f, 0.19607843f, 0.6f), new Color(0.30588236f, 0.6039216f, 0.16078432f, 0.6f), new Color(0.2509804f, 0.49019608f, 0.13333334f, 0.6f), new Color(0.20392157f, 0.4f, 0.10980392f, 0.6f), new Color(0.14509805f, 0.28627452f, 0.078431375f, 0.6f) };
        CFG.COLOR_ECONOMY = new Color[] { new Color(1.0f, 0.92156863f, 0.8f, 0.6f), new Color(1.0f, 0.83137256f, 0.65882355f, 0.6f), new Color(1.0f, 0.77254903f, 0.56078434f, 0.6f), new Color(1.0f, 0.7294118f, 0.47843137f, 0.6f), new Color(1.0f, 0.63529414f, 0.3254902f, 0.6f), new Color(0.96862745f, 0.54509807f, 0.19215687f, 0.6f), new Color(0.9411765f, 0.4627451f, 0.019607844f, 0.6f), new Color(0.88235295f, 0.3882353f, 0.0627451f, 0.6f), new Color(0.7921569f, 0.24313726f, 0.02745098f, 0.6f), new Color(0.7137255f, 0.09803922f, 0.015686275f, 0.6f), new Color(0.654902f, 0.08627451f, 0.011764706f, 0.6f) };
        CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL = 0.45f;
        CFG.COLOR_TECHNOLOGY_LEVEL = new Color[] { new Color(0.94509804f, 0.95686275f, 1.0f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.8784314f, 0.8784314f, 0.9647059f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.79607844f, 0.8039216f, 1.0f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.7019608f, 0.7137255f, 0.9019608f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.6117647f, 0.627451f, 0.9411765f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.49803922f, 0.5176471f, 0.9529412f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.34901962f, 0.38039216f, 0.9019608f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.21960784f, 0.2509804f, 0.8509804f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.07450981f, 0.101960786f, 0.5803922f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.05490196f, 0.08235294f, 0.52156866f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL), new Color(0.043137256f, 0.07058824f, 0.43137255f, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL) };
        CFG.ALPHA_DIPLOMACY = 0.35f;
        COLOR_SLIDER_BORDER = new Color(0.42745098f, 0.32941177f, 0.14901961f, 1.0f);
        COLOR_PORT_m1 = new Color(0.9607843f, 0.9607843f, 0.9607843f, 0.25f);
        COLOR_PORT_0 = new Color(0.7607843f, 0.7647059f, 0.8039216f, 0.25f);
        COLOR_PORT_1 = new Color(0.0f, 0.27450982f, 0.50980395f, 0.55f);
        COLOR_FORT_1 = new Color(0.972549f, 0.63529414f, 0.3372549f, 0.55f);
        COLOR_FORT_2 = new Color(0.9490196f, 0.52156866f, 0.14117648f, 0.55f);
        COLOR_WATCH_TOWER = new Color(0.11764706f, 0.21176471f, 0.3372549f, 0.55f);
        COLOR_BUILT = new Color(0.2f, 0.4f, 0.8f, 0.45f);
        COLOR_FORTIFICATIONS_0 = new Color(0.9019608f, 0.9019608f, 0.9019608f, 0.45f);
        COLOR_FORTIFICATIONS_1 = new Color(0.13725491f, 0.5882353f, 0.11764706f, 0.6f);
        COLOR_FORTIFICATIONS_1_MOUNTAINS = new Color(0.105882354f, 0.43137255f, 0.09019608f, 0.6f);
        CFG.PROVINCE_BORDER_THICKNESS = 1;
        CFG.PROVINCE_BORDER_DASHED_THICKNESS = 1;
        COLOR_PROVINCE_BORDER_CIV_REGION = new Color(0.9411765f, 0.7529412f, 0.15294118f, 1.0f);
        CFG.COLOR_PROVINCE_DASHED = new Color(0.04f, 0.04f, 0.04f, 0.64705884f);
        CFG.COLOR_PROVINCE_STRAIGHT = new Color(0.0f, 0.0f, 0.0f, 1.0f);
        CFG.COLOR_PROVINCE_SEABYSEA = new Color(0.94f, 0.94f, 0.95f, 0.07f);
        CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER = new Color(1.0f, 0.91764706f, 0.015686275f, 1.0f);
        CFG.backToMenu = Menu.eMAINMENU;
        CFG.goToMenu = Menu.eMAINMENU;
        CFG.goToMenu2 = Menu.eMAINMENU;
        CFG.CREATE_SCENARIO_GAME_DATA_TAG = null;
        CFG.CREATE_SCENARIO_IS_PART_OF_CAMPAIGN = false;
        CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS = new ArrayList<Integer>();
        CFG.CREATE_SCENARIO_NAME = "";
        CFG.CREATE_SCENARIO_AUTHOR = "";
        CFG.CREATE_SCENARIO_WIKI = "";
        CFG.CREATE_SCENARIO_AGE = 0;
        CFG.iCreateScenario_AssignProvinces_Civ = -1;
        CFG.RELOAD_SCENARIO = false;
        CFG.chosen_AlphabetCharachter = null;
        CFG.sSearch = null;
        CFG.bSetWasteland_AvailableProvinces = true;
        CFG.iNumOfAvailableProvinces = 0;
        CFG.iNumOfAvailableProvincesWidth = 0;
        CFG.iNumOfWastelandProvinces = 0;
        CFG.iNumOfWastelandProvincesWidth = 0;
        CFG.MANAGE_DIPLOMACY_DRAW_HELP_LINE = true;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = 1;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID = 1;
        CFG.MANAGE_DIPLOMACY_CUSTOMIZE_RELATIONS_CIV_ID2 = 0;
        CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1 = -1;
        CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV2 = -1;
        CFG.sAtWar = null;
        CFG.reportData = null;
        CFG.flagManager = new FlagManager();
        CFG.randomGameManager = null;
        CFG.holyRomanEmpire_Manager = null;
        CFG.unionFlagsToGenerate_Manager = new UnionFlagsToGenerate_Manager();
        CFG.timelapseManager = new TimelapseManager();
        CFG.tutorialManager = new TutorialManager();
        CFG.peaceTreatyData = new PeaceTreaty_Data();
        CFG.createVassal_Data = null;
        CFG.tradeRequest = new TradeRequest_GameData();
        CFG.ultimatum = new Ultimatum_GameData();
        CFG.brushTool = false;
        CFG.selectMode = true;
        CFG.COLOR_CITY_NAME = new Color(0.9137255f, 0.9137255f, 0.9137255f, 0.85f);
        CFG.glyphLayout = new GlyphLayout();
        CFG.fontMain = null;
        CFG.fontArmy = null;
        CFG.fontBorder = null;
        CFG.loadedRobotoFont = false;
        CFG.ARMY_HEIGHT = 1;
        CFG.TEXT_HEIGHT = 1;
        CFG.iProvinceNameWidth = -1;
        COLOR_ARMY_BG = new Color(0.0f, 0.0f, 0.0f, 0.8f);
        COLOR_ARMY_CAPITAL_BG = new Color(0.0f, 0.0f, 0.0f, 1.0f);
        COLOR_ARMY_BG_ACTIVE = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        COLOR_ARMY_BG_SEA = new Color(0.05490196f, 0.1254902f, 0.23529412f, 1.0f);
        COLOR_ARMY_BG_ALLIANCE = new Color(0.019607844f, 0.09803922f, 0.1764706f, 1.0f);
        COLOR_ARMY_TEXT_ALLIANCE = new Color(0.98039216f, 0.99607843f, 0.99607843f, 1.0f);
        COLOR_ARMY_BG_VASSAL = new Color(0.078431375f, 0.23529412f, 0.10980392f, 1.0f);
        COLOR_ARMY_BG_MOVEUNITS = new Color(0.129f, 0.078f, 0.063f, 0.9f);
        COLOR_ARMY_TEXT = new Color(0.88235295f, 0.88235295f, 0.27450982f, 1.0f);
        COLOR_ARMY_TEXT_ACTIVE = new Color(0.12156863f, 0.12156863f, 0.12156863f, 1.0f);
        COLOR_ARMY_TEXT_CAPITAL_ACTIVE = new Color(0.99215686f, 0.99607843f, 0.99607843f, 1.0f);
        COLOR_ARMY_TEXT_SEA = new Color(0.8235294f, 0.8235294f, 0.8235294f, 1.0f);
        COLOR_ARMY_TEXT_SEA_ACTIVE = new Color(0.5294118f, 0.54901963f, 0.5686275f, 1.0f);
        COLOR_INGAME_GOLD = new Color(0.87058824f, 0.85882354f, 0.12941177f, 1.0f);
        COLOR_INGAME_GOLD_HOVER = new Color(0.75686276f, 0.75686276f, 0.0f, 1.0f);
        COLOR_INGAME_GOLD_ACTIVE = new Color(0.6901961f, 0.6901961f, 0.0f, 1.0f);
        COLOR_INGAME_MOVEMENT = new Color(0.25882354f, 0.68235296f, 0.9019608f, 1.0f);
        COLOR_INGAME_MOVEMENT_HOVER = new Color(0.2f, 0.6f, 0.8f, 1.0f);
        COLOR_INGAME_MOVEMENT_ACTIVE = new Color(0.16862746f, 0.5411765f, 0.69803923f, 1.0f);
        COLOR_INGAME_MOVEMENT_ZERO = new Color(0.7490196f, 0.18431373f, 0.14117648f, 1.0f);
        COLOR_INGAME_MOVEMENT_ZERO_HOVER = new Color(0.6431373f, 0.10980392f, 0.08235294f, 1.0f);
        COLOR_INGAME_MOVEMENT_ZERO_ACTIVE = new Color(0.56078434f, 0.06666667f, 0.050980393f, 1.0f);
        COLOR_INGAME_DIPLOMACY_POINTS = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        COLOR_INGAME_DIPLOMACY_POINTS_HOVER = new Color(0.7882353f, 0.7882353f, 0.8f, 1.0f);
        COLOR_INGAME_DIPLOMACY_POINTS_ACTIVE = new Color(0.7529412f, 0.7529412f, 0.7529412f, 1.0f);
        COLOR_BG_GAME_MENU_SHADOW = new Color(0.0f, 0.0f, 0.0f, 0.65f);
        CFG.keyboardMessage = "";
        CFG.CIV_FLAG_WIDTH = 27;
        CFG.CIV_FLAG_HEIGHT = 18;
        CFG.FLIP_Y_CIV_FLAG = false;
        CFG.FLIP_Y_CIV_FLAG_COUNTER = 0;
        CFG.flagEditorMode = FlagEditorMode.PENCIL;
        COLOR_INFO_BOX_GRADIENT = new Color(0.126f, 0.149f, 0.227f, 1.0f);
        CFG.dialogType = Dialog.EXIT_GAME;
        CFG.iSelectCivilizationPlayerID = 0;
        CFG.editorAlliancesNames_GameData = null;
        CFG.EDIT_ALLIANCE_NAMES_BUNDLE_ID = 0;
        CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG = null;
        CFG.achievement_Data = null;
        CFG.SERVICE_RIBBON_WIDTH = 58;
        CFG.SERVICE_RIBBON_HEIGHT = 16;
    }
    
    public static class TopBox
    {
        protected int iFlagX;
        protected int iFlagY;
        protected int iCircleShift;
        protected int leftExtraViewPadding;
        
        protected TopBox() {
        }
    }
    
    public enum FlagEditorMode
    {
        PENCIL, 
        PAINT_BUCKET;
    }
    
    protected static class ConfigScenarioInfo
    {
        protected String Age_of_Civilizations;
        protected ArrayList Data_Scenario_Info;
    }
    
    protected static class Data_Scenario_Info
    {
        protected String Name;
        protected String Author;
        protected String Wiki;
        protected int Civs;
        protected int Age;
        protected int Year;
        protected int Month;
        protected int Day;
    }
    
    protected static class ConfigAlliancesData
    {
        protected String Age_of_Civilizations;
        protected ArrayList Data_Random_Alliance_Names;
    }
    
    protected static class Data_Random_Alliance_Names
    {
        protected String Tag;
        protected boolean Enabled;
    }
    
    interface Keyboard_Action_Write
    {
        void action(final String p0);
    }
    
    interface Keyboard_Action
    {
        void action();
    }
    
    interface RenderUpdate
    {
        void update(final boolean p0);
    }

    public static int NUCLEARAGE = 1600;
}
