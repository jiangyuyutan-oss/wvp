// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.util.List;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;

class Menu_MapEditor_WastelandMaps extends SliderMenu
{
    protected Menu_MapEditor_WastelandMaps() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Menu(null, -1, 0, CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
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
            for (int j = 0; j < tagsSPLITED.length; ++j) {
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + tagsSPLITED[j]);
                try {
                    final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                    menuElements.add(new Button_Menu(tempGameData.getName() + ": " + tempGameData.getWastelandProvincesSize() + " " + CFG.langManager.get("Provinces"), (int)(50.0f * CFG.GUI_SCALE), 0, CFG.BUTTON_HEIGHT * (j + 1) + CFG.PADDING * (j + 2), CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                        @Override
                        protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
                            CFG.map.getIcon(CFG.map.getActiveMapID()).draw(oSB, this.getPosX() + this.getTextPos() / 2 - CFG.map.getIcon(CFG.map.getActiveMapID()).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.map.getIcon(CFG.map.getActiveMapID()).getHeight() / 2 + iTranslateY);
                            super.drawText(oSB, iTranslateX, iTranslateY, isActive);
                        }
                    });
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
        }
        catch (GdxRuntimeException ex3) {}
        this.initMenuWithBackButton(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4, menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));
        this.getMenuElement(1).setText(CFG.langManager.get("AddNewWastelandMap"));
        this.getTitle().setText(CFG.langManager.get("WastelandMapsEditor"));
    }
    
    @Override
    protected final void actionElement(final int iID) {
        CFG.lCreateScenario_UndoWastelandProvinces = new ArrayList<Integer>();
        switch (iID) {
            case 0: {
                this.onBackPressed();
            }
            case 1: {
                CFG.RELOAD_SCENARIO = true;
                for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(i).getSeaProvince()) {
                        CFG.game.getProvince(i).setWasteland(-1);
                    }
                }
                CFG.brushTool = false;
                CFG.bSetWasteland_AvailableProvinces = true;
                CFG.EDITOR_ACTIVE_GAMEDATA_TAG = System.currentTimeMillis() + CFG.extraRandomTag();
                CFG.CREATE_SCENARIO_NAME = "";
                CFG.menuManager.setViewID(Menu.eMAP_EDITOR_WASTELAND_MAPS_EDIT);
            }
            default: {
                CFG.RELOAD_SCENARIO = true;
                for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(i).getSeaProvince()) {
                        CFG.game.getProvince(i).setWasteland(-1);
                    }
                }
                CFG.brushTool = false;
                CFG.bSetWasteland_AvailableProvinces = true;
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
                CFG.EDITOR_ACTIVE_GAMEDATA_TAG = tagsSPLITED[iID - 2];
                CFG.CREATE_SCENARIO_NAME = "";
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
                try {
                    final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                    for (int k = 0, iSize2 = tempGameData.getWastelandProvincesSize(); k < iSize2; ++k) {
                        try {
                            if (!CFG.game.getProvince(tempGameData.getWastelandProvinceID(k)).getSeaProvince()) {
                                CFG.game.getProvince(tempGameData.getWastelandProvinceID(k)).setWasteland(0);
                            }
                        }
                        catch (IndexOutOfBoundsException ex) {}
                    }
                    CFG.CREATE_SCENARIO_NAME = tempGameData.getName();
                }
                catch (ClassNotFoundException ex2) {}
                catch (IOException ex3) {}
                CFG.game.buildWastelandLevels();
                CFG.menuManager.setViewID(Menu.eMAP_EDITOR_WASTELAND_MAPS_EDIT);
            }
        }
    }
    
    @Override
    protected void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eMAP_EDITOR_EDIT);
        CFG.menuManager.setBackAnimation(true);
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            CFG.game.getProvince(i).setWasteland(-1);
        }
        CFG.lCreateScenario_UndoWastelandProvinces = null;
    }
}
