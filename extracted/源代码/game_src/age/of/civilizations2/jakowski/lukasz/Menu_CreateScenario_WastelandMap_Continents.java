// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_CreateScenario_WastelandMap_Continents extends SliderMenu
{
    protected Menu_CreateScenario_WastelandMap_Continents() {
        final List<Integer> lSortedIDs = new ArrayList<Integer>();
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        final List<Integer> tempIDs = new ArrayList<Integer>();
        for (int i = 0; i < CFG.map.getMapContinents().getContinentsSize(); ++i) {
            if (i != CFG.map.getMapContinents().getOceanContinentID()) {
                menuElements.add(new Button_Game_Checkbox(null, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH, true, true) {
                    int iCurrent = 0;
                    
                    @Override
                    protected int getCurrent() {
                        return this.iCurrent;
                    }
                    
                    @Override
                    protected void setCurrent(final int nCurrent) {
                        this.iCurrent = nCurrent;
                    }
                    
                    @Override
                    protected void buildElementHover() {
                        final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                        final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.map.getMapContinents().getName(this.getCurrent()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("NumberOfProvinces") + ": "));
                        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.countContinentProvinces(this.getCurrent()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                        nElements.add(new MenuElement_Hover_v2_Element2(nData));
                        nData.clear();
                        this.menuElementHover = new MenuElement_Hover_v2(nElements);
                    }
                });
                tempIDs.add(i);
            }
        }
        while (tempIDs.size() > 0) {
            int nMinID = 0;
            for (int j = 1; j < tempIDs.size(); ++j) {
                if (CFG.compareAlphabetic_TwoString(CFG.map.getMapContinents().getName(tempIDs.get(nMinID)), CFG.map.getMapContinents().getName(tempIDs.get(j)))) {
                    nMinID = j;
                }
            }
            lSortedIDs.add(tempIDs.get(nMinID));
            tempIDs.remove(nMinID);
        }
        for (int i = 0; i < menuElements.size(); ++i) {
            menuElements.get(i).setText(CFG.map.getMapContinents().getName(lSortedIDs.get(i)));
            menuElements.get(i).setCurrent(lSortedIDs.get(i));
        }
        this.initMenu(null, 0, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 2 - CFG.PADDING * 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, true, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.updatedButtonsWidth(CFG.PADDING, CFG.BUTTON_WIDTH);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        ImageManager.getImage(Images.bg_game_action).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 - ImageManager.getImage(Images.bg_game_action).getHeight() + iTranslateY, this.getMenuElement(this.getMenuElementsSize() - 1).getPosX() + this.getMenuElement(this.getMenuElementsSize() - 1).getWidth() + CFG.PADDING + 1, this.getHeight() + 1, true, false);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        int numOfWastelandProvinces = 0;
        int numOfNormalProvinces = 0;
        final int chosenContinent = this.getMenuElement(iID).getCurrent();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getContinent() == chosenContinent) {
                if (CFG.game.getProvince(i).getWasteland() >= 0) {
                    ++numOfWastelandProvinces;
                }
                else {
                    ++numOfNormalProvinces;
                }
            }
        }
        this.getMenuElement(iID).setCheckboxState(numOfWastelandProvinces > numOfNormalProvinces);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getContinent() == chosenContinent) {
                CFG.game.getProvince(i).setWasteland((numOfWastelandProvinces < numOfNormalProvinces) ? 0 : -1);
            }
        }
        CFG.game.buildWastelandLevels();
        CFG.toast.setInView(this.getMenuElement(iID).getText());
    }
}
