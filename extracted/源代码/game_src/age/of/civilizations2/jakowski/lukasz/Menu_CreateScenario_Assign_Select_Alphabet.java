// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Menu_CreateScenario_Assign_Select_Alphabet extends SliderMenu
{
    private List<Character> lCharacters;
    
    protected Menu_CreateScenario_Assign_Select_Alphabet() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        if (CFG.chosen_AlphabetCharachter == null) {
            menuElements.add(new Button_Menu_Active(null, -1, 0, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true) {
                @Override
                protected void buildElementHover() {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AllCivilizations")));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
        }
        else {
            menuElements.add(new Button_Menu_Classic(null, -1, 0, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true) {
                @Override
                protected void buildElementHover() {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AllCivilizations")));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
        }
        this.lCharacters = new ArrayList<Character>();
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            boolean addChar = true;
            for (int a = 0; a < this.lCharacters.size(); ++a) {
                if (this.lCharacters.get(a) == CFG.game.getCiv(i).getCivName().charAt(0)) {
                    addChar = false;
                    break;
                }
            }
            if (addChar) {
                this.lCharacters.add(CFG.game.getCiv(i).getCivName().charAt(0));
            }
        }
        for (int i = 0; i < this.lCharacters.size() - 1; ++i) {
            for (int j = i + 1; j < this.lCharacters.size(); ++j) {
                if (this.lCharacters.get(i) > this.lCharacters.get(j)) {
                    final char temp = this.lCharacters.get(i);
                    this.lCharacters.set(i, this.lCharacters.get(j));
                    this.lCharacters.set(j, temp);
                }
            }
        }
        for (int i = 0; i < this.lCharacters.size(); ++i) {
            if (CFG.chosen_AlphabetCharachter != null && this.lCharacters.get(i) == CFG.chosen_AlphabetCharachter.charAt(0)) {
                menuElements.add(new Button_Menu_Active("[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_HEIGHT * (i + 1), CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true));
            }
            else {
                menuElements.add(new Button_Menu_Classic("[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_HEIGHT * (i + 1), CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true));
            }
        }
        if (menuElements.get(menuElements.size() - 1).getPosX() + menuElements.get(menuElements.size() - 1).getWidth() < CFG.GAME_WIDTH) {
            final int tempElementWidth = CFG.GAME_WIDTH / menuElements.size();
            int tempPosX = 0;
            for (int k = 0; k < menuElements.size() - 1; ++k) {
                menuElements.get(k).setPosX(tempPosX);
                menuElements.get(k).setWidth(tempElementWidth);
                tempPosX += tempElementWidth;
            }
            menuElements.get(menuElements.size() - 1).setPosX(tempPosX);
            menuElements.get(menuElements.size() - 1).setWidth(CFG.GAME_WIDTH - tempPosX);
        }
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, true, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText("[" + CFG.langManager.get("ALL") + "]");
        this.getTitle().setText(CFG.langManager.get("SelectCivilization"));
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                CFG.chosen_AlphabetCharachter = null;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_ASSIGN_SELECT);
            }
            default: {
                CFG.chosen_AlphabetCharachter = "" + this.lCharacters.get(iID - 1);
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_ASSIGN_SELECT);
            }
        }
    }
}
