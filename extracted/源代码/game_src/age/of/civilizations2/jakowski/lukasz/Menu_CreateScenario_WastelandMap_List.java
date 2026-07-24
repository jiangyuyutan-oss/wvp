// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import java.util.List;
import java.util.ArrayList;

class Menu_CreateScenario_WastelandMap_List extends SliderMenu
{
    protected Menu_CreateScenario_WastelandMap_List() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Game_TextTwoLines(null, CFG.langManager.get("Provinces") + ": " + CFG.game.countLandProvinces(), -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH, true) {
            @Override
            protected void buildElementHover() {
                final List<MenuElement_Hover_v2_Element2> nElements = new ArrayList<MenuElement_Hover_v2_Element2>();
                final List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList<MenuElement_Hover_v2_Element_Type>();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(this.getText(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("NumberOfProvinces") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.countLandProvinces(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                this.menuElementHover = new MenuElement_Hover_v2(nElements);
            }
        });
        try {
            String[] tagsSPLITED = null;
            if (CFG.isDesktop()) {
                final List<String> tempFiles = CFG.getFileNames("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/");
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
                final FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + "Age_of_Civilizations");
                final String tempT = tempFileT.readString();
                tagsSPLITED = tempT.split(";");
            }
            int tempLandProvinces = 0;
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (!CFG.game.getProvince(i).getSeaProvince()) {
                    ++tempLandProvinces;
                }
            }
            for (int i = 0; i < tagsSPLITED.length; ++i) {
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + tagsSPLITED[i]);
                try {
                    final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                    menuElements.add(new Button_Game_TextTwoLines(CFG.langManager.get(tempGameData.getName()), CFG.langManager.get("Provinces") + ": " + (tempLandProvinces - tempGameData.getWastelandProvincesSize()), -1, CFG.PADDING * (i + 2), CFG.PADDING, CFG.BUTTON_WIDTH, true));
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
        }
        catch (GdxRuntimeException ex3) {}
        this.initMenu(null, 0, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.GAME_WIDTH - CFG.map.getMapBG().getMinimapWidth(), CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, true, false);
        this.updateLanguage();
        this.updatedButtonsWidth(CFG.PADDING, CFG.BUTTON_WIDTH);
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("World"));
    }
    
    @Override
    protected void updateMenuElements_IsInView() {
        super.updateMenuElements_IsInView_X();
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        ImageManager.getImage(Images.editor_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.editor_line).getHeight() + iTranslateY, this.getWidth(), CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.55f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.137f, 0.141f, 0.145f, 1.0f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY, 1, this.getHeight());
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        for (int i = 0; i < CFG.menuManager.getCreateScenario_WastelandContinents().getMenuElementsSize(); ++i) {
            CFG.menuManager.getCreateScenario_WastelandContinents().getMenuElement(i).setCheckboxState(true);
        }
        CFG.toast.setInView(this.getMenuElement(iID).getText());
        if (iID == 0) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                CFG.game.getProvince(i).setWasteland(-1);
            }
        }
        else {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (!CFG.game.getProvince(i).getSeaProvince()) {
                    CFG.game.getProvince(i).setWasteland(-1);
                }
            }
            String[] tagsSPLITED = null;
            if (CFG.isDesktop()) {
                final List<String> tempFiles = CFG.getFileNames("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/");
                for (int j = 0, iSize = tempFiles.size(); j < iSize; ++j) {
                    if (tempFiles.get(j).equals("Age_of_Civilizations")) {
                        tempFiles.remove(j);
                        break;
                    }
                }
                tagsSPLITED = new String[tempFiles.size()];
                for (int j = 0, iSize = tempFiles.size(); j < iSize; ++j) {
                    tagsSPLITED[j] = tempFiles.get(j);
                }
            }
            else {
                final FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + "Age_of_Civilizations");
                final String tempT = tempFileT.readString();
                tagsSPLITED = tempT.split(";");
            }
            try {
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + tagsSPLITED[iID - 1]);
                final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                for (int k = 0, iSize2 = tempGameData.getWastelandProvincesSize(); k < iSize2; ++k) {
                    CFG.game.getProvince(tempGameData.getWastelandProvinceID(k)).setWasteland(0);
                }
            }
            catch (ClassNotFoundException ex) {}
            catch (IOException ex2) {}
            catch (IndexOutOfBoundsException ex3) {}
            CFG.game.buildWastelandLevels();
        }
    }
}
