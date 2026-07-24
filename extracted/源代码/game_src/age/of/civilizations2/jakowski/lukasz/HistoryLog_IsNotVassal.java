// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class HistoryLog_IsNotVassal extends HistoryLog
{
    private String sMess;
    private int iMessWidth;
    protected int iCivAWidth;
    
    protected HistoryLog_IsNotVassal(final int iCivA, final int iCivB) {
        this.historyLog_Type = HistoryLog_Types.IS_NOT_VASSAL;
        this.iCivA = iCivB;
        this.iCivB = iCivA;
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.sMess = CFG.langManager.get("CivBHasSwornFealtyToCivA");
        CFG.glyphLayout.setText(CFG.fontMain, this.sMess);
        this.iMessWidth = (int)(CFG.glyphLayout.width * 0.7f);
        try {
            CFG.glyphLayout.setText(CFG.fontMain, CFG.game.getCiv(this.iCivA).getCivName() + " ");
            this.iCivAWidth = (int)(CFG.glyphLayout.width * 0.7f);
        }
        catch (IndexOutOfBoundsException ex) {
            this.iCivAWidth = 0;
        }
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int nTurnID, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isActive) {
        this.drawLeftIconBG(oSB, iPosX, iPosY, iWidth, iHeight, isActive);
        try {
            CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().draw(oSB, iPosX + (int)((HistoryLog_IsNotVassal.ICON_WIDTH - CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(CFG.game.getCiv(this.iCivA).getIdeologyID())) / 2.0f), iPosY + (int)((iHeight - CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().getHeight() * HistoryLog.getImageScale_CrownVassal(CFG.game.getCiv(this.iCivA).getIdeologyID())) / 2.0f) - CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().getHeight(), (int)(CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(CFG.game.getCiv(this.iCivA).getIdeologyID())), (int)(CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.iCivA).getIdeologyID()).getiCrownVassalImage().getHeight() * HistoryLog.getImageScale_CrownVassal(CFG.game.getCiv(this.iCivA).getIdeologyID())));
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().draw(oSB, iPosX + (int)((HistoryLog_IsNotVassal.ICON_WIDTH - CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(0)) / 2.0f), iPosY + (int)((iHeight - CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().getHeight() * HistoryLog.getImageScale_CrownVassal(0)) / 2.0f) - CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().getHeight(), (int)(CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().getWidth() * HistoryLog.getImageScale_CrownVassal(0)), (int)(CFG.ideologiesManager.getIdeology(0).getiCrownVassalImage().getHeight() * HistoryLog.getImageScale_CrownVassal(0)));
        }
        super.draw(oSB, nTurnID, iPosX, iPosY, iWidth, iHeight, isActive);
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivA).getR() / 255.0f, CFG.game.getCiv(this.iCivA).getG() / 255.0f, CFG.game.getCiv(this.iCivA).getB() / 255.0f, 0.85f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, iPosX + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight(), 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.7f);
        try {
            CFG.game.getCiv(this.iCivA).getFlag().draw(oSB, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - CFG.game.getCiv(this.iCivA).getFlag().getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            CFG.drawText(oSB, CFG.game.getCiv(this.iCivA).getCivName(), iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_CIV_NAME);
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        }
        CFG.drawText(oSB, this.sMess, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth, iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_RANK);
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivB).getR() / 255.0f, CFG.game.getCiv(this.iCivA).getG() / 255.0f, CFG.game.getCiv(this.iCivA).getB() / 255.0f, 0.85f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, iPosX + 2 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight(), 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        oSB.setColor(Color.WHITE);
        try {
            CFG.game.getCiv(this.iCivB).getFlag().draw(oSB, iPosX + 4 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - CFG.game.getCiv(this.iCivA).getFlag().getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 4 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            CFG.drawText(oSB, CFG.game.getCiv(this.iCivB).getCivName(), iPosX + 4 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING * 2 + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) * 2 + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_CIV_NAME);
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX + 4 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 4 + HistoryLog_IsNotVassal.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        }
        CFG.fontMain.getData().setScale(1.0f);
    }
}
