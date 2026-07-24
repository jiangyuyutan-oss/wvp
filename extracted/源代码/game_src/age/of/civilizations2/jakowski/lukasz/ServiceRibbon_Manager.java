// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import com.badlogic.gdx.files.FileHandle;
import java.io.OutputStream;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.List;

class ServiceRibbon_Manager
{
    private List<ServiceRibbon_GameData> lSR;
    private List<String> lTags;
    private int iSRSize;
    private List<List<Image>> lSRImages;
    private int iSRImagesSize;
    private List<Image> lSROverlayImages;
    private int iSROverlayImagesSize;
    
    protected final Statistics_Civ_GameData loadStatistics_Civ(final String nTag) {
        try {
            return (Statistics_Civ_GameData)CFG.deserialize(Gdx.files.local("saves/stats/civ/" + nTag).readBytes());
        }
        catch (GdxRuntimeException ex) {}
        catch (ClassNotFoundException ex2) {}
        catch (IOException ex3) {}
        return new Statistics_Civ_GameData(nTag);
    }
    
    protected final void saveStatistics_Civ(final Statistics_Civ_GameData statistics_Civ_GameData) {
        if (statistics_Civ_GameData.sTag.length() == 0) {
            return;
        }
        final OutputStream os = null;
        try {
            final FileHandle fileData = Gdx.files.local("saves/stats/civ/" + statistics_Civ_GameData.sTag);
            fileData.writeBytes(CFG.serialize(statistics_Civ_GameData), false);
            try {
                final FileHandle file = Gdx.files.local("saves/stats/civ/Age_of_Civilizations");
                final String tempTags = file.readString();
                final String[] tData = tempTags.split(";");
                boolean tAdd = true;
                for (int i = 0; i < tData.length; ++i) {
                    if (tData[i].equals(statistics_Civ_GameData.sTag)) {
                        tAdd = false;
                        break;
                    }
                }
                if (tAdd) {
                    final FileHandle fileSave = Gdx.files.local("saves/stats/civ/Age_of_Civilizations");
                    fileSave.writeString(tempTags + statistics_Civ_GameData.sTag + ";", false);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle fileSave2 = Gdx.files.local("saves/stats/civ/Age_of_Civilizations");
                fileSave2.writeString(statistics_Civ_GameData.sTag + ";", false);
            }
        }
        catch (IOException ex2) {}
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {}
            }
        }
    }
    
    protected boolean check_RequestTurns(final int nNumOfTurns) {
        return nNumOfTurns == this.getRequestTurns(this.getRequestTurns_Level(nNumOfTurns));
    }
    
    protected int getRequestTurns(final int iLevel) {
        switch (iLevel) {
            case 0: {
                return 50;
            }
            case 1: {
                return 250;
            }
            case 2: {
                return 500;
            }
            case 3: {
                return 1000;
            }
            case 4: {
                return 2000;
            }
            default: {
                return 0;
            }
        }
    }
    
    protected int getRequestTurns_Level(final int nNumOfTurns) {
        if (nNumOfTurns >= this.getRequestTurns(4)) {
            return 5;
        }
        if (nNumOfTurns >= this.getRequestTurns(3)) {
            return 4;
        }
        if (nNumOfTurns >= this.getRequestTurns(2)) {
            return 3;
        }
        if (nNumOfTurns >= this.getRequestTurns(1)) {
            return 2;
        }
        if (nNumOfTurns >= this.getRequestTurns(0)) {
            return 1;
        }
        return 0;
    }
    
    protected int getRequestRecruitedArmy(final int iLevel) {
        switch (iLevel) {
            case 0: {
                return 5000;
            }
            case 1: {
                return 100000;
            }
            case 2: {
                return 250000;
            }
            case 3: {
                return 500000;
            }
            case 4: {
                return 1000000;
            }
            default: {
                return 0;
            }
        }
    }
    
    protected int getRequestRecruitedArmy_Level(final int nNumOfTurns) {
        if (nNumOfTurns >= this.getRequestRecruitedArmy(4)) {
            return 5;
        }
        if (nNumOfTurns >= this.getRequestRecruitedArmy(3)) {
            return 4;
        }
        if (nNumOfTurns >= this.getRequestRecruitedArmy(2)) {
            return 3;
        }
        if (nNumOfTurns >= this.getRequestRecruitedArmy(1)) {
            return 2;
        }
        if (nNumOfTurns >= this.getRequestRecruitedArmy(0)) {
            return 1;
        }
        return 0;
    }
    
    protected boolean check_Request_ConquredProvinces(final int nNum) {
        return nNum == this.getRequestProvinces(this.getRequestProvinces_Level(nNum - 1));
    }
    
    protected int getRequestProvinces(final int i) {
        switch (i) {
            case 0: {
                return 10;
            }
            case 1: {
                return 50;
            }
            case 2: {
                return 75;
            }
            case 3: {
                return 125;
            }
            case 4: {
                return 200;
            }
            default: {
                return 0;
            }
        }
    }
    
    protected int getRequestProvinces_Level(final int nNum) {
        if (nNum >= this.getRequestProvinces(4)) {
            return 5;
        }
        if (nNum >= this.getRequestProvinces(3)) {
            return 4;
        }
        if (nNum >= this.getRequestProvinces(2)) {
            return 3;
        }
        if (nNum >= this.getRequestProvinces(1)) {
            return 2;
        }
        if (nNum >= this.getRequestProvinces(0)) {
            return 1;
        }
        return 0;
    }
    
    protected ServiceRibbon_Manager() {
        this.lSRImages = null;
        this.lSROverlayImages = null;
        this.loadSR();
        this.loadSRImages();
    }
    
    protected final void loadSR() {
        try {
            this.lSR = new ArrayList<ServiceRibbon_GameData>();
            this.lTags = new ArrayList<String>();
            final FileHandle tempFileT = Gdx.files.internal("game/service_ribbons/Age_of_Civilizations");
            final String tempT = tempFileT.readString();
            final String[] tagsSPLITED = tempT.split(";");
            for (int i = 0; i < tagsSPLITED.length; ++i) {
                try {
                    this.lSR.add((ServiceRibbon_GameData)CFG.deserialize(Gdx.files.internal("game/service_ribbons/" + tagsSPLITED[i]).readBytes()));
                    this.lTags.add(tagsSPLITED[i]);
                }
                catch (ClassNotFoundException ex) {}
                catch (IOException ex2) {}
            }
            this.iSRSize = this.lSR.size();
        }
        catch (GdxRuntimeException ex3) {}
    }
    
    protected final void drawSR(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nID, final List<Color> nColors) {
        for (int i = 0; i < this.lSR.get(nID).getSize(); ++i) {
            this.drawSROverlay(oSB, nPosX, nPosY, this.lSR.get(nID).getServiceRibbon_Overlay(i), nColors.get(i), 1);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawSR(final SpriteBatch oSB, final int nPosX, final int nPosY, final ServiceRibbon_GameData nSR, final List<Color> nColors, final int nExtraScale) {
        for (int i = 0; i < nSR.getSize(); ++i) {
            this.drawSROverlay(oSB, nPosX, nPosY, nSR.getServiceRibbon_Overlay(i), nColors.get(i), nExtraScale);
        }
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawSROverlay(final SpriteBatch oSB, final int nPosX, final int nPosY, final ServiceRibbon_Overlay_GameData nSROverlay, final Color nColor, final int nExtraScale) {
        oSB.setColor(nColor);
        if (nSROverlay.getReflected()) {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + (int)(nSROverlay.getPosX() * CFG.GUI_SCALE * nExtraScale), nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), (int)(nSROverlay.getWidth() * CFG.GUI_SCALE * nExtraScale), CFG.SERVICE_RIBBON_HEIGHT * nExtraScale);
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + CFG.SERVICE_RIBBON_WIDTH * nExtraScale - (int)(nSROverlay.getPosX() * CFG.GUI_SCALE * nExtraScale) - (int)(nSROverlay.getWidth() * CFG.GUI_SCALE * nExtraScale), nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), (int)(nSROverlay.getWidth() * CFG.GUI_SCALE * nExtraScale), CFG.SERVICE_RIBBON_HEIGHT * nExtraScale);
        }
        else {
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + (int)(nSROverlay.getPosX() * CFG.GUI_SCALE * nExtraScale), nPosY - ImageManager.getImage(Images.pix255_255_255).getHeight(), (int)(nSROverlay.getWidth() * CFG.GUI_SCALE * nExtraScale), CFG.SERVICE_RIBBON_HEIGHT * nExtraScale);
        }
    }
    
    protected final void drawSROver(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nExtraScale) {
        this.lSROverlayImages.get(0).draw(oSB, nPosX, nPosY - this.lSROverlayImages.get(0).getHeight(), CFG.SERVICE_RIBBON_WIDTH * nExtraScale, CFG.SERVICE_RIBBON_HEIGHT * nExtraScale);
    }
    
    protected final void drawSRLevel(final SpriteBatch oSB, final int nPosX, final int nPosY, final int iSRLevel, final int iSRStyle, final int iSROverStyle, final int nID, final List<Color> nColors) {
        this.drawSR(oSB, nPosX, nPosY, nID, nColors);
        this.lSROverlayImages.get(iSROverStyle).draw(oSB, nPosX, nPosY - this.lSROverlayImages.get(iSROverStyle).getHeight(), CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT);
        if (iSRLevel > 0) {
            this.lSRImages.get(iSRStyle).get(iSRLevel - 1).draw(oSB, nPosX, nPosY - this.lSRImages.get(iSRStyle).get(iSRLevel - 1).getHeight(), CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT);
        }
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight(), CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT / 4);
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.gradient).getHeight() + CFG.SERVICE_RIBBON_HEIGHT - CFG.SERVICE_RIBBON_HEIGHT / 4, CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT / 4, false, true);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
        CFG.drawRect(oSB, nPosX, nPosY - 1, CFG.SERVICE_RIBBON_WIDTH, CFG.SERVICE_RIBBON_HEIGHT);
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        CFG.drawRect(oSB, nPosX - 1, nPosY - 2, CFG.SERVICE_RIBBON_WIDTH + 2, CFG.SERVICE_RIBBON_HEIGHT + 2);
        oSB.setColor(Color.WHITE);
    }
    
    protected final void saveData() {
        final OutputStream os = null;
        try {
            final FileHandle fileData = Gdx.files.local("game/service_ribbons/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editorServiceRibbon_GameData), false);
            try {
                final FileHandle file = Gdx.files.internal("game/service_ribbons/Age_of_Civilizations");
                final String tempTags = file.readString();
                if (tempTags.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                    final FileHandle fileSave = Gdx.files.local("game/service_ribbons/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
                }
            }
            catch (GdxRuntimeException ex) {
                final FileHandle fileSave2 = Gdx.files.local("game/service_ribbons/Age_of_Civilizations");
                fileSave2.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        }
        catch (IOException ex2) {}
        finally {
            if (os != null) {
                try {
                    os.close();
                }
                catch (Exception ex3) {}
            }
        }
    }
    
    private final void loadSRImages() {
        if (this.lSRImages != null) {
            for (int i = 0; i < this.lSRImages.size(); ++i) {
                final int j = 0;
                while (j < this.lSRImages.get(i).size()) {
                    this.lSRImages.get(i).get(j).getTexture().dispose();
                    this.lSRImages.get(i).remove(j);
                }
            }
            this.lSRImages.clear();
        }
        if (this.lSROverlayImages != null) {
            final int i = 0;
            while (i < this.lSROverlayImages.size()) {
                this.lSROverlayImages.get(i).getTexture().dispose();
                this.lSROverlayImages.remove(i);
            }
        }
        this.lSRImages = new ArrayList<List<Image>>();
        this.lSROverlayImages = new ArrayList<Image>();
        final FileHandle tempFileT = Gdx.files.internal("UI/" + CFG.getRescouresPath() + "sr/" + "Age_of_Civilizations");
        final String tempT = tempFileT.readString();
        final String[] tagsSPLITED = tempT.split(";");
        for (int k = 0; k < tagsSPLITED.length; ++k) {
            try {
                final List<Image> tempSRImages = new ArrayList<Image>();
                for (int l = 1; l < 6; ++l) {
                    tempSRImages.add(new Image(new Texture("UI/" + CFG.getRescouresPath() + "sr/" + tagsSPLITED[k] + "/" + l + ".png"), Texture.TextureFilter.Linear));
                }
                this.lSRImages.add(tempSRImages);
            }
            catch (GdxRuntimeException ex) {}
        }
        final FileHandle tempFileT2 = Gdx.files.internal("UI/" + CFG.getRescouresPath() + "sr_over/" + "Age_of_Civilizations");
        final String tempT2 = tempFileT2.readString();
        final String[] tagsSPLITED2 = tempT2.split(";");
        for (int m = 0; m < tagsSPLITED2.length; ++m) {
            try {
                this.lSROverlayImages.add(new Image(new Texture("UI/" + CFG.getRescouresPath() + "sr_over/" + tagsSPLITED2[m] + ".png"), Texture.TextureFilter.Linear));
            }
            catch (GdxRuntimeException ex2) {}
        }
        this.iSRImagesSize = this.lSRImages.size();
        this.iSROverlayImagesSize = this.lSROverlayImages.size();
    }
    
    protected final ServiceRibbon_GameData getSR(final int i) {
        return this.lSR.get(i);
    }
    
    protected final int getSRID(final String nTag) {
        for (int i = 0; i < this.iSRSize; ++i) {
            if (this.lTags.get(i).equals(nTag)) {
                return i;
            }
        }
        return 0;
    }
    
    protected final ServiceRibbon_GameData getSR(final String nTag) {
        for (int i = 0; i < this.iSRSize; ++i) {
            if (this.lTags.get(i).equals(nTag)) {
                return this.lSR.get(i);
            }
        }
        return this.lSR.get(0);
    }
    
    protected final String getTag(final int i) {
        return this.lTags.get(i);
    }
    
    protected final int getSRSize() {
        return this.iSRSize;
    }
    
    protected final int getSRImagesSize() {
        return this.iSRImagesSize;
    }
    
    protected final int getSROverlayImagesSize() {
        return this.iSROverlayImagesSize;
    }
}
