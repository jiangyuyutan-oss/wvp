// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_FlagAction_Bot_Right_Right extends SliderMenu
{
    protected static int iViewMode;
    protected static final int iViewsSize = 3;
    protected static int iSort;
    protected static long lTime;
    
    protected static final String getViewName() {
        switch (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode) {
            case 0: {
                return CFG.langManager.get("Provinces");
            }
            case 1: {
                return CFG.langManager.get("Population");
            }
            case 2: {
                return CFG.langManager.get("TechnologyLevel");
            }
            case 3: {
                return CFG.langManager.get("RankScore");
            }
            default: {
                return CFG.langManager.get("Provinces");
            }
        }
    }
    
    protected Menu_InGame_FlagAction_Bot_Right_Right() {
        int tempHeight = 0;
        int tempWidth = 0;
        if (CFG.isAndroid() && CFG.LANDSCAPE) {
            tempHeight = CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4) - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT / 2;
            tempWidth = CFG.GAME_WIDTH - CFG.GAME_WIDTH * 2 / 5 - CFG.PADDING * 2;
        }
        else {
            tempHeight = CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4) - CFG.map.getMapBG().getMinimapHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT / 2;
            tempWidth = CFG.GAME_WIDTH - CFG.GAME_WIDTH * 2 / 5 - CFG.PADDING * 2;
        }
        int tY = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Statistics_Title("<", -1, 1, tY, (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2f), CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Previous"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - 1 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected void actionElement(final int iID) {
                if (--Menu_InGame_FlagAction_Bot_Right_Right.iViewMode < 0) {
                    Menu_InGame_FlagAction_Bot_Right_Right.iViewMode = 3;
                }
                CFG.menuManager.rebuildInGame_FlagActionRightBoth();
            }
        });
        menuElements.add(new Button_Statistics_Title(getViewName(), -1, 1 + (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2f), tY, (int)(tempWidth - tempWidth * 7 / 10 - 3 - Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2f) * 2.0), CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                CFG.menuManager.rebuildInGame_FlagActionRightLeft();
            }
        });
        menuElements.add(new Button_Statistics_Title(">", -1, 1 + (int)(tempWidth - tempWidth * 7 / 10 - 3 - Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2f)), tY, (int)Math.ceil((tempWidth - tempWidth * 7 / 10 - 3) * 0.2f), CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Next"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getHeight());
                oSB.setColor(Color.WHITE);
            }
            
            @Override
            protected void actionElement(final int iID) {
                if (++Menu_InGame_FlagAction_Bot_Right_Right.iViewMode > 3) {
                    Menu_InGame_FlagAction_Bot_Right_Right.iViewMode = 0;
                }
                CFG.menuManager.rebuildInGame_FlagActionRightBoth();
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Name"), CFG.PADDING * 2, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT + CFG.PADDING * 4) {
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 0) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortBy") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                if (Menu_InGame_FlagAction_Bot_Right_Right.iSort != 0) {
                    Menu_InGame_FlagAction_Bot_Right_Right.iSort = 0;
                    CFG.menuManager.rebuildInGame_FlagActionRightRight();
                }
            }
        });
        menuElements.add(new Button_Statistics_Title(getViewName(), CFG.PADDING * 2, (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1, tY, tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3, CFG.TEXT_HEIGHT + CFG.PADDING * 4) {
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 1) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
            }
            
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SortBy") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected void actionElement(final int iID) {
                if (Menu_InGame_FlagAction_Bot_Right_Right.iSort != 1) {
                    Menu_InGame_FlagAction_Bot_Right_Right.iSort = 1;
                    CFG.menuManager.rebuildInGame_FlagActionRightRight();
                }
            }
        });
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 0) {
            final List<Integer> tSorted = new ArrayList<Integer>();
            if (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 0) {
                for (int i = 0; i < CFG.game.getSortedCivsSize(); ++i) {
                    tSorted.add(CFG.game.getSortedCivsAZ(i));
                }
            }
            else {
                final List<Integer> tempCivs = new ArrayList<Integer>();
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(j).getNumOfProvinces() > 0) {
                        tempCivs.add(j);
                    }
                }
                while (tempCivs.size() > 0) {
                    int tBest = 0;
                    for (int k = 1; k < tempCivs.size(); ++k) {
                        if (CFG.game.getCiv(tempCivs.get(k)).getNumOfProvinces() > CFG.game.getCiv(tempCivs.get(tBest)).getNumOfProvinces()) {
                            tBest = k;
                        }
                    }
                    tSorted.add(tempCivs.get(tBest));
                    tempCivs.remove(tBest);
                }
            }
            for (int i = 0; i < tSorted.size(); ++i) {
                menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? tSorted.get(i) : -1, (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? ("" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName()) : ("" + (i + 1) + ". " + CFG.langManager.get("Undiscovered")), CFG.PADDING, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                    @Override
                    protected Color getColor(final boolean isActive) {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                    
                    @Override
                    protected void actionElement(final int iID) {
                        if (this.getCurrent() >= 0) {
                            CFG.menuManager.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurrent());
                        }
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        if (this.getCurrent() >= 0) {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        else {
                            MenuElement_Hover_v2.resetAnimation_2();
                            this.menuElementHover = null;
                        }
                    }
                });
                menuElements.add(new Button_Statistics("" + CFG.game.getCiv(tSorted.get(i)).getNumOfProvinces(), CFG.PADDING, (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1, tY, tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {});
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 1) {
            final List<Integer> tSorted = new ArrayList<Integer>();
            if (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 0) {
                for (int i = 0; i < CFG.game.getSortedCivsSize(); ++i) {
                    tSorted.add(CFG.game.getSortedCivsAZ(i));
                }
            }
            else {
                final List<Integer> tempCivs = new ArrayList<Integer>();
                final List<Integer> tempCivsPop = new ArrayList<Integer>();
                for (int l = 1; l < CFG.game.getCivsSize(); ++l) {
                    if (CFG.game.getCiv(l).getNumOfProvinces() > 0) {
                        tempCivs.add(l);
                        tempCivsPop.add(CFG.game.getCiv(l).countPopulation());
                    }
                }
                while (tempCivs.size() > 0) {
                    int tBest2 = 0;
                    for (int m = 1; m < tempCivs.size(); ++m) {
                        if (tempCivsPop.get(m) > tempCivsPop.get(tBest2)) {
                            tBest2 = m;
                        }
                    }
                    tSorted.add(tempCivs.get(tBest2));
                    tempCivs.remove(tBest2);
                    tempCivsPop.remove(tBest2);
                }
            }
            for (int i = 0; i < tSorted.size(); ++i) {
                menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? tSorted.get(i) : -1, (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? ("" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName()) : ("" + (i + 1) + ". " + CFG.langManager.get("Undiscovered")), CFG.PADDING, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                    @Override
                    protected Color getColor(final boolean isActive) {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                    
                    @Override
                    protected void actionElement(final int iID) {
                        if (this.getCurrent() >= 0) {
                            CFG.menuManager.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurrent());
                        }
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        if (this.getCurrent() >= 0) {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        else {
                            MenuElement_Hover_v2.resetAnimation_2();
                            this.menuElementHover = null;
                        }
                    }
                });
                menuElements.add(new Button_Statistics("" + CFG.getNumberWithSpaces("" + CFG.game.getCiv(tSorted.get(i)).countPopulation()), CFG.PADDING, (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1, tY, tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {});
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 2) {
            final List<Integer> tSorted = new ArrayList<Integer>();
            if (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 0) {
                for (int i = 0; i < CFG.game.getSortedCivsSize(); ++i) {
                    tSorted.add(CFG.game.getSortedCivsAZ(i));
                }
            }
            else {
                final List<Integer> tempCivs = new ArrayList<Integer>();
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(j).getTechnologyLevel() > 0.0f) {
                        tempCivs.add(j);
                    }
                }
                while (tempCivs.size() > 0) {
                    int tBest = 0;
                    for (int k = 1; k < tempCivs.size(); ++k) {
                        if (CFG.game.getCiv(tempCivs.get(k)).getTechnologyLevel() > CFG.game.getCiv(tempCivs.get(tBest)).getTechnologyLevel()) {
                            tBest = k;
                        }
                    }
                    tSorted.add(tempCivs.get(tBest));
                    tempCivs.remove(tBest);
                }
            }
            for (int i = 0; i < tSorted.size(); ++i) {
                menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? tSorted.get(i) : -1, (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? ("" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName()) : ("" + (i + 1) + ". " + CFG.langManager.get("Undiscovered")), CFG.PADDING, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                    @Override
                    protected Color getColor(final boolean isActive) {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                    
                    @Override
                    protected void actionElement(final int iID) {
                        if (this.getCurrent() >= 0) {
                            CFG.menuManager.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurrent());
                        }
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        if (this.getCurrent() >= 0) {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        else {
                            MenuElement_Hover_v2.resetAnimation_2();
                            this.menuElementHover = null;
                        }
                    }
                });
                menuElements.add(new Button_Statistics("" + (int)(CFG.game.getCiv(tSorted.get(i)).getTechnologyLevel() * 100.0f) / 100.0f, CFG.PADDING, (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1, tY, tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {});
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        else if (Menu_InGame_FlagAction_Bot_Right_Right.iViewMode == 3) {
            final List<Integer> tSorted = new ArrayList<Integer>();
            if (Menu_InGame_FlagAction_Bot_Right_Right.iSort == 0) {
                for (int i = 0; i < CFG.game.getSortedCivsSize(); ++i) {
                    tSorted.add(CFG.game.getSortedCivsAZ(i));
                }
            }
            else {
                final List<Integer> tempCivs = new ArrayList<Integer>();
                for (int j = 1; j < CFG.game.getCivsSize(); ++j) {
                    if (CFG.game.getCiv(j).getRankScore() > 0) {
                        tempCivs.add(j);
                    }
                }
                while (tempCivs.size() > 0) {
                    int tBest = 0;
                    for (int k = 1; k < tempCivs.size(); ++k) {
                        if (CFG.game.getCiv(tempCivs.get(k)).getRankScore() > CFG.game.getCiv(tempCivs.get(tBest)).getRankScore()) {
                            tBest = k;
                        }
                    }
                    tSorted.add(tempCivs.get(tBest));
                    tempCivs.remove(tBest);
                }
            }
            for (int i = 0; i < tSorted.size(); ++i) {
                menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? tSorted.get(i) : -1, (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tSorted.get(i))) ? ("" + (i + 1) + ". " + CFG.game.getCiv(tSorted.get(i)).getCivName()) : ("" + (i + 1) + ". " + CFG.langManager.get("Undiscovered")), CFG.PADDING, 1, tY, (tempWidth - tempWidth * 7 / 10) * 3 / 5, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {
                    @Override
                    protected Color getColor(final boolean isActive) {
                        return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                    }
                    
                    @Override
                    protected void actionElement(final int iID) {
                        if (this.getCurrent() >= 0) {
                            CFG.menuManager.menuInGame_FlagActionBotRightLeft_LoadData(this.getCurrent());
                        }
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        if (this.getCurrent() >= 0) {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        else {
                            MenuElement_Hover_v2.resetAnimation_2();
                            this.menuElementHover = null;
                        }
                    }
                });
                menuElements.add(new Button_Statistics("" + CFG.game.getCiv(tSorted.get(i)).getRankScore(), CFG.PADDING, (tempWidth - tempWidth * 7 / 10) * 3 / 5 + 1, tY, tempWidth - tempWidth * 7 / 10 - (tempWidth - tempWidth * 7 / 10) * 3 / 5 - 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2) {});
                tY += menuElements.get(menuElements.size() - 1).getHeight();
            }
        }
        menuElements.add(new Button_Transparent(0, 0, tempWidth - tempWidth * 7 / 10, (tempHeight - tempHeight / 2 - 2 < menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()) ? (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()) : (tempHeight - tempHeight / 2 - 2), true));
        this.initMenu(null, CFG.GAME_WIDTH - CFG.GAME_WIDTH * 3 / 5 + tempWidth * 7 / 10, tempHeight / 2 + ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.TEXT_HEIGHT + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT / 2, tempWidth - tempWidth * 7 / 10, tempHeight - tempHeight / 2 - 2, menuElements, false, false);
        for (int i2 = 3; i2 < menuElements.size(); ++i2) {
            this.getMenuElement(i2).setCurrent(((i2 - 3) / 2 + 1) % 2);
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth(), this.getHeight() + 2, true, true);
        oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.25f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight() + 2);
        oSB.setColor(new Color(0.025f, 0.025f, 0.025f, 0.75f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 2, CFG.BUTTON_HEIGHT / 4);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, CFG.BUTTON_HEIGHT / 4, this.getHeight());
        oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight());
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame_FlagAction();
    }
    
    @Override
    protected void actionElement(final int iID) {
        this.getMenuElement(iID).actionElement(iID);
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        super.setVisible(visible);
        Menu_InGame_FlagAction_Bot_Right_Right.lTime = System.currentTimeMillis();
    }
    
    @Override
    protected boolean getVisible() {
        return (!CFG.isAndroid() || CFG.LANDSCAPE) && super.getVisible();
    }
    
    static {
        Menu_InGame_FlagAction_Bot_Right_Right.iViewMode = 1;
        Menu_InGame_FlagAction_Bot_Right_Right.iSort = 1;
        Menu_InGame_FlagAction_Bot_Right_Right.lTime = 0L;
    }
}
