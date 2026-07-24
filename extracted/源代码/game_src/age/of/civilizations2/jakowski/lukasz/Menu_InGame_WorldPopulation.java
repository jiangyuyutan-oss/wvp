// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_WorldPopulation extends SliderMenu
{
    protected static int iSort;
    
    protected Menu_InGame_WorldPopulation(final int tInit) {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
        final int tempMenuPosY = ImageManager.getImage(Images.top_flag_frame).getHeight() + CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3 / 5 + CFG.PADDING * 2;
        this.initMenu(null, CFG.GAME_WIDTH / 2 - tempWidth / 2, tempMenuPosY, tempWidth, 5, menuElements, false, false);
    }
    
    protected Menu_InGame_WorldPopulation() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final int tempWidth = CFG.CIV_INFO_MENU_WIDTH * 3;
        final int tElemHeight = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
        final int tElemHeight2 = CFG.isAndroid() ? (CFG.TEXT_HEIGHT + CFG.PADDING * 4) : (CFG.TEXT_HEIGHT + CFG.PADDING * 4);
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Name"), CFG.PADDING * 2, 2, 0, CFG.BUTTON_WIDTH * 2, tElemHeight) {
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 2 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 0) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
                return Menu_InGame_WorldPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 1) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Civilizations"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 2) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("Provinces"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 3) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        menuElements.add(new Button_Statistics_Title(CFG.langManager.get("MostPopulous"), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, 0, CFG.BUTTON_WIDTH, tElemHeight) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 5 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 4) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
                return Menu_InGame_WorldPopulation.this.getElementW() * 6 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getW() - Menu_InGame_WorldPopulation.this.getElementW() * 6 + CFG.PADDING * 2 - 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return (Menu_InGame_WorldPopulation.iSort == 5) ? CFG.COLOR_TEXT_NUM_OF_PROVINCES : super.getColor(isActive);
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
        final List<List<Integer>> tCivilizations = new ArrayList<List<Integer>>();
        final List<Integer> tProvinces = new ArrayList<Integer>();
        final List<Integer> tLargestCity = new ArrayList<Integer>();
        final List<List<Integer>> tMostPopulous2 = new ArrayList<List<Integer>>();
        final List<Integer> tMostPopulousID = new ArrayList<Integer>();
        for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); ++i) {
            tPopulation.add(0);
            tCivilizations.add(new ArrayList<Integer>());
            tProvinces.add(0);
            tLargestCity.add(-1);
            tMostPopulous2.add(new ArrayList<Integer>());
            tMostPopulousID.add(0);
        }
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getWasteland() < 0 && !CFG.game.getProvince(i).getSeaProvince()) {
                tPopulation.set(CFG.game.getProvince(i).getContinent(), tPopulation.get(CFG.game.getProvince(i).getContinent()) + CFG.game.getProvince(i).getPopulationData().getPopulation());
                tProvinces.set(CFG.game.getProvince(i).getContinent(), tProvinces.get(CFG.game.getProvince(i).getContinent()) + 1);
                if (CFG.game.getProvince(i).getCivID() > 0) {
                    boolean tAdd = true;
                    for (int j = 0; j < tCivilizations.get(CFG.game.getProvince(i).getContinent()).size(); ++j) {
                        if (tCivilizations.get(CFG.game.getProvince(i).getContinent()).get(j) == CFG.game.getProvince(i).getCivID()) {
                            tAdd = false;
                            tMostPopulous2.get(CFG.game.getProvince(i).getContinent()).set(j, tMostPopulous2.get(CFG.game.getProvince(i).getContinent()).get(j) + CFG.game.getProvince(i).getPopulationData().getPopulation());
                            break;
                        }
                    }
                    if (tAdd) {
                        tCivilizations.get(CFG.game.getProvince(i).getContinent()).add(CFG.game.getProvince(i).getCivID());
                        tMostPopulous2.get(CFG.game.getProvince(i).getContinent()).add(CFG.game.getProvince(i).getPopulationData().getPopulation());
                    }
                }
                if (tLargestCity.get(CFG.game.getProvince(i).getContinent()) < 0) {
                    tLargestCity.set(CFG.game.getProvince(i).getContinent(), i);
                }
                else if (CFG.game.getProvince(tLargestCity.get(CFG.game.getProvince(i).getContinent())).getPopulationData().getPopulation() < CFG.game.getProvince(i).getPopulationData().getPopulation()) {
                    tLargestCity.set(CFG.game.getProvince(i).getContinent(), i);
                }
            }
        }
        for (int i = 0; i < tMostPopulous2.size(); ++i) {
            for (int k = 1; k < tMostPopulous2.get(i).size(); ++k) {
                if (tMostPopulous2.get(i).get(k) > tMostPopulous2.get(i).get(tMostPopulousID.get(i))) {
                    tMostPopulousID.set(i, k);
                }
            }
        }
        int tTotalPop = 0;
        int tCivsTotal = 0;
        int tProvincesTotal = 0;
        int tLargestCityTotal = -1;
        int tMostPopulousTotal = 1;
        int tempMostPopulation = CFG.game.getCiv(tMostPopulousTotal).countPopulation();
        for (int l = 0; l < tPopulation.size(); ++l) {
            tTotalPop += tPopulation.get(l);
            tProvincesTotal += tProvinces.get(l);
            if (tLargestCityTotal < 0) {
                if (tLargestCity.get(l) >= 0) {
                    tLargestCityTotal = tLargestCity.get(l);
                }
            }
            else if (tLargestCity.get(l) >= 0 && CFG.game.getProvince(tLargestCityTotal).getPopulationData().getPopulation() < CFG.game.getProvince(tLargestCity.get(l)).getPopulationData().getPopulation()) {
                tLargestCityTotal = tLargestCity.get(l);
            }
        }
        for (int l = 1; l < CFG.game.getCivsSize(); ++l) {
            if (CFG.game.getCiv(l).getNumOfProvinces() > 0) {
                ++tCivsTotal;
                if (CFG.game.getCiv(l).countPopulation() > tempMostPopulation) {
                    tMostPopulousTotal = l;
                    tempMostPopulation = CFG.game.getCiv(tMostPopulousTotal).countPopulation();
                }
            }
        }
        menuElements.add(new Button_Statistics_Color(new Color(1.0f, 1.0f, 1.0f, 0.95f), "" + CFG.map.getMapName_Just(CFG.map.getActiveMapID()), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 2;
            }
            
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
            }
        });
        menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tTotalPop), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
        });
        menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tCivsTotal), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
        });
        menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tProvincesTotal), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
        });
        menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tMostPopulousTotal) ? tMostPopulousTotal : -1) : tMostPopulousTotal, CFG.getNumberWithSpaces("" + tempMostPopulation), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 5 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getElementW();
            }
            
            @Override
            protected void buildElementHover() {
                try {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    if (CFG.FOG_OF_WAR == 2) {
                        if (this.getCurrent() < 0) {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(-1));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Undiscovered"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                        else {
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getCiv(this.getCurrent()).countPopulation()), CFG.COLOR_TEXT_POPULATION));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                        }
                    }
                    else {
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getCiv(this.getCurrent()).countPopulation()), CFG.COLOR_TEXT_POPULATION));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                    }
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
                catch (IndexOutOfBoundsException ex) {}
            }
        });
        menuElements.add(new Button_Statistics_Flag_Clip_ProvinceID((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCityTotal) ? tLargestCityTotal : -1) : tLargestCityTotal, (CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCityTotal) ? ((CFG.game.getProvince(tLargestCityTotal).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCityTotal).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCityTotal).getName().length() > 0) ? CFG.game.getProvince(tLargestCityTotal).getName() : CFG.langManager.get("NoData"))) : CFG.langManager.get("Undiscovered")) : ((CFG.game.getProvince(tLargestCityTotal).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCityTotal).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCityTotal).getName().length() > 0) ? CFG.game.getProvince(tLargestCityTotal).getName() : CFG.langManager.get("NoData"))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
            @Override
            protected int getPosX() {
                return Menu_InGame_WorldPopulation.this.getElementW() * 6 + CFG.PADDING * 2;
            }
            
            @Override
            protected int getWidth() {
                return Menu_InGame_WorldPopulation.this.getW() - Menu_InGame_WorldPopulation.this.getElementW() * 6;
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
        for (int m = 0; m < tProvinces.size(); ++m) {
            if (tProvinces.get(m) > 0) {
                tempIDs.add(m);
            }
        }
        if (Menu_InGame_WorldPopulation.iSort == 0) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    if (CFG.compareAlphabetic_TwoString(CFG.map.getMapContinents().getName(tempIDs.get(tAdd2)), CFG.map.getMapContinents().getName(tempIDs.get(i2)))) {
                        tAdd2 = i2;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_WorldPopulation.iSort == 1) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    if (tPopulation.get(tempIDs.get(tAdd2)) < tPopulation.get(tempIDs.get(i2))) {
                        tAdd2 = i2;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_WorldPopulation.iSort == 2) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    if (tCivilizations.get(tempIDs.get(tAdd2)).size() < tCivilizations.get(tempIDs.get(i2)).size()) {
                        tAdd2 = i2;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_WorldPopulation.iSort == 3) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    if (tProvinces.get(tempIDs.get(tAdd2)) < tProvinces.get(tempIDs.get(i2))) {
                        tAdd2 = i2;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_WorldPopulation.iSort == 4) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    try {
                        if (tMostPopulous2.get(tempIDs.get(tAdd2)).get(tMostPopulousID.get(tempIDs.get(tAdd2))) < tMostPopulous2.get(tempIDs.get(i2)).get(tMostPopulousID.get(tempIDs.get(i2)))) {
                            tAdd2 = i2;
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {
                        if (tMostPopulous2.get(tempIDs.get(tAdd2)).size() == 0) {
                            tAdd2 = i2;
                        }
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        else if (Menu_InGame_WorldPopulation.iSort == 5) {
            while (tempIDs.size() > 0) {
                int tAdd2 = 0;
                for (int i2 = 1; i2 < tempIDs.size(); ++i2) {
                    if (CFG.game.getProvince(tLargestCity.get(tempIDs.get(tAdd2))).getPopulationData().getPopulation() < CFG.game.getProvince(tLargestCity.get(tempIDs.get(i2))).getPopulationData().getPopulation()) {
                        tAdd2 = i2;
                    }
                }
                tSorted.add(tempIDs.get(tAdd2));
                tempIDs.remove(tAdd2);
            }
        }
        for (int m = 0; m < tSorted.size(); ++m) {
            menuElements.add(new Button_Statistics_Color(CFG.map.getMapContinents().getColor(tSorted.get(m)), "" + CFG.map.getMapContinents().getName(tSorted.get(m)), CFG.PADDING, CFG.PADDING * 2, tPosY, CFG.BUTTON_WIDTH * 2, tElemHeight2) {
                @Override
                protected int getWidth() {
                    return Menu_InGame_WorldPopulation.this.getElementW() * 2;
                }
                
                @Override
                protected Color getColor(final boolean isActive) {
                    return isActive ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_LEFT_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_LEFT_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tPopulation.get(tSorted.get(m))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_WorldPopulation.this.getElementW() * 2 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_WorldPopulation.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tCivilizations.get(tSorted.get(m)).size()), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 3, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_WorldPopulation.this.getElementW() * 3 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_WorldPopulation.this.getElementW();
                }
            });
            menuElements.add(new Button_Statistics(CFG.getNumberWithSpaces("" + tProvinces.get(tSorted.get(m))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_WorldPopulation.this.getElementW() * 4 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_WorldPopulation.this.getElementW();
                }
            });
            try {
                menuElements.add(new Button_Statistics_Flag_Clip((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetCivilization(tCivilizations.get(tSorted.get(m)).get(tMostPopulousID.get(tSorted.get(m)))) ? tCivilizations.get(tSorted.get(m)).get(tMostPopulousID.get(tSorted.get(m))) : -1) : tCivilizations.get(tSorted.get(m)).get(tMostPopulousID.get(tSorted.get(m))), CFG.getNumberWithSpaces("" + tMostPopulous2.get(tSorted.get(m)).get(tMostPopulousID.get(tSorted.get(m)))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                    @Override
                    protected int getPosX() {
                        return Menu_InGame_WorldPopulation.this.getElementW() * 5 + CFG.PADDING * 2;
                    }
                    
                    @Override
                    protected int getWidth() {
                        return Menu_InGame_WorldPopulation.this.getElementW();
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        try {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            if (CFG.FOG_OF_WAR == 2) {
                                if (this.getCurrent() < 0) {
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(-1));
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Undiscovered"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                    nData.clear();
                                }
                                else {
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                    nData.clear();
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getCiv(this.getCurrent()).countPopulation()), CFG.COLOR_TEXT_POPULATION));
                                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                    nData.clear();
                                }
                            }
                            else {
                                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getCiv(this.getCurrent()).countPopulation()), CFG.COLOR_TEXT_POPULATION));
                                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                                nData.clear();
                            }
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                });
            }
            catch (IndexOutOfBoundsException ex2) {
                menuElements.add(new Button_Statistics_Flag_Clip(0, "---", CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 4, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                    @Override
                    protected int getPosX() {
                        return Menu_InGame_WorldPopulation.this.getElementW() * 5 + CFG.PADDING * 2;
                    }
                    
                    @Override
                    protected int getWidth() {
                        return Menu_InGame_WorldPopulation.this.getElementW();
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        try {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCurrent()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCurrent()));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + CFG.game.getCiv(this.getCurrent()).countPopulation()), CFG.COLOR_TEXT_POPULATION));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                });
            }
            menuElements.add(new Button_Statistics_Flag_Clip_ProvinceID((CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCity.get(tSorted.get(m))) ? tLargestCity.get(tSorted.get(m)) : -1) : tLargestCity.get(tSorted.get(m)), (CFG.FOG_OF_WAR == 2) ? (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(tLargestCity.get(tSorted.get(m))) ? ((CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getName().length() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getName() : CFG.langManager.get("NoData"))) : CFG.langManager.get("Undiscovered")) : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getCitiesSize() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getCity(0).getCityName() : ((CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getName().length() > 0) ? CFG.game.getProvince(tLargestCity.get(tSorted.get(m))).getName() : CFG.langManager.get("NoData"))), CFG.PADDING, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 5, tPosY, CFG.BUTTON_WIDTH, tElemHeight2) {
                @Override
                protected int getPosX() {
                    return Menu_InGame_WorldPopulation.this.getElementW() * 6 + CFG.PADDING * 2;
                }
                
                @Override
                protected int getWidth() {
                    return Menu_InGame_WorldPopulation.this.getW() - Menu_InGame_WorldPopulation.this.getElementW() * 6;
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
        this.initMenu(new SliderMenuTitle(CFG.langManager.get("Population"), CFG.BUTTON_HEIGHT * 3 / 5, true, true) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), nWidth - ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight());
                ImageManager.getImage(Images.dialog_title).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.dialog_title).getWidth() + iTranslateX, nPosY - this.getHeight() - ImageManager.getImage(Images.dialog_title).getHeight(), ImageManager.getImage(Images.dialog_title).getWidth(), this.getHeight(), true, false);
                oSB.setColor(new Color(0.0f, 0.627451f, 0.0f, 0.165f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, nPosX + 2 + iTranslateX, nPosY - this.getHeight() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight(), nWidth - 4, this.getHeight() - 2, false, true);
                oSB.setColor(new Color(0.0f, 0.627451f, 0.0f, 0.375f));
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
        for (int i2 = 0; i2 < this.getMenuElementsSize(); ++i2) {
            this.getMenuElement(i2).setCurrent(i2 / 6 % 2);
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
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            case 1: {
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            case 2: {
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            case 3: {
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            case 4: {
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            case 5: {
                if (Menu_InGame_WorldPopulation.iSort != iID) {
                    Menu_InGame_WorldPopulation.iSort = iID;
                    CFG.menuManager.rebuildInGame_WorldPopulation();
                }
            }
            default: {
                if (iID % 6 == 5) {
                    try {
                        if (this.getMenuElement(iID).getCurrent() >= 0 && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getMenuElement(iID).getCurrent()))) {
                            CFG.game.setActiveProvinceID(this.getMenuElement(iID).getCurrent());
                            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                        }
                    }
                    catch (IndexOutOfBoundsException ex) {}
                }
                else if (iID % 6 == 4) {
                    try {
                        if (this.getMenuElement(iID).getCurrent() >= 0 && (CFG.FOG_OF_WAR != 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(this.getMenuElement(iID).getCurrent()).getCapitalProvinceID()))) {
                            CFG.game.setActiveProvinceID(CFG.game.getCiv(this.getMenuElement(iID).getCurrent()).getCapitalProvinceID());
                            CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                        }
                    }
                    catch (IndexOutOfBoundsException ex2) {}
                }
                else if (iID % 6 == 0) {
                    try {
                        if (iID / 6 > 0) {
                            for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); ++i) {
                                if (CFG.map.getMapContinents().getName(i).equals(this.getMenuElement(iID).getText())) {
                                    Menu_InGame_ContinentPopulation.CONTINENT_ID = i;
                                    CFG.menuManager.rebuildInGame_ContinentPopulation();
                                    break;
                                }
                            }
                        }
                    }
                    catch (IndexOutOfBoundsException ex3) {}
                }
            }
        }
    }
    
    protected final int getW() {
        return this.getWidth() - CFG.PADDING * 4;
    }
    
    protected final int getElementW() {
        return this.getW() / 7;
    }
    
    static {
        Menu_InGame_WorldPopulation.iSort = 0;
    }
}
