// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_ContinentPopulation extends SliderMenu
{
    protected static int iSort;
    protected static int CONTINENT_ID;
    
    protected Menu_InGame_ContinentPopulation(final int tInit) {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
        final int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        this.initMenu(null, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, 5, menuElements, false, false);
    }
    
    protected Menu_InGame_ContinentPopulation() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
        final int tElemHeight = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        final int tElemHeight2 = CFG.isAndroid() ? (CFG.TEXT_HEIGHT + CFG.PADDING * 4) : (CFG.TEXT_HEIGHT + CFG.PADDING * 4);
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Civilization"), CFG.PADDING * 2, 2, 0, CFG.BUTTON_WIDTH * 2, tElemHeight) {
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 2 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_ContinentPopulation.iSort == 0) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Population"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_ContinentPopulation.iSort == 1) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Provinces"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_ContinentPopulation.iSort == 2) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        });
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("LargestCity"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getW() - Menu_InGame_ContinentPopulation.this.getElementW() * 4 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_ContinentPopulation.iSort == 5) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        });
        int tPosY = CFG.PADDING + tElemHeight;
        final List<Integer> tPopulation = new ArrayList<Integer>();
        final List<Integer> tCivilizations = new ArrayList<Integer>();
        final List<Integer> tProvinces = new ArrayList<Integer>();
        final List<Integer> tLargestCity = new ArrayList<Integer>();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getContinent() == Menu_InGame_ContinentPopulation.CONTINENT_ID && CFG.game.getProvince(i).getWasteland() < 0 && !CFG.game.getProvince(i).getSeaProvince()) {
                boolean tAdd = true;
                for (int j = 0; j < tCivilizations.size(); ++j) {
                    if (tCivilizations.get(j) == CFG.game.getProvince(i).getCivID()) {
                        tAdd = false;
                        break;
                    }
                }
                if (tAdd) {
                    tPopulation.add(0);
                    tCivilizations.add(CFG.game.getProvince(i).getCivID());
                    tProvinces.add(0);
                    tLargestCity.add(i);
                }
            }
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getWasteland() < 0 && !CFG.game.getProvince(i).getSeaProvince() && CFG.game.getProvince(i).getContinent() == Menu_InGame_ContinentPopulation.CONTINENT_ID) {
                int tCivID = 0;
                for (int j = 0; j < tCivilizations.size(); ++j) {
                    if (tCivilizations.get(j) == CFG.game.getProvince(i).getCivID()) {
                        tCivID = j;
                    }
                }
                tPopulation.set(tCivID, tPopulation.get(tCivID) + CFG.game.getProvince(i).getPopulationData().getPopulation());
                tProvinces.set(tCivID, tProvinces.get(tCivID) + 1);
                if (CFG.game.getProvince(tLargestCity.get(tCivID)).getPopulationData().getPopulation() < CFG.game.getProvince(i).getPopulationData().getPopulation()) {
                    tLargestCity.set(tCivID, i);
                }
            }
        }
        int tTotalPop = 0;
        final int tCivsTotal = 0;
        int tProvincesTotal = 0;
        int tLargestCityTotal = -1;
        for (int k = 0; k < tCivilizations.size(); ++k) {
            tTotalPop += tPopulation.get(k);
            tProvincesTotal += tProvinces.get(k);
            if (tLargestCityTotal < 0) {
                if (tLargestCity.get(k) >= 0) {
                    tLargestCityTotal = tLargestCity.get(k);
                }
            }
            else if (tLargestCity.get(k) >= 0 && CFG.game.getProvince(tLargestCityTotal).getPopulationData().getPopulation() < CFG.game.getProvince(tLargestCity.get(k)).getPopulationData().getPopulation()) {
                tLargestCityTotal = tLargestCity.get(k);
            }
        }
        menuElements.add(new Button_Statistics_Color(new Color(CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).r, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).g, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).b, 0.95f), "" + CFG.map.getMapContinents().getName(Menu_InGame_ContinentPopulation.CONTINENT_ID), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
            }
        });
        menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tTotalPop), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW();
            }
        });
        menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tProvincesTotal), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getElementW();
            }
        });
        menuElements.add(new Button_Statistics_Flag_Clip_ProvinceID((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCityTotal) ? tLargestCityTotal : -1) : tLargestCityTotal, (CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCityTotal) ? ((CFG.game.getProvince(tLargestCityTotal).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCityTotal).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCityTotal).getName().length() > 0) ? CFG.game.getProvince(tLargestCityTotal).getName() : CFG.langManager.get("NoData"))) : CFG.langManager.get("Undiscovered")) : ((CFG.game.getProvince(tLargestCityTotal).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCityTotal).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCityTotal).getName().length() > 0) ? CFG.game.getProvince(tLargestCityTotal).getName() : CFG.langManager.get("NoData"))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_ContinentPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_ContinentPopulation.this.getW() - Menu_InGame_ContinentPopulation.this.getElementW() * 4;
            }
            
            @Override
            protected void buildElementHover() {
                try {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    if (CFG.FOG_OF_WAR == 2) {
                        if (this.getCurrent() < 0) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(-1));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                        else {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(this.getCurrent()).getCivID()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(this.getCurrent()).getCivID()).getCivName() + " - " + this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getProvince(this.getCurrent()).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                    }
                    else {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(this.getCurrent()).getCivID()));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(this.getCurrent()).getCivID()).getCivName() + " - " + this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getProvince(this.getCurrent()).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
                catch (IndexOutOfBoundsException ex) {}
            }
        });
        tPosY += tElemHeight2;
        final List<Integer> tSorted = new ArrayList<Integer>();
        final List<Integer> tempIDs = new ArrayList<Integer>();
        for (int l = 0; l < tCivilizations.size(); ++l) {
            tempIDs.add(l);
        }
        if (Menu_InGame_ContinentPopulation.iSort == 0) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int m = 1; m < tempIDs.size(); ++m) {
                    if (CFG.compareAlphabetic_TwoString(CFG.game.getCiv(tCivilizations.get(tempIDs.get(tAdd2))).getCivName(), CFG.game.getCiv(tCivilizations.get(tempIDs.get(m))).getCivName())) {
                        tAdd2 = m;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_ContinentPopulation.iSort == 1) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int m = 1; m < tempIDs.size(); ++m) {
                    if (tPopulation.get(tempIDs.get(tAdd2)) < tPopulation.get(tempIDs.get(m))) {
                        tAdd2 = m;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_ContinentPopulation.iSort == 2) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int m = 1; m < tempIDs.size(); ++m) {
                    if (tProvinces.get(tempIDs.get(tAdd2)) < tProvinces.get(tempIDs.get(m))) {
                        tAdd2 = m;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_ContinentPopulation.iSort == 3) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int m = 1; m < tempIDs.size(); ++m) {
                    if (CFG.game.getProvince(tLargestCity.get(tempIDs.get(tAdd2))).getPopulationData().getPopulation() < CFG.game.getProvince(tLargestCity.get(tempIDs.get(m))).getPopulationData().getPopulation()) {
                        tAdd2 = m;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        for (int l = 0; l < tSorted.size(); ++l) {
            menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tCivilizations.get(tSorted.get(l)))) ? tCivilizations.get(tSorted.get(l)) : -1, (CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tCivilizations.get(tSorted.get(l)))) ? CFG.game.getCiv(tCivilizations.get(tSorted.get(l))).getCivName() : CFG.langManager.get("Undiscovered"), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_ContinentPopulation.this.getElementW() * 2;
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tPopulation.get(tSorted.get(l))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_ContinentPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_ContinentPopulation.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tProvinces.get(tSorted.get(l))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_ContinentPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_ContinentPopulation.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics_Flag_Clip_ProvinceID((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCity.get(tSorted.get(l))) ? tLargestCity.get(tSorted.get(l)) : -1) : tLargestCity.get(tSorted.get(l)), (CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCity.get(tSorted.get(l))) ? ((CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getName().length() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getName() : CFG.langManager.get("NoData"))) : CFG.langManager.get("Undiscovered")) : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getName().length() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(l))).getName() : CFG.langManager.get("NoData"))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_ContinentPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_ContinentPopulation.this.getW() - Menu_InGame_ContinentPopulation.this.getElementW() * 4;
                }
                
                @Override
                protected void buildElementHover() {
                    try {
                        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                        if (CFG.FOG_OF_WAR == 2) {
                            if (this.getCurrent() < 0) {
                                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(-1));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                            }
                            else {
                                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(this.getCurrent()).getCivID()));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(this.getCurrent()).getCivID()).getCivName() + " - " + this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getProvince(this.getCurrent()).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                            }
                        }
                        else {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(this.getCurrent()).getCivID()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(this.getCurrent()).getCivID()).getCivName() + " - " + this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getProvince(this.getCurrent()).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                        this.menuElementHover = new MenuElement_Hover_v2(nElements);
                    }
                    catch (IndexOutOfBoundsException ex) {}
                }
            });
            tPosY += tElemHeight2;
        }
        final int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        this.initMenu(new SliderMenuTitle(CFG.map.getMapContinents().getName(Menu_InGame_ContinentPopulation.CONTINENT_ID), CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).r, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).g, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).b, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth - 4, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).r, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).g, CFG.map.getMapContinents().getColor(Menu_InGame_ContinentPopulation.CONTINENT_ID).b, 0.375f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() * 2 / 3 - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, this.getHeight() * 2 / 3, false, true);
                oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
                ImageManager.getImage(Images.gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - CFG.PADDING - ImageManager.getImage(Images.gradient).getHeight(), nWidth - 4, CFG.PADDING, false, true);
                oSB.setColor(CFG.COLOR_NEW_GAME_EDGE_LINE);
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight(), nWidth - 4, 1);
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.45f));
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1);
                ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + 2 + (nWidth - 4) - (nWidth - 4) / 2 + iTranslateX, nPosY - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), (nWidth - 4) / 2, 1, true, false);
                oSB.setColor(Color.WHITE);
                ImageManager.getImage(Images.population).draw(oSB, nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 - CFG.PADDING - ImageManager.getImage(Images.population).getWidth() + iTranslateX, 2 + nPosY - this.getHeight() + this.getHeight() / 2 - ImageManager.getImage(Images.population).getHeight() / 2);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + (int)(nWidth - this.getTextWidth() * 0.8f) / 2 + iTranslateX, 2 + nPosY - this.getHeight() + (int)(this.getHeight() - this.getTextHeight() * 0.8f) / 2, Color.WHITE);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING + tempMenuPosY > CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) ? Math.max(CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - tempMenuPosY, tElemHeight2 * 6) : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight() + CFG.PADDING), menuElements, true, true);
        this.updateLanguage();
        for (int m = 0; m < this.getMenuElementsSize(); ++m) {
            this.getMenuElement(m).setCurrent(m / 4 % 2);
        }
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight(), false, true);
        ImageManager.getImage(Images.new_game_top_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_top_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_top_edge).getWidth(), this.getHeight(), true, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() - 4, this.getHeight() / 4);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        this.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.65f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() - 1 + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getMenuElement(0).getPosX() + iTranslateX, this.getMenuPosY() + this.getMenuElement(0).getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getMenuElement(0).getHeight() + iTranslateY, this.getWidth() - 4, 1);
        oSB.setColor(Color.WHITE);
        this.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (sliderMenuIsActive) {
            super.drawScrollPos(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                if (Menu_InGame_ContinentPopulation.iSort != iID) {
                    Menu_InGame_ContinentPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_ContinentPopulation();
                }
            }
            case 1: {
                if (Menu_InGame_ContinentPopulation.iSort != iID) {
                    Menu_InGame_ContinentPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_ContinentPopulation();
                }
            }
            case 2: {
                if (Menu_InGame_ContinentPopulation.iSort != iID) {
                    Menu_InGame_ContinentPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_ContinentPopulation();
                }
            }
            case 3: {
                if (Menu_InGame_ContinentPopulation.iSort != iID) {
                    Menu_InGame_ContinentPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_ContinentPopulation();
                }
            }
            default: {
                if (iID % 4 == 0) {
                    if (iID / 4 == 1) {
                        CFG.menuManager.rebuildInGame_WorldPopulation();
                    }
                    else if (this.getMenuElement(iID).getCurrent() > 0) {
                        if (!CFG.menuManager.getVisible_InGame_CivInfo()) {
                            CFG.menuManager.setVisible_InGame_CivInfo(!CFG.menuManager.getVisible_InGame_CivInfo());
                            CFG.setActiveCivInfo(this.getMenuElement(iID).getCurrent());
                            CFG.updateActiveCivInfo_InGame();
                            CFG.toast.setInView(CFG.game.getCiv(this.getMenuElement(iID).getCurrent()).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        }
                        else {
                            CFG.setActiveCivInfo(this.getMenuElement(iID).getCurrent());
                            CFG.updateActiveCivInfo_InGame();
                            CFG.toast.setInView(CFG.game.getCiv(this.getMenuElement(iID).getCurrent()).getCivName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                        }
                    }
                }
                else if (iID % 4 == 3) {
                    try {
                        if (this.getMenuElement(iID).getCurrent() >= 0 && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getMenuElement(iID).getCurrent()))) {
                            CFG.game.setActiveProvinceID(this.getMenuElement(iID).getCurrent());
                            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                }
            }
        }
    }
    
    protected final int getW() {
        return this.getWidth() - CFG.PADDING * 4;
    }
    
    protected final int getElementW() {
        return this.getW() / 5;
    }
    
    static {
        Menu_InGame_ContinentPopulation.iSort = 1;
        Menu_InGame_ContinentPopulation.CONTINENT_ID = 0;
    }
}
