// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.files.FileHandle;
import java.io.IOException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Text_ServiceRibbon extends Text
{
    protected static final float FONT_SCALE = 0.7f;
    protected static final float FONT_SCALE2 = 0.6f;
    private int iSRID;
    private int iLevelID;
    private List<Color> lColors;
    private String sLevel;
    private int iLevelWidth;
    private String sLevel2;
    private int iLevelWidth2;
    private int iNum;
    
    protected Text_ServiceRibbon(final String sText, final int iPosX, final int iPosY, final int iWidth, final String nTagID, final int nLevelID, final int nNum, final int modified) {
        super(sText, 0, iPosX, iPosY, iWidth, Math.max(CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.SERVICE_RIBBON_HEIGHT + CFG.PADDING * 4));
        this.iSRID = 0;
        this.iLevelID = 0;
        this.iLevelID = nLevelID;
        this.lColors = new ArrayList<Color>();
        this.iNum = nNum;
        Civilization_GameData3 tempSR = null;
        String tempTag = nTagID;
        while (true) {
            if (tempTag.indexOf(";") > 0) {
                final String[] tData = tempTag.split(";");
                tempTag = tData[0];
                try {
                    try {
                        final FileHandle fileSR = Gdx.files.internal("game/civilizations/" + tempTag);
                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR.readBytes());
                    }
                    catch (GdxRuntimeException ex) {
                        try {
                            final FileHandle fileSR2 = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(tempTag));
                            tempSR = (Civilization_GameData3)CFG.deserialize(fileSR2.readBytes());
                        }
                        catch (GdxRuntimeException esx) {
                            try {
                                final FileHandle fileSR3 = Gdx.files.local("game/civilizations_editor/" + tempTag + "/" + tempTag);
                                tempSR = (Civilization_GameData3)CFG.deserialize(fileSR3.readBytes());
                            }
                            catch (GdxRuntimeException exr) {
                                try {
                                    final FileHandle fileSR4 = Gdx.files.internal("game/civilizations_editor/" + tempTag + "/" + tempTag);
                                    tempSR = (Civilization_GameData3)CFG.deserialize(fileSR4.readBytes());
                                }
                                catch (GdxRuntimeException eqr) {
                                    try {
                                        final FileHandle fileSR5 = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempTag) + "/" + CFG.ideologiesManager.getRealTag(tempTag));
                                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR5.readBytes());
                                    }
                                    catch (GdxRuntimeException eqrt) {
                                        final FileHandle fileSR6 = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(tempTag) + "/" + CFG.ideologiesManager.getRealTag(tempTag));
                                        tempSR = (Civilization_GameData3)CFG.deserialize(fileSR6.readBytes());
                                    }
                                }
                            }
                        }
                    }
                }
                catch (ClassNotFoundException e) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e);
                    }
                }
                catch (IOException e2) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e2);
                    }
                }
                if (tempSR.sr_GameData != null) {
                    this.iSRID = CFG.serviceRibbon_Manager.getSRID(tempSR.sr_GameData.getSRTAG());
                    if (modified != 0) {
                        this.iSRID -= modified;
                        if (this.iSRID >= CFG.serviceRibbon_Manager.getSRSize()) {
                            this.iSRID = CFG.serviceRibbon_Manager.getSRSize() - 1;
                        }
                        if (this.iSRID < 0) {
                            this.iSRID = CFG.serviceRibbon_Manager.getSRSize() - Math.abs(modified);
                        }
                        if (this.iSRID < 0) {
                            this.iSRID = CFG.serviceRibbon_Manager.getSRSize() - 1;
                        }
                    }
                    for (int i = 0; i < tempSR.sr_GameData.getColors().size(); ++i) {
                        this.lColors.add(new Color(tempSR.sr_GameData.getColor(i).getR(), tempSR.sr_GameData.getColor(i).getG(), tempSR.sr_GameData.getColor(i).getB(), 1.0f));
                    }
                    if (modified != 0 && this.lColors.size() < CFG.serviceRibbon_Manager.getSR(this.iSRID).getSize()) {
                        int iLeft = CFG.serviceRibbon_Manager.getSR(this.iSRID).getSize() - this.lColors.size();
                        this.lColors.add(new Color(1.0f, 1.0f, 1.0f, 1.0f));
                        final int n = --iLeft;
                        --iLeft;
                        if (n > 0) {
                            this.lColors.add(new Color(0.3137255f, 0.3137255f, 0.3137255f, 1.0f));
                        }
                        if (iLeft-- > 0) {
                            this.lColors.add(new Color(0.2509804f, 0.32941177f, 0.5882353f, 1.0f));
                        }
                        if (iLeft-- > 0) {
                            this.lColors.add(new Color(0.88235295f, 0.8156863f, 0.27058825f, 1.0f));
                        }
                        while (iLeft-- > 0) {
                            this.lColors.add(CFG.getRandomColor());
                        }
                    }
                }
                this.sLevel = CFG.langManager.get("Level") + ": ";
                CFG.glyphLayout.setText(CFG.fontMain, this.sLevel);
                this.iLevelWidth = (int)(CFG.glyphLayout.width * 0.6f);
                this.sLevel2 = "" + (this.iLevelID + 1);
                CFG.glyphLayout.setText(CFG.fontMain, this.sLevel2);
                this.iLevelWidth2 = (int)(CFG.glyphLayout.width * 0.6f);
                return;
            }
            continue;
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.175f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight());
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight(), true, false);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.75f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + CFG.SERVICE_RIBBON_WIDTH + CFG.PADDING * 4 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getHeight());
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() - 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 2, 1, true, false);
        oSB.setColor(Color.WHITE);
        CFG.serviceRibbon_Manager.drawSRLevel(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - CFG.SERVICE_RIBBON_HEIGHT / 2 + iTranslateY, this.iLevelID, 0, 0, this.iSRID, this.lColors);
        CFG.fontMain.getData().setScale(0.6f);
        CFG.drawText(oSB, this.sLevel, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iLevelWidth - this.iLevelWidth2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.6f) / 2 + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS_HOVER);
        CFG.drawText(oSB, this.sLevel2, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iLevelWidth2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.6f) / 2 + iTranslateY, CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, this.getText(), this.getPosX() + CFG.PADDING * 6 + CFG.SERVICE_RIBBON_WIDTH + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f) / 2 + iTranslateY, this.getColor(isActive));
        CFG.drawText(oSB, "" + this.iNum, this.getPosX() + CFG.PADDING * 6 + CFG.SERVICE_RIBBON_WIDTH + (int)(this.getTextWidth() * 0.7f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.7f) / 2 + iTranslateY, this.getIsHovered() ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : CFG.COLOR_TEXT_NUM_OF_PROVINCES);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_HOVERED : CFG.COLOR_TEXT_MODIFIER_NEUTRAL) : CFG.COLOR_BUTTON_GAME_TEXT_NOT_CLICKABLE);
    }
}
