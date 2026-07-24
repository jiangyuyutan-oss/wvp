// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

class Menu_CreateScenario_Settings extends SliderMenu
{
    private String sName;
    private String sAuthor;
    private String sWiki;
    private int iWikiWidth;
    private static Image previewImage;
    
    protected Menu_CreateScenario_Settings() {
        this.iWikiWidth = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Menu("", CFG.PADDING * 2, 0, CFG.PADDING * 3, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected String getTextToDraw() {
                return Menu_CreateScenario_Settings.this.sName + ": " + super.getText();
            }
            
            @Override
            protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                if (isActive) {
                    oSB.setColor(0.981f, 0.981f, 0.981f, 0.65f);
                }
                else {
                    oSB.setColor(0.019f, 0.024f, 0.03f, 0.65f);
                }
                ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
                ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getHeight() / 2, this.getHeight(), false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + this.getHeight() - this.getHeight() / 4 + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
                if (isActive) {
                    oSB.setColor(0.0f, 0.0f, 0.0f, 1.0f);
                }
                else {
                    oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
                }
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ScenarioName") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Menu("", CFG.PADDING * 2, 0, CFG.BUTTON_HEIGHT + CFG.PADDING * 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, true) {
            @Override
            protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                if (isActive) {
                    oSB.setColor(0.981f, 0.981f, 0.981f, 0.65f);
                }
                else {
                    oSB.setColor(0.019f, 0.024f, 0.03f, 0.65f);
                }
                ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
                ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getHeight() / 2, this.getHeight(), false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + this.getHeight() - this.getHeight() / 4 + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
                if (isActive) {
                    oSB.setColor(0.0f, 0.0f, 0.0f, 1.0f);
                }
                else {
                    oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
                }
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DateAndAgeOfScenario") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.gameAges.getAge(CFG.CREATE_SCENARIO_AGE).getName()));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Date") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(Game_Calendar.getCurrentDate(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Menu("", CFG.PADDING * 2, 0, CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 3, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, true) {
            @Override
            protected String getTextToDraw() {
                return Menu_CreateScenario_Settings.this.sAuthor + ": " + super.getText();
            }
            
            @Override
            protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                if (isActive) {
                    oSB.setColor(0.981f, 0.981f, 0.981f, 0.65f);
                }
                else {
                    oSB.setColor(0.019f, 0.024f, 0.03f, 0.65f);
                }
                ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
                ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getHeight() / 2, this.getHeight(), false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4, false, false);
                ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + this.getHeight() - this.getHeight() / 4 + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
                if (isActive) {
                    oSB.setColor(0.0f, 0.0f, 0.0f, 1.0f);
                }
                else {
                    oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
                }
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AuthorOfScenario") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 5 + CFG.PADDING * 6, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 5 + CFG.PADDING * 7, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 0, 1000, CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals() / 25) {
            @Override
            protected String getDrawText() {
                return super.getText() + this.getCurrent() * 25;
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_StartingArmyInCapitals(nCurrent * 25);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 5 + CFG.PADDING * 6, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 7, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 8, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 1, 2000, CFG.game.getGameScenarios().getScenario_StartingPopulation() / 100) {
            @Override
            protected String getDrawText() {
                return super.getText() + this.getCurrent() * 100;
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected Color getColorLEFT() {
                return CFG.COLOR_POPULATION[CFG.COLOR_POPULATION.length - 1];
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_StartingPopulation(nCurrent * 100);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 7, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 8, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 9, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 1, 1000, CFG.game.getGameScenarios().getScenario_StartingEconomy() / 100) {
            @Override
            protected String getDrawText() {
                return super.getText() + this.getCurrent() * 100;
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected Color getColorLEFT() {
                return CFG.COLOR_ECONOMY[CFG.COLOR_ECONOMY.length - 1];
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_StartingEconomy(nCurrent * 100);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 8, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu_Descripted(CFG.langManager.get("ChangeDiplomaticRelationsBetweenCivilizations"), null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 4 + CFG.PADDING * 5, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ChangeDiplomaticRelationsBetweenCivilizations") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.top_diplomacy_points).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.top_diplomacy_points).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.top_diplomacy_points).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.technology).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.technology).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.technology).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 9 + CFG.PADDING * 10, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Transparent(CFG.PADDING, CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_HEIGHT * 3, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Civilizations") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.game.getCivsSize() - 1), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Menu(null, -1, 0, CFG.BUTTON_HEIGHT * 17 + CFG.PADDING * 18, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                if (CFG.palletManager.getActivePalletID() == 0) {
                    CFG.palletManager.drawSampleColors_Standard(oSB, this.getPosX() + this.getWidth() / 2 - CFG.BUTTON_WIDTH - CFG.BUTTON_WIDTH / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.getHeight() / 4 + Menu_CreateScenario_Settings.this.getMenuPosY(), CFG.BUTTON_WIDTH * 3, this.getHeight() / 2, CFG.palletManager.getActivePalletID(), isActive);
                }
                else {
                    CFG.palletManager.drawSampleColors(oSB, this.getPosX() + this.getWidth() / 2 - CFG.BUTTON_WIDTH - CFG.BUTTON_WIDTH / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.getHeight() / 4 + Menu_CreateScenario_Settings.this.getMenuPosY(), CFG.BUTTON_WIDTH * 3, this.getHeight() / 2, CFG.palletManager.getActivePalletID() - 1, isActive);
                }
                CFG.fontMain.getData().setScale(0.8f);
                if (isActive) {
                    CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.8f) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f) / 2 + iTranslateY, this.getColor(isActive));
                }
                else {
                    CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.8f) / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f) / 2 + iTranslateY, this.getColor(isActive));
                }
                CFG.fontMain.getData().setScale(1.0f);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DefaultSetOfCivilizationsColorsInAScenario") + ".", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 9, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 10, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, -200, 1500, CFG.game.getGameScenarios().getScenario_StartingMoney() / 50) {
            @Override
            protected String getDrawText() {
                return super.getText() + this.getCurrent() * 50;
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected Color getColorLEFT() {
                return new Color(0.15686275f, 0.50980395f, 0.26666668f, 1.0f);
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_StartingMoney(nCurrent * 50);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 9, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 14 + CFG.PADDING * 15, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.top_gold).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.top_gold).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.top_gold).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 12 + CFG.PADDING * 13, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 15 + CFG.PADDING * 16, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.happiness).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.happiness).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.happiness).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 13 + CFG.PADDING * 14, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.hre_flag).draw(oSB, this.getPosX() + this.getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.hre_flag).getHeight() + this.getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.flag_rect).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 10 + CFG.PADDING * 11, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.time).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.time).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.time).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 11 + CFG.PADDING * 12, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.time).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.time).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.time).getHeight() / 2 + iTranslateY);
                super.drawText(oSB, iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu(null, (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * 16 + CFG.PADDING * 17, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                ImageManager.getImage(Images.wikipedia).draw(oSB, this.getPosX() + this.getTextPos() / 2 - ImageManager.getImage(Images.wikipedia).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.wikipedia).getHeight() / 2 + iTranslateY);
                CFG.drawText(oSB, Menu_CreateScenario_Settings.this.sWiki, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.TEXT_HEIGHT / 2 + iTranslateY, this.getColor(isActive));
                super.drawText(oSB, Menu_CreateScenario_Settings.this.iWikiWidth + iTranslateX, iTranslateY, isActive);
            }
        });
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 18 + CFG.PADDING * 19, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 18 + CFG.PADDING * 20, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 10, 200, 100 + (int)(CFG.game.getGameScenarios().getScenario_PopulationGrowthRate_Modifier() * 100.0f)) {
            @Override
            protected String getDrawText() {
                return super.getText() + ((this.getCurrent() - 100 >= 0) ? "+" : "") + (this.getCurrent() - 100) + "%";
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_PopulationGrowthRate_Modifier((nCurrent - 100) / 100.0f);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 18 + CFG.PADDING * 19, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 19 + CFG.PADDING * 20, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 19 + CFG.PADDING * 21, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 10, 200, 100 + (int)(CFG.game.getGameScenarios().getScenario_EconomyGrowthRate_Modifier() * 100.0f)) {
            @Override
            protected String getDrawText() {
                return super.getText() + ((this.getCurrent() - 100 >= 0) ? "+" : "") + (this.getCurrent() - 100) + "%";
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_EconomyGrowthRate_Modifier((nCurrent - 100) / 100.0f);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 19 + CFG.PADDING * 20, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 20 + CFG.PADDING * 21, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Slider(null, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 20 + CFG.PADDING * 22, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 15, 200, 100 + (int)(CFG.game.getGameScenarios().getScenario_DiseasesDeathRate_Modifier() * 100.0f)) {
            @Override
            protected String getDrawText() {
                return super.getText() + ((this.getCurrent() - 100 >= 0) ? "+" : "") + (this.getCurrent() - 100) + "%";
            }
            
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
                ImageManager.getImage(Images.btn_menu_1_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, this.getWidth());
                super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
            }
            
            @Override
            protected void setCurrent(final int nCurrent) {
                CFG.game.getGameScenarios().setScenario_DiseasesDeathRate_Modifier((nCurrent - 100) / 100.0f);
                super.setCurrent(nCurrent);
            }
        });
        menuElements.add(new Button_Menu_ReflectedBG("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT * 20 + CFG.PADDING * 21, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - (CFG.BUTTON_HEIGHT + CFG.PADDING * 2), menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.sName = CFG.langManager.get("ScenarioName");
        this.sAuthor = CFG.langManager.get("Author");
        this.sWiki = CFG.langManager.get("Wiki") + ": ";
        try {
            CFG.glyphLayout.setText(CFG.fontMain, this.sWiki);
            this.iWikiWidth = (int)CFG.glyphLayout.width;
        }
        catch (NullPointerException ex) {
            this.iWikiWidth = 0;
        }
        catch (IndexOutOfBoundsException ex2) {
            this.iWikiWidth = 0;
        }
        this.getMenuElement(0).setText(CFG.CREATE_SCENARIO_NAME);
        this.getMenuElement(1).setText(CFG.gameAges.getAge(CFG.CREATE_SCENARIO_AGE).getName() + " [" + Game_Calendar.currentDay + " " + Game_Calendar.getMonthName(Game_Calendar.currentMonth) + " " + CFG.gameAges.getYear(Game_Calendar.currentYear) + "]");
        this.getMenuElement(2).setText(CFG.CREATE_SCENARIO_AUTHOR);
        this.getMenuElement(4).setText(CFG.langManager.get("StartingArmyInCapitals") + ": ");
        this.getMenuElement(7).setText(CFG.langManager.get("StartingPopulation") + ": ");
        this.getMenuElement(10).setText(CFG.langManager.get("StartingEconomy") + ": ");
        this.getMenuElement(12).setText(CFG.langManager.get("ManageDiplomacy"));
        this.getMenuElement(13).setText(CFG.langManager.get("TechnologyLevels"));
        this.getMenuElement(14).setText(CFG.langManager.get("SetUpArmy"));
        this.getMenuElement(16).setText(CFG.langManager.get("PalletCivColors"));
        this.getMenuElement(18).setText(CFG.langManager.get("StartingMoney") + ": ");
        this.getMenuElement(20).setText(CFG.langManager.get("StartingMoney"));
        this.getMenuElement(21).setText(CFG.langManager.get("Cores") + ", " + CFG.langManager.get("Population"));
        this.getMenuElement(22).setText(CFG.langManager.get("Happiness"));
        this.getMenuElement(23).setText(CFG.langManager.get("HolyRomanEmpire"));
        this.getMenuElement(24).setText(CFG.langManager.get("SetEvents"));
        this.getMenuElement(25).setText(CFG.langManager.get("Colonization"));
        this.getMenuElement(26).setText(CFG.CREATE_SCENARIO_WIKI);
        this.getMenuElement(28).setText(CFG.langManager.get("PopulationGrowthModifier") + ": ");
        this.getMenuElement(31).setText(CFG.langManager.get("EconomyGrowthModifier") + ": ");
        this.getMenuElement(34).setText(CFG.langManager.get("DiseasesDeathRate") + ": ");
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.45f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.32f));
        ImageManager.getImage(Images.patt2).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) - ImageManager.getImage(Images.patt2).getHeight() + iTranslateY, this.getWidth(), CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2);
        oSB.setColor(new Color(0.0f, 0.01f, 0.012f, 0.75f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.BUTTON_HEIGHT / 2);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) + CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2 - CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.BUTTON_HEIGHT / 2, false, true);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) + CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2 - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.6f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) - ImageManager.getImage(Images.pix255_255_255).getHeight() - 1 + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, -CFG.PADDING + this.getMenuPosY() + (this.getMenuElement(0).getPosY() - CFG.PADDING) + CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 2 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
        try {
            oSB.setColor(Color.BLACK);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, Menu_CreateScenario_Settings.previewImage.getWidth(), Menu_CreateScenario_Settings.previewImage.getHeight());
            oSB.setColor(Color.WHITE);
            Menu_CreateScenario_Settings.previewImage.draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - Menu_CreateScenario_Settings.previewImage.getHeight() + iTranslateY, (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE), (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE), false, true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight());
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING * 2 + (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight(), true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), false, true);
            CFG.map.getMapBG().getMinimap().draw2(oSB, this.getPosX() + CFG.PADDING * 2 + (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getWidth() + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - CFG.map.getMapBG().getMinimap().getHeight() + (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE) - CFG.map.getMapBG().getMinimap().getHeight() + iTranslateY, CFG.map.getMapBG().getMinimap().getWidth(), CFG.map.getMapBG().getMinimap().getHeight(), true, true);
            oSB.setColor(CFG.COLOR_MINIMAP_BORDER);
            CFG.drawRect(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - 1 + iTranslateY, (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE), (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE));
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
            CFG.drawRect(oSB, this.getPosX() + 1 + CFG.PADDING * 2 + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() + iTranslateY, (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) - 2, (int)(Menu_CreateScenario_Settings.previewImage.getHeight() * CFG.GUI_SCALE) - 2);
            oSB.setColor(Color.WHITE);
        }
        catch (NullPointerException ex) {
            Menu_CreateScenario_Settings.previewImage = CFG.map.getMapBG().getScenarioMinimapPreviewTexture(oSB);
            oSB.setColor(Color.BLACK);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, 0, -ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_CreateScenario_Settings.previewImage.getWidth(), Menu_CreateScenario_Settings.previewImage.getHeight());
            oSB.setColor(Color.WHITE);
            this.getMenuElement(0).setPosX(CFG.PADDING * 2 + (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) + 1);
            this.getMenuElement(0).setWidth(CFG.GAME_WIDTH - this.getMenuElement(0).getPosX());
            this.getMenuElement(1).setPosX(CFG.PADDING * 2 + (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) + 1);
            this.getMenuElement(1).setWidth(CFG.GAME_WIDTH - this.getMenuElement(1).getPosX());
            this.getMenuElement(2).setPosX(CFG.PADDING * 2 + (int)(Menu_CreateScenario_Settings.previewImage.getWidth() * CFG.GUI_SCALE) + 1);
            this.getMenuElement(2).setWidth(CFG.GAME_WIDTH - this.getMenuElement(2).getPosX());
            this.getMenuElement(15).setPosX(CFG.PADDING * 2);
            this.getMenuElement(15).setHeight(Menu_CreateScenario_Settings.previewImage.getHeight());
            this.getMenuElement(15).setWidth(Menu_CreateScenario_Settings.previewImage.getWidth());
        }
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    protected static final void disposePreview() {
        if (Menu_CreateScenario_Settings.previewImage != null) {
            Menu_CreateScenario_Settings.previewImage.getTexture().dispose();
            Menu_CreateScenario_Settings.previewImage = null;
        }
    }
    
    private final void updateStartingArmyInCapitals(final int nArmyBefore) {
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getCapitalProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getCivID() == i && CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).getArmy(0) == nArmyBefore) {
                CFG.game.getProvince(CFG.game.getCiv(i).getCapitalProvinceID()).updateArmy(CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals());
            }
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                CFG.showKeyboard();
            }
            case 1: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.backToMenu = Menu.eCREATE_SCENARIO_SETTINGS;
                CFG.menuManager.setViewID(Menu.eSCENARIO_AGE);
                CFG.menuManager.updateSelecetScenarioAge_Slider();
            }
            case 2: {
                CFG.showKeyboard();
            }
            case 3: {
                final int nBefore = CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals();
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
                this.updateStartingArmyInCapitals(nBefore);
            }
            case 4: {
                final int nBefore2 = CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals();
                CFG.game.getGameScenarios().setScenario_StartingArmyInCapitals(this.getMenuElement(iID).getCurrent() * 25);
                this.updateStartingArmyInCapitals(nBefore2);
            }
            case 5: {
                final int nBefore3 = CFG.game.getGameScenarios().getScenario_StartingArmyInCapitals();
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
                this.updateStartingArmyInCapitals(nBefore3);
            }
            case 6: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 7: {
                CFG.game.getGameScenarios().setScenario_StartingPopulation(this.getMenuElement(iID).getCurrent() * 100);
            }
            case 8: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            case 9: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 10: {
                CFG.game.getGameScenarios().setScenario_StartingEconomy(this.getMenuElement(iID).getCurrent() * 100);
            }
            case 11: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            case 12: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.game.setActiveProvinceID(-1);
                CFG.menuManager.rebuildManageDiplomacy_Alliances();
                CFG.chosen_AlphabetCharachter = null;
                CFG.resetManageDiplomacyIDs();
                CFG.backToMenu = Menu.eCREATE_SCENARIO_SETTINGS;
                CFG.menuManager.setViewID(Menu.eMANAGE_DIPLOMACY);
                Game_Render_Province.updateDrawProvinces();
                CFG.map.getMapTouchManager().update_ExtraAction();
            }
            case 13: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.iCreateScenario_AssignProvinces_Civ = 0;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_TECHNOLOGY_LEVELS);
                CFG.VIEW_SHOW_VALUES = true;
                for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (CFG.game.getProvince(i).getIsCapital()) {
                        CFG.game.getProvince(i).getArmy_Obj(0).updateArmyWidth(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getTechnologyLevel());
                    }
                }
                Game_Render_Province.updateDrawProvinces();
            }
            case 14: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.game.checkArmies();
                CFG.game.setActiveProvinceID(-1);
                CFG.game.getSelectedProvinces().clearSelectedProvinces();
                try {
                    CFG.menuManager.setVisible_CreateScenario_SetUpArmies_Neutral(false);
                    CFG.menuManager.setVisible_CreateScenario_SetUpArmies_Civs(false);
                    CFG.menuManager.setVisible_CreateScenario_SetUpArmies_Sliders(false);
                }
                catch (IndexOutOfBoundsException ex) {}
                CFG.MANAGE_DIPLOMACY_CUSTOMIZE_ALLIANCE_ID = 100000;
                CFG.game.sortCivilizationsAZ();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_SET_UP_ARMY);
            }
            case 15: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_PREVIEW);
            }
            case 16: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_PALLET_OF_COLORS);
            }
            case 17: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 18: {
                CFG.game.getGameScenarios().setScenario_StartingMoney(this.getMenuElement(iID).getCurrent() * 50);
            }
            case 19: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            case 20: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.iCreateScenario_AssignProvinces_Civ = 0;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_STARTING_MONEY);
                CFG.VIEW_SHOW_VALUES = true;
                for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (CFG.game.getProvince(i).getIsCapital()) {
                        CFG.game.getProvince(i).getArmy_Obj(0).updateArmyWidth((int)((CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getMoney() == -999999L) ? CFG.game.getGameScenarios().getScenario_StartingMoney() : CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getMoney()));
                    }
                }
                Game_Render_Province.updateDrawProvinces();
            }
            case 21: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.game.setActiveProvinceID(-1);
                CFG.game.getSelectedProvinces().clearSelectedProvinces();
                CFG.selectMode = true;
                CFG.brushTool = false;
                CFG.VIEW_SHOW_VALUES = true;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_CORES);
            }
            case 22: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_HAPPINESS);
                for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (CFG.game.getProvince(i).getIsCapital()) {
                        CFG.game.getProvince(i).getArmy_Obj(0).updateArmyWidth(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getHappiness() + "%");
                    }
                }
                Game_Render_Province.updateDrawProvinces();
            }
            case 23: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.game.setActiveProvinceID(-1);
                CFG.game.getSelectedProvinces().clearSelectedProvinces();
                CFG.selectMode = true;
                CFG.brushTool = false;
                CFG.VIEW_SHOW_VALUES = true;
                for (int i = 0; i < CFG.holyRomanEmpire_Manager.getHRE().getProvincesSize(); ++i) {
                    CFG.game.getSelectedProvinces().addProvince(CFG.holyRomanEmpire_Manager.getHRE().getProvinces(i));
                }
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_HOLY_ROMAN_EMPIRE);
                CFG.toast.setInView(this.getMenuElement(iID).getText(), HolyRomanEmpire_Manager.oColorHRE);
            }
            case 24: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.eventsManager.lCreateScenario_Event = new Event_GameData();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS);
            }
            case 25: {
                CFG.menuManager.saveCreateScenarioSettings_Data();
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_COLONIZATION);
            }
            case 26: {
                CFG.showKeyboard();
            }
            case 27: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 28: {
                CFG.game.getGameScenarios().setScenario_PopulationGrowthRate_Modifier((this.getMenuElement(iID).getCurrent() - 100) / 100.0f);
            }
            case 29: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            case 30: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 31: {
                CFG.game.getGameScenarios().setScenario_EconomyGrowthRate_Modifier((this.getMenuElement(iID).getCurrent() - 100) / 100.0f);
            }
            case 32: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            case 33: {
                this.getMenuElement(iID + 1).setCurrent(this.getMenuElement(iID + 1).getCurrent() - 1);
            }
            case 34: {
                CFG.game.getGameScenarios().setScenario_DiseasesDeathRate_Modifier((this.getMenuElement(iID).getCurrent() - 100) / 100.0f);
            }
            case 35: {
                this.getMenuElement(iID - 1).setCurrent(this.getMenuElement(iID - 1).getCurrent() + 1);
            }
            default: {}
        }
    }
    
    static {
        Menu_CreateScenario_Settings.previewImage = null;
    }
}
