// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Menu_MapEditor_FormableCivs_SelectFormable_Alphabet extends SliderMenu
{
    private List<Character> lCharacters;
    private String nSearch;
    
    protected Menu_MapEditor_FormableCivs_SelectFormable_Alphabet() {
        this.nSearch = null;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.nSearch = CFG.langManager.get("Search");
        menuElements.add(new Button_Menu_Classic_Search("", CFG.PADDING * 2, 0, CFG.PADDING, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Search"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
            
            @Override
            protected String getTextToDraw() {
                return Menu_MapEditor_FormableCivs_SelectFormable_Alphabet.this.nSearch + ": " + super.getTextToDraw();
            }
        });
        if (CFG.chosen_AlphabetCharachter == null) {
            menuElements.add(new Button_Menu_Active(null, -1, CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true) {
                @Override
                protected void buildElementHover() {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AllCivilizations"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
        }
        else {
            menuElements.add(new Button_Menu_Classic(null, -1, CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true) {
                @Override
                protected void buildElementHover() {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AllCivilizations"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
        }
        String tempTADDED = null;
        String[] tagsSPLITED_ADDED = new String[0];
        int tagsSPLITED_ADDEDLength = 0;
        try {
            FileHandle tempFileTADDED;
            if (CFG.readLocalFiles()) {
                tempFileTADDED = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "formable_civs/" + "Age_of_Civilizations");
            }
            else {
                tempFileTADDED = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "formable_civs/" + "Age_of_Civilizations");
            }
            tempTADDED = tempFileTADDED.readString();
            tagsSPLITED_ADDED = tempTADDED.split(";");
            tagsSPLITED_ADDEDLength = tagsSPLITED_ADDED.length;
        }
        catch (GdxRuntimeException ex) {}
        final FileHandle tempFileT = Gdx.files.internal("game/civilizations/Age_of_Civilizations");
        final String tempT = tempFileT.readString();
        final String[] tagsSPLITED = tempT.split(";");
        String[] tagsSPLITED_ED = new String[0];
        try {
            FileHandle tempFileT_ED = null;
            if (CFG.isAndroid()) {
                tempFileT_ED = Gdx.files.local("game/civilizations_editor/Age_of_Civilizations");
            }
            else {
                tempFileT_ED = Gdx.files.internal("game/civilizations_editor/Age_of_Civilizations");
            }
            final String tempT_ED = tempFileT_ED.readString();
            tagsSPLITED_ED = tempT_ED.split(";");
        }
        catch (GdxRuntimeException ex2) {}
        this.lCharacters = new ArrayList<Character>();
        for (int i = 0, iSize = tagsSPLITED.length; i < iSize; ++i) {
            if (!CFG.isInFormableCivs(tagsSPLITED[i])) {
                boolean add = true;
                for (int j = 0; j < tagsSPLITED_ADDEDLength; ++j) {
                    if (tagsSPLITED_ADDED[j].equals(tagsSPLITED[i])) {
                        add = false;
                        break;
                    }
                }
                if (add) {
                    boolean addChar = true;
                    for (int a = 0; a < this.lCharacters.size(); ++a) {
                        if (this.lCharacters.get(a) == CFG.langManager.getCiv(tagsSPLITED[i]).charAt(0)) {
                            addChar = false;
                            break;
                        }
                    }
                    if (addChar) {
                        this.lCharacters.add(CFG.langManager.getCiv(tagsSPLITED[i]).charAt(0));
                    }
                }
            }
        }
        for (int i = 0, iSize = tagsSPLITED_ED.length; i < iSize; ++i) {
            if (!CFG.isInFormableCivs(tagsSPLITED_ED[i])) {
                boolean add = true;
                for (int j = 0; j < tagsSPLITED_ADDEDLength; ++j) {
                    if (tagsSPLITED_ADDED[j].equals(tagsSPLITED_ED[i])) {
                        add = false;
                        break;
                    }
                }
                if (add) {
                    boolean addChar = true;
                    for (int a = 0; a < this.lCharacters.size(); ++a) {
                        if (this.lCharacters.get(a) == CFG.langManager.getCiv(tagsSPLITED_ED[i]).charAt(0)) {
                            addChar = false;
                            break;
                        }
                    }
                    if (addChar) {
                        this.lCharacters.add(CFG.langManager.getCiv(tagsSPLITED_ED[i]).charAt(0));
                    }
                }
            }
        }
        for (int i = 0; i < this.lCharacters.size() - 1; ++i) {
            for (int k = i + 1; k < this.lCharacters.size(); ++k) {
                if (this.lCharacters.get(i) > this.lCharacters.get(k)) {
                    final char temp = this.lCharacters.get(i);
                    this.lCharacters.set(i, this.lCharacters.get(k));
                    this.lCharacters.set(k, temp);
                }
            }
        }
        for (int i = 0; i < this.lCharacters.size(); ++i) {
            if (CFG.chosen_AlphabetCharachter != null && this.lCharacters.get(i) == CFG.chosen_AlphabetCharachter.charAt(0)) {
                menuElements.add(new Button_Menu_Active("[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_HEIGHT * (i + 1) + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true));
            }
            else {
                menuElements.add(new Button_Menu_Classic("[" + this.lCharacters.get(i) + "]", -1, CFG.BUTTON_HEIGHT * (i + 1) + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, true));
            }
        }
        if (menuElements.get(menuElements.size() - 1).getPosX() + menuElements.get(menuElements.size() - 1).getWidth() < CFG.GAME_WIDTH) {
            final int tempElementWidth = (CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2) / (menuElements.size() - 1);
            int tempPosX = 0;
            for (int l = 0; l < menuElements.size() - 1; ++l) {
                if (l == 0) {
                    menuElements.get(l).setPosX(tempPosX);
                    menuElements.get(l).setWidth(CFG.BUTTON_WIDTH * 2);
                    tempPosX += menuElements.get(l).getWidth();
                }
                else {
                    menuElements.get(l).setPosX(tempPosX);
                    menuElements.get(l).setWidth(tempElementWidth);
                    tempPosX += menuElements.get(l).getWidth();
                }
            }
            menuElements.get(menuElements.size() - 1).setPosX(tempPosX);
            menuElements.get(menuElements.size() - 1).setWidth(CFG.GAME_WIDTH - tempPosX);
        }
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, true, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        if (CFG.sSearch != null) {
            this.getMenuElement(0).setText(CFG.sSearch);
        }
        this.getMenuElement(1).setText("[" + CFG.langManager.get("ALL") + "]");
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                CFG.showKeyboard();
            }
            case 1: {
                if (CFG.chosen_AlphabetCharachter != null || CFG.sSearch != null) {
                    CFG.chosen_AlphabetCharachter = null;
                    CFG.sSearch = null;
                    CFG.menuManager.setViewID(Menu.eMAP_EDITOR_FORMABLE_CIVS_SELECT_FORMABLE);
                }
            }
            default: {
                if (CFG.chosen_AlphabetCharachter == null || CFG.sSearch != null || CFG.chosen_AlphabetCharachter.charAt(0) != this.lCharacters.get(iID - 2)) {
                    CFG.chosen_AlphabetCharachter = "" + this.lCharacters.get(iID - 2);
                    CFG.sSearch = null;
                    CFG.menuManager.setViewID(Menu.eMAP_EDITOR_FORMABLE_CIVS_SELECT_FORMABLE);
                }
            }
        }
    }
}
