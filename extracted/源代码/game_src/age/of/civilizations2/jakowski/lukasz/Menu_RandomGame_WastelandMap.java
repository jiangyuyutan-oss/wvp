// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.files.FileHandle;
import java.util.List;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;

class Menu_RandomGame_WastelandMap extends SliderMenu
{
    protected static final int ANIMATION_TIME = 250;
    protected static long lTime;
    
    protected Menu_RandomGame_WastelandMap() {
        final int tempW = CFG.CIV_INFO_MENU_WIDTH;
        final int tempMaxH = CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4) - (CFG.BUTTON_HEIGHT + CFG.PADDING * 2) - CFG.PADDING;
        final int tempElemH = CFG.BUTTON_HEIGHT * 3 / 4;
        int tY = 0;
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_CNG_Options(null, -1, 0, tY, tempW, tempElemH, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        menuElements.add(new Button_CNG_Options_Text2(CFG.map.getMapName(CFG.map.getActiveMapID()), CFG.langManager.get("Provinces") + ": " + CFG.game.countLandProvinces(), CFG.PADDING * 2, 0, tY, tempW, tempElemH, true));
        tY += menuElements.get(menuElements.size() - 1).getHeight();
        for (int i = 1; i < CFG.map.getMapContinents().getContinentsSize(); ++i) {
            menuElements.add(new Button_CNG_Options_Text2(CFG.map.getMapContinents().getName(i), CFG.langManager.get("Provinces") + ": " + CFG.game.countContinentProvinces(i), CFG.PADDING * 2, 0, tY, tempW, tempElemH, true));
            tY += menuElements.get(menuElements.size() - 1).getHeight();
        }
        try {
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
            int tempLandProvinces = 0;
            for (int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (!CFG.game.getProvince(j).getSeaProvince()) {
                    ++tempLandProvinces;
                }
            }
            for (int j = 0; j < tagsSPLITED.length; ++j) {
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + tagsSPLITED[j]);
                try {
                    final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                    menuElements.add(new Button_CNG_Options_Text2(CFG.langManager.get(tempGameData.getName()), CFG.langManager.get("Provinces") + ": " + (tempLandProvinces - tempGameData.getWastelandProvincesSize()), CFG.PADDING * 2, 0, tY, tempW, tempElemH, true));
                    tY += menuElements.get(menuElements.size() - 1).getHeight();
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
        }
        catch (GdxRuntimeException ex3) {}
        menuElements.add(new Button_CNG_Options(null, -1, 0, menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight(), tempW, tempElemH, true));
        for (int i = 1; i < menuElements.size() - 1; ++i) {
            menuElements.get(i).setCurrent(i);
        }
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false) {
            @Override
            protected void draw(final SpriteBatch oSB, final int iTranslateX, final int nPosX, final int nPosY, final int nWidth, final boolean sliderMenuIsActive) {
                ImageManager.getImage(Images.new_game_top_edge_title).draw2(oSB, Menu_RandomGame_WastelandMap.this.getPosX() + iTranslateX, Menu_RandomGame_WastelandMap.this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_title).getHeight() - this.getHeight(), Menu_RandomGame_WastelandMap.this.getWidth() + 2, this.getHeight(), true, false);
                oSB.setColor(new Color(0.011f, 0.014f, 0.019f, 0.25f));
                ImageManager.getImage(Images.gradient).draw(oSB, Menu_RandomGame_WastelandMap.this.getPosX() + iTranslateX, Menu_RandomGame_WastelandMap.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() - this.getHeight() * 3 / 4, Menu_RandomGame_WastelandMap.this.getWidth(), this.getHeight() * 3 / 4, false, true);
                oSB.setColor(new Color(0.451f, 0.329f, 0.11f, 1.0f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, Menu_RandomGame_WastelandMap.this.getPosX() + iTranslateX, Menu_RandomGame_WastelandMap.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight(), Menu_RandomGame_WastelandMap.this.getWidth());
                oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
                ImageManager.getImage(Images.line_32_off1).draw(oSB, Menu_RandomGame_WastelandMap.this.getPosX() + iTranslateX, Menu_RandomGame_WastelandMap.this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight(), Menu_RandomGame_WastelandMap.this.getWidth(), 1);
                oSB.setColor(Color.WHITE);
                CFG.fontMain.getData().setScale(0.8f);
                CFG.drawText(oSB, this.getText(), nPosX + nWidth / 2 - (int)(this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, nPosY - this.getHeight() + this.getHeight() / 2 + 1 - (int)(this.getTextHeight() * 0.8f / 2.0f), CFG.COLOR_TEXT_OPTIONS_LEFT_NS);
                CFG.fontMain.getData().setScale(1.0f);
            }
        }, 0, ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2 + CFG.BUTTON_HEIGHT * 3 / 4, tempW, (tempMaxH < menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()) ? tempMaxH : (menuElements.get(menuElements.size() - 1).getPosY() + menuElements.get(menuElements.size() - 1).getHeight()), menuElements);
        this.setVisible(false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("CustomizeWasteland"));
        this.getMenuElement(this.getMenuElementsSize() - 1).setText(CFG.langManager.get("Back"));
        this.getTitle().setText(CFG.langManager.get("Maps"));
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_RandomGame_WastelandMap.lTime + 250L >= System.currentTimeMillis()) {
            iTranslateX += -this.getWidth() + (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_RandomGame_WastelandMap.lTime) / 250.0f));
            CFG.setRender_3(true);
        }
        ImageManager.getImage(Images.new_game_top_edge_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_top_edge_line).getHeight() + iTranslateY, this.getWidth() + 2, this.getHeight(), true, true);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight(), this.getWidth());
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.4f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight(), this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.5f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight(), this.getWidth() + 2);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawScrollPos(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if ((sliderMenuIsActive || this.getScrollModeY()) && !CFG.menuManager.getSliderMode()) {
            super.drawScrollPos(oSB, iTranslateX - 2, iTranslateY, sliderMenuIsActive);
        }
    }
    
    @Override
    protected void actionElement(final int iID) {
        if (iID == 0) {
            CFG.lCreateScenario_UndoWastelandProvinces = new ArrayList<Integer>();
            CFG.backToMenu = Menu.eCREATE_RANDOM_GAME;
            CFG.goToMenu = Menu.eCREATE_RANDOM_GAME;
            CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_AVAILABLE_PROVINCES);
            CFG.map.getMapCoordinates().centerToRandomMapPosition();
        }
        else if (iID == 1) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (!CFG.game.getProvince(i).getSeaProvince()) {
                    CFG.game.getProvince(i).setWasteland(-1);
                }
            }
            final List<String> tMess = new ArrayList<String>();
            final List<Color> tColor = new ArrayList<Color>();
            tMess.add(this.getMenuElement(iID).getText());
            tColor.add(Color.WHITE);
            tMess.add(CFG.langManager.get("Provinces") + ": " + CFG.game.countLandProvinces());
            tColor.add(CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
            CFG.toast.setInView(tMess, tColor);
        }
        else if (iID == this.getMenuElementsSize() - 1) {
            CFG.randomGameManager.checkCapitals();
            CFG.menuManager.setVisible_CreateRandomGame_Options(true);
            CFG.map.getMapCoordinates().centerToRandomMapPosition();
        }
        else if (iID <= CFG.map.getMapContinents().getContinentsSize()) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (!CFG.game.getProvince(i).getSeaProvince()) {
                    if (CFG.game.getProvince(i).getContinent() == iID - 1) {
                        CFG.game.getProvince(i).setWasteland(-1);
                    }
                    else {
                        CFG.game.getProvince(i).setWasteland(0);
                    }
                }
            }
            CFG.game.buildWastelandLevels();
            final List<String> tMess = new ArrayList<String>();
            final List<Color> tColor = new ArrayList<Color>();
            tMess.add(this.getMenuElement(iID).getText());
            tColor.add(Color.WHITE);
            tMess.add(CFG.langManager.get("Provinces") + ": " + CFG.game.countContinentProvinces(iID - 1));
            tColor.add(CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
            CFG.toast.setInView(tMess, tColor);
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
                final FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "wasteland_maps/" + tagsSPLITED[iID - 1 - CFG.map.getMapContinents().getContinentsSize()]);
                final WastelandMap_GameData tempGameData = (WastelandMap_GameData)CFG.deserialize(fileData.readBytes());
                for (int k = 0, iSize2 = tempGameData.getWastelandProvincesSize(); k < iSize2; ++k) {
                    CFG.game.getProvince(tempGameData.getWastelandProvinceID(k)).setWasteland(0);
                }
            }
            catch (ClassNotFoundException ex) {}
            catch (IOException ex2) {}
            catch (IndexOutOfBoundsException ex3) {}
            CFG.game.buildWastelandLevels();
            final List<String> tMess2 = new ArrayList<String>();
            final List<Color> tColor2 = new ArrayList<Color>();
            tMess2.add(this.getMenuElement(iID).getText());
            tColor2.add(Color.WHITE);
            tMess2.add(CFG.langManager.get("Provinces") + ": " + CFG.game.countLandProvinces_NotWasteland());
            tColor2.add(CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
            CFG.toast.setInView(tMess2, tColor2);
        }
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        super.setVisible(visible);
        Menu_RandomGame_WastelandMap.lTime = System.currentTimeMillis();
    }
    
    static {
        Menu_RandomGame_WastelandMap.lTime = 0L;
    }
}
