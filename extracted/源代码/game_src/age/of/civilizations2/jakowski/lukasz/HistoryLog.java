// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.io.Serializable;

class HistoryLog implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected static final float FONT_SCALE = 0.7f;
    protected static int ICON_WIDTH;
    protected HistoryLog_Types historyLog_Type;
    protected int iCivA;
    protected int iCivB;
    
    HistoryLog() {
        this.historyLog_Type = HistoryLog_Types.WAR_DECLARAION;
    }
    
    protected void updateLanguage() {
    }
    
    protected void draw(final SpriteBatch oSB, final int nTurnID, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, HistoryManager.lHistoryDates.get(nTurnID) + ": ", iPosX + HistoryLog.ICON_WIDTH + CFG.PADDING, iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_RANK);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    protected final void drawLeftIconBG(final SpriteBatch oSB, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.375f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, iPosX + HistoryLog.ICON_WIDTH - HistoryLog.ICON_WIDTH / 2, iPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), HistoryLog.ICON_WIDTH / 2, iHeight, true, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.225f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, iPosX + HistoryLog.ICON_WIDTH, iPosY - ImageManager.getImage(Images.slider_gradient).getHeight(), CFG.PADDING, iHeight);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.7f));
        ImageManager.getImage(Images.line_32_vertical).draw(oSB, iPosX + HistoryLog.ICON_WIDTH - 1, iPosY - ImageManager.getImage(Images.line_32_vertical).getHeight(), 1, iHeight, true, false);
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawLeftIcon(final SpriteBatch oSB, final int nImageID, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isActive) {
        this.drawLeftIconBG(oSB, iPosX, iPosY, iWidth, iHeight, isActive);
        ImageManager.getImage(nImageID).draw(oSB, iPosX + (int)((HistoryLog.ICON_WIDTH - ImageManager.getImage(nImageID).getWidth() * getImageScale(nImageID)) / 2.0f), iPosY + (int)((iHeight - ImageManager.getImage(nImageID).getHeight() * getImageScale(nImageID)) / 2.0f) - ImageManager.getImage(nImageID).getHeight(), (int)(ImageManager.getImage(nImageID).getWidth() * getImageScale(nImageID)), (int)(ImageManager.getImage(nImageID).getHeight() * getImageScale(nImageID)));
    }
    
    protected static final float getImageScale(final int nImageID) {
        return (CFG.TEXT_HEIGHT * 0.7f / ImageManager.getImage(nImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT * 0.7f / ImageManager.getImage(nImageID).getHeight()) : 1.0f;
    }
    
    protected static final float getImageScale_CrownVassal(final int nIdelogyID) {
        return (CFG.TEXT_HEIGHT * 0.7f / CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownVassalImage().getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT * 0.7f / CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownVassalImage().getHeight()) : 1.0f;
    }
    
    protected String getName() {
        return "";
    }
    
    static {
        HistoryLog.ICON_WIDTH = 0;
    }
}
