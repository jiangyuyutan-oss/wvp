// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.Random;
import com.badlogic.gdx.graphics.Color;
import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_Games extends SliderMenu
{
    protected Menu_Games() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempMenuWidth = Menu_Games_Title.getMenuWidth();
        int tY = 0;
        menuElements.add(new Text(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT * 3 / 4) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                CFG.drawRect_InfoBox_Right_Title(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, this.getWidth(), this.getHeight());
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawTextWithShadow(oSB, this.getText(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.8f) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f) / 2 + iTranslateY, CFG.COLOR_TEXT_CIV_INFO_TITLE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_Descripted(CFG.map.getMapAuthor(CFG.map.getActiveMapID()), CFG.langManager.get("MapType") + ": " + CFG.map.getMapName(CFG.map.getActiveMapID()), (int)(50.0f * CFG.GUI_SCALE), 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.map.getMapName_Just(CFG.map.getActiveMapID()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Provinces") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapID()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("LandProvinces") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.countLandProvinces(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SeaProvinces") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.countSeaProvinces(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected boolean getClickable() {
                return SaveManager.gameCanBeContinued;
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale_Important(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get(CFG.game.getGameScenarios().getScenarioName(CFG.game.getScenarioID())), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(Game_Calendar.getCurrentDate(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.gameAges.getAge(CFG.game.getGameScenarios().getScenarioAge(CFG.game.getScenarioID())).getName()));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Civilizations") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getGameScenarios().getNumOfCivs(CFG.game.getScenarioID()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Author") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getGameScenarios().getScenarioAuthor(CFG.game.getScenarioID()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void buildElementHover() {
                try {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("RandomGame"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.dice, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
                catch (IndexOutOfBoundsException ex) {
                    this.menuElementHover = null;
                }
            }
            
            @Override
            protected int getSFX() {
                return SoundsManager.SOUND_RANDOM;
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale_Important(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true) {});
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, false));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, false));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu_LR_MainMenu_TextScale(null, -1, 0, tY, tempMenuWidth, CFG.BUTTON_HEIGHT, false));
        tY += menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING;
        this.initMenu(null, CFG.GAME_WIDTH - tempMenuWidth, 0, tempMenuWidth, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, menuElements);
        this.updateLanguage();
        CFG.lCreateScenario_UndoAssignProvincesCivID = new ArrayList<Undo_AssignProvinceCiv>();
        CFG.lCreateScenario_UndoWastelandProvinces = new ArrayList<Integer>();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Games"));
        this.getMenuElement(2).setText(CFG.langManager.get("LoadGame"));
        this.getMenuElement(3).setText(CFG.langManager.get("ContinueGame"));
        this.getMenuElement(4).setText(CFG.langManager.get("NewGame"));
        this.getMenuElement(5).setText(CFG.langManager.get("AgeofCivilizations"));
        this.getMenuElement(6).setText(CFG.langManager.get("Tutorial"));
        this.getMenuElement(7).setText(CFG.langManager.get("Achievements"));
        this.getMenuElement(8).setText(CFG.langManager.get("HallofFame"));
        this.getMenuElement(9).setText(CFG.langManager.get("Leaderboards"));
        this.getMenuElement(10).setText(CFG.langManager.get("Statistics"));
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        CFG.map.getIcon(CFG.map.getActiveMapID()).draw(oSB, this.getPosX() + this.getMenuElement(1).getTextPos() / 2 - CFG.map.getIcon(CFG.map.getActiveMapID()).getWidth() / 2 + iTranslateX, this.getMenuElement(1).getPosY() + this.getMenuElement(1).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + this.getMenuPosY() - CFG.map.getIcon(CFG.map.getActiveMapID()).getHeight() + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        CFG.setRender_3(true);
        if ((Map.GAME_CRASHED_LOADED_MIN_SCALE || CFG.map.getMapBG().getMapScale() <= 1) && CFG.map.getMapBG().getMapScale() == 1 && !CFG.toast.getInView()) {
            final List<String> nMess = new ArrayList<String>();
            final List<Color> nCol = new ArrayList<Color>();
            nMess.add("Game crashed while loading");
            nCol.add(CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            nMess.add("-- Loaded minimum scale of map --");
            nCol.add(CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            nMess.add("Go to: Map: XX -> Earth: -> Scale X5");
            nCol.add(Color.WHITE);
            CFG.toast.setInView(nMess, nCol);
            CFG.toast.setTimeInView(6000);
        }
    }
    
    protected static final void clickNewGame() {
        if (CFG.SPECTATOR_MODE) {
            CFG.SPECTATOR_MODE = false;
            CFG.FOG_OF_WAR = 2;
        }
        CFG.SANDBOX_MODE = false;
        CFG.RANDOM_PLACMENT = false;
        CFG.RANDOM_FILL = false;
        Game_Calendar.GAME_SPEED = 1.0f;
        Game_Calendar.AI_AGGRESSIVNESS = 1.25f;
        CFG.menuManager.setViewID(Menu.eCREATE_NEW_GAME);
        CFG.menuManager.setVisible_CreateNewGame_Options(false);
        CFG.menuManager.setVisible_CreateNewGame_CivInfo(true);
    }
    
    protected static final void clickRandomGame() {
        CFG.randomGameManager = new RandomGame_Manager();
        Game_Calendar.GAME_SPEED = 1.0f;
        CFG.RANDOM_PLACMENT = false;
        CFG.RANDOM_FILL = false;
        CFG.TOTAL_WAR_MODE = false;
        Game_Calendar.currentYear = -4000 - CFG.oR.nextInt(1000);
        Game_Calendar.currentDay = 15;
        Game_Calendar.currentMonth = 5;
        Game_Calendar.CURRENT_AGEID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
        Game_Calendar.ENABLE_COLONIZATION = false;
        Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = false;
        CFG.FOG_OF_WAR = 2;
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!CFG.game.getProvince(i).getSeaProvince()) {
                CFG.game.getProvince(i).setWasteland(-1);
            }
        }
        final Random oR = new Random();
        try {
            CFG.randomGameManager.setCivilizationsSize(Math.min((int)Math.max(Menu_RandomGame_Settings.getCivMax() * 0.1f, 2.0f) + oR.nextInt((int)(Menu_RandomGame_Settings.getCivMax() * 0.1f)), Menu_RandomGame_Settings.getCivMax()));
        }
        catch (IllegalArgumentException ex) {
            CFG.randomGameManager.setCivilizationsSize(3);
        }
        CFG.game.getGameScenarios().setScenario_StartingArmyInCapitals(75);
        CFG.randomGameManager.setNeutralArmy(30);
        CFG.game.getGameScenarios().setScenario_StartingPopulation(21000);
        CFG.game.getGameScenarios().setScenario_StartingEconomy(9750);
        CFG.game.getGameScenarios().setScenario_StartingMoney(50);
        CFG.menuManager.setViewID(Menu.eCREATE_RANDOM_GAME);
        CFG.menuManager.rebuildCreateRandomGame_Settings();
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 1: {
                CFG.backToMenu = Menu.eGAMES;
                CFG.menuManager.setViewID(Menu.eSELECT_MAP_TYPE);
                break;
            }
            case 2: {
                CFG.menuManager.setViewID(Menu.eLOADGAME);
                CFG.menuManager.setOrderOfMenu_LoadGame();
                break;
            }
            case 3: {
                CFG.menuManager.setViewID(Menu.eINGAME);
                CFG.menuManager.setVisible_InGame_Options(false);
                try {
                    if (!CFG.SPECTATOR_MODE && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID() >= 0) {
                        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID());
                        CFG.game.setActiveProvinceID(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCapitalProvinceID());
                    }
                }
                catch (IndexOutOfBoundsException ex) {}
                break;
            }
            case 4: {
                if (SaveManager.gameCanBeContinued) {
                    CFG.setDialogType(Dialog.ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST);
                    break;
                }
                clickNewGame();
                break;
            }
            case 5: {
                if (SaveManager.gameCanBeContinued) {
                    CFG.setDialogType(Dialog.ALL_NOT_SAVED_PROGRESS_WILL_BE_LOST2);
                    break;
                }
                clickRandomGame();
                break;
            }
            case 6: {
                CFG.setDialogType(Dialog.START_TUTORIAL);
                break;
            }
            case 7: {
                CFG.menuManager.setViewID(Menu.eACHIEVEMENTS);
                break;
            }
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_Games();
    }
}
