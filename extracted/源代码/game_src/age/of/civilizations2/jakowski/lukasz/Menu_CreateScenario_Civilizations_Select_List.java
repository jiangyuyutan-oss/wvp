// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;

class Menu_CreateScenario_Civilizations_Select_List extends SliderMenu
{
    private List<String> lCivsTags;
    private List<Image> lFlags;
    private List<Integer> lLoadedFlags_TagsIDs;
    
    protected Menu_CreateScenario_Civilizations_Select_List() {
        this.lCivsTags = null;
        this.lFlags = new ArrayList<Image>();
        this.lLoadedFlags_TagsIDs = new ArrayList<Integer>();
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        String[] tagsSPLITED = null;
        if (CFG.isDesktop()) {
            final List<String> tempFiles = CFG.getFileNames("game/civilizations/");
            for (int i = 0, iSize = tempFiles.size(); i < iSize; ++i) {
                if (tempFiles.get(i).equals("Age_of_Civilizations")) {
                    tempFiles.remove(i);
                    break;
                }
            }
            tagsSPLITED = new String[tempFiles.size()];
            for (int i = 0, iSize = tempFiles.size(); i < iSize; ++i) {
                tagsSPLITED[i] = tempFiles.get(i);
            }
        }
        else {
            final FileHandle tempFileT = Gdx.files.internal("game/civilizations/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            tagsSPLITED = tempT.split(";");
        }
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
        catch (GdxRuntimeException ex) {}
        this.lCivsTags = new ArrayList<String>();
        final List<String> lTempNames = new ArrayList<String>();
        final List<String> lTempTags = new ArrayList<String>();
        if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
            for (int j = 0, iSize2 = tagsSPLITED.length; j < iSize2; ++j) {
                if (CFG.langManager.getCiv(tagsSPLITED[j]).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0 && !CFG.isInTheGame(tagsSPLITED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED[j]));
                    lTempTags.add(tagsSPLITED[j]);
                }
            }
            for (int j = 0, iSize2 = tagsSPLITED_ED.length; j < iSize2; ++j) {
                if (CFG.langManager.getCiv(tagsSPLITED_ED[j]).toLowerCase().indexOf(CFG.sSearch.toLowerCase()) >= 0 && !CFG.isInTheGame(tagsSPLITED_ED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED_ED[j]));
                    lTempTags.add(tagsSPLITED_ED[j]);
                }
            }
            CFG.menuManager.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
            int nPosY = 0;
            int tID = 0;
            while (lTempNames.size() > 0) {
                int toAddID = 0;
                for (int k = 1; k < lTempNames.size(); ++k) {
                    if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(k))) {
                        toAddID = k;
                    }
                }
                menuElements.add(new Button_Menu(CFG.langManager.getCiv(lTempTags.get(toAddID)), (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * nPosY + CFG.PADDING * (nPosY + 1), CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT, true));
                menuElements.add(new Button_Menu_Classic_Wiki(tID++, CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT * nPosY + CFG.PADDING * (nPosY + 1), CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, CFG.BUTTON_HEIGHT, true) {
                    @Override
                    protected void buildElementHover() {
                        try {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Wiki") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getWikiInormationsLink_Clear(Menu_CreateScenario_Civilizations_Select_List.this.lCivsTags.get(this.getTextPos())), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        catch (IndexOutOfBoundsException ex) {
                            super.buildElementHover();
                        }
                    }
                });
                this.lCivsTags.add(lTempTags.get(toAddID));
                lTempNames.remove(toAddID);
                lTempTags.remove(toAddID);
                ++nPosY;
            }
        }
        else if (CFG.chosen_AlphabetCharachter == null) {
            menuElements.add(new Button_Menu(null, -1, 0, CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                @Override
                protected void buildElementHover() {
                    final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                    final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("EverySingleTimeRandomCiv")));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    this.menuElementHover = new MenuElement_Hover_v2(nElements);
                }
            });
            for (int j = 0, iSize2 = tagsSPLITED.length; j < iSize2; ++j) {
                if (!CFG.isInTheGame(tagsSPLITED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED[j]));
                    lTempTags.add(tagsSPLITED[j]);
                }
            }
            for (int j = 0, iSize2 = tagsSPLITED_ED.length; j < iSize2; ++j) {
                if (!CFG.isInTheGame(tagsSPLITED_ED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED_ED[j]));
                    lTempTags.add(tagsSPLITED_ED[j]);
                }
            }
            CFG.menuManager.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
            int nPosY = 0;
            int tID = 0;
            while (lTempNames.size() > 0) {
                int toAddID = 0;
                for (int k = 1; k < lTempNames.size(); ++k) {
                    if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(k))) {
                        toAddID = k;
                    }
                }
                menuElements.add(new Button_Menu(CFG.langManager.getCiv(lTempTags.get(toAddID)), (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * (nPosY + 1) + CFG.PADDING * (nPosY + 2), CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT, true));
                menuElements.add(new Button_Menu_Classic_Wiki(tID++, CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT * (nPosY + 1) + CFG.PADDING * (nPosY + 2), CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, CFG.BUTTON_HEIGHT, true) {
                    @Override
                    protected void buildElementHover() {
                        try {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Wiki") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getWikiInormationsLink_Clear(Menu_CreateScenario_Civilizations_Select_List.this.lCivsTags.get(this.getTextPos())), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        catch (IndexOutOfBoundsException ex) {
                            super.buildElementHover();
                        }
                    }
                });
                this.lCivsTags.add(lTempTags.get(toAddID));
                lTempNames.remove(toAddID);
                lTempTags.remove(toAddID);
                ++nPosY;
            }
        }
        else {
            for (int j = 0, iSize2 = tagsSPLITED.length; j < iSize2; ++j) {
                if (CFG.langManager.getCiv(tagsSPLITED[j]).charAt(0) == CFG.chosen_AlphabetCharachter.charAt(0) && !CFG.isInTheGame(tagsSPLITED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED[j]));
                    lTempTags.add(tagsSPLITED[j]);
                }
            }
            for (int j = 0, iSize2 = tagsSPLITED_ED.length; j < iSize2; ++j) {
                if (CFG.langManager.getCiv(tagsSPLITED_ED[j]).charAt(0) == CFG.chosen_AlphabetCharachter.charAt(0) && !CFG.isInTheGame(tagsSPLITED_ED[j])) {
                    lTempNames.add(CFG.langManager.getCiv(tagsSPLITED_ED[j]));
                    lTempTags.add(tagsSPLITED_ED[j]);
                }
            }
            CFG.menuManager.menuCreateScenario_SelectCivilizations_UpdateTitle(lTempNames.size());
            int nPosY = 0;
            int tID = 0;
            while (lTempNames.size() > 0) {
                int toAddID = 0;
                for (int k = 1; k < lTempNames.size(); ++k) {
                    if (CFG.compareAlphabetic_TwoString(lTempNames.get(toAddID), lTempNames.get(k))) {
                        toAddID = k;
                    }
                }
                menuElements.add(new Button_Menu(CFG.langManager.getCiv(lTempTags.get(toAddID)), (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * nPosY + CFG.PADDING * (nPosY + 1), CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT, true));
                menuElements.add(new Button_Menu_Classic_Wiki(tID++, CFG.GAME_WIDTH - (CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2), CFG.BUTTON_HEIGHT * nPosY + CFG.PADDING * (nPosY + 1), CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, CFG.BUTTON_HEIGHT, true) {
                    @Override
                    protected void buildElementHover() {
                        try {
                            final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                            final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Wiki") + ": "));
                            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getWikiInormationsLink_Clear(Menu_CreateScenario_Civilizations_Select_List.this.lCivsTags.get(this.getTextPos())), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                            nElements.add(new MenuElement_Hover_v2_Element2(nData));
                            nData.clear();
                            this.menuElementHover = new MenuElement_Hover_v2(nElements);
                        }
                        catch (IndexOutOfBoundsException ex) {
                            super.buildElementHover();
                        }
                    }
                });
                this.lCivsTags.add(lTempTags.get(toAddID));
                lTempNames.remove(toAddID);
                lTempTags.remove(toAddID);
                ++nPosY;
            }
        }
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT * 3 / 4 + CFG.BUTTON_HEIGHT + CFG.PADDING, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4 - CFG.BUTTON_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, menuElements, true, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        if (CFG.chosen_AlphabetCharachter == null && CFG.sSearch == null) {
            this.getMenuElement(0).setText(CFG.langManager.get("RandomCivilization"));
        }
    }
    
    @Override
    protected void updateMenuElements_IsInView() {
        super.updateMenuElements_IsInView();
        int i;
        for (int tempRandomButton = i = ((CFG.chosen_AlphabetCharachter == null && CFG.sSearch == null) ? 1 : 0); i < this.getMenuElementsSize(); i += 2) {
            final int tempTagID = this.getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
            if (this.getMenuElement(i).getIsInView()) {
                if (tempTagID < 0) {
                    this.loadFlag((i - tempRandomButton) / 2);
                }
            }
            else if (tempTagID >= 0) {
                this.lFlags.get(tempTagID).getTexture().dispose();
                this.lFlags.set(tempTagID, null);
                this.lFlags.remove(tempTagID);
                this.lLoadedFlags_TagsIDs.remove(tempTagID);
            }
        }
    }
    
    private final int getIsLoaded(final String nCivTag) {
        for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); ++i) {
            if (this.lCivsTags.get(this.lLoadedFlags_TagsIDs.get(i)).equals(nCivTag)) {
                return i;
            }
        }
        return -1;
    }
    
    private final int getFlagID(final int nCivTagID) {
        for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); ++i) {
            if (this.lLoadedFlags_TagsIDs.get(i) == nCivTagID) {
                return i;
            }
        }
        return 0;
    }
    
    private final void loadFlag(final int nCivTagID) {
        try {
            Label_0446: {
                try {
                    this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/" + this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
                }
                catch (GdxRuntimeException e) {
                    try {
                        this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/" + CFG.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
                    }
                    catch (GdxRuntimeException ex) {
                        if (CFG.isAndroid()) {
                            try {
                                this.lFlags.add(new Image(new Texture(Gdx.files.local("game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png")), Texture.TextureFilter.Nearest));
                            }
                            catch (GdxRuntimeException erq) {
                                this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png")), Texture.TextureFilter.Nearest));
                            }
                            break Label_0446;
                        }
                        this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/civilizations_editor/" + this.lCivsTags.get(nCivTagID) + "/" + this.lCivsTags.get(nCivTagID) + "_FL.png")), Texture.TextureFilter.Nearest));
                    }
                }
            }
        }
        catch (GdxRuntimeException e) {
            this.lFlags.add(new Image(new Texture(Gdx.files.internal("game/flags/ran.png")), Texture.TextureFilter.Nearest));
        }
        this.lLoadedFlags_TagsIDs.add(nCivTagID);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        final int tempRandomButton = (CFG.chosen_AlphabetCharachter == null && CFG.sSearch == null) ? 1 : 0;
        try {
            for (int i = tempRandomButton; i < this.getMenuElementsSize(); i += 2) {
                if (this.getMenuElement(i).getIsInView()) {
                    this.lFlags.get(this.getFlagID((i - tempRandomButton) / 2)).draw(oSB, this.getMenuElement(i).getPosX() + this.getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, this.getMenuElement(i).getPosY() - this.lFlags.get(this.getFlagID((i - tempRandomButton) / 2)).getHeight() + this.getMenuPosY() + this.getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                    ImageManager.getImage(Images.flag_rect).draw(oSB, this.getMenuElement(i).getPosX() + this.getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, this.getMenuElement(i).getPosY() + this.getMenuPosY() + this.getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
                }
            }
        }
        catch (IndexOutOfBoundsException ex) {}
        catch (NullPointerException ex2) {}
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(int iID) {
        switch (iID) {
            case 0: {
                if (CFG.chosen_AlphabetCharachter == null && CFG.sSearch == null) {
                    this.onBack();
                    CFG.game.createScenarioAddCivilization("ran", CFG.game.getActiveProvinceID(), true);
                    CFG.game.randomCivilizationColor(CFG.game.getCivsSize() - 1);
                    int iRandomCivID = 1;
                    for (int i = 1; i < CFG.game.getCivsSize() - 1; ++i) {
                        if (CFG.game.getCiv(i).getCivTag().equals("ran")) {
                            ++iRandomCivID;
                        }
                    }
                    CFG.game.getCiv(CFG.game.getCivsSize() - 1).setCivName(CFG.game.getCiv(CFG.game.getCivsSize() - 1).getCivName() + " " + iRandomCivID);
                    CFG.updateCreateScenario_Civilizations();
                    CFG.game.enableDrawCivilizationRegions(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), 0);
                    this.onBackPressed();
                    return;
                }
                break;
            }
        }
        iID -= ((CFG.chosen_AlphabetCharachter == null && CFG.sSearch == null) ? 1 : 0);
        if (iID % 2 == 0) {
            this.onBack();
            CFG.game.createScenarioAddCivilization(this.lCivsTags.get(iID / 2), CFG.game.getActiveProvinceID(), true);
            CFG.chosen_AlphabetCharachter = null;
            CFG.sSearch = null;
            CFG.updateCreateScenario_Civilizations();
            CFG.game.enableDrawCivilizationRegions(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(), 0);
            this.onBackPressed();
        }
        else {
            CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.lCivsTags.get(iID / 2);
            CFG.setDialogType(Dialog.GO_TO_WIKI);
        }
    }
    
    private final void onBack() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_CIVILIZATIONS);
        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() > 0) {
            CFG.game.disableDrawCivilizationRegions(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID());
        }
    }
    
    @Override
    protected void onBackPressed() {
        for (int i = 0; i < this.lFlags.size(); ++i) {
            this.lFlags.get(i).getTexture().dispose();
        }
        this.lFlags.clear();
        this.lLoadedFlags_TagsIDs.clear();
        this.lCivsTags.clear();
    }
}
