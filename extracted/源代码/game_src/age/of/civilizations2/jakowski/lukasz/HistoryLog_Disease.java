// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HistoryLog_Disease extends HistoryLog
{
    private String sMess;
    private int iMessWidth;
    protected String sAllianceName;
    protected int iCivAWidth;
    
    protected HistoryLog_Disease(final int iProvinceID) {
        this.historyLog_Type = HistoryLog_Types.DISEASE;
        this.iCivA = CFG.game.getProvince(iProvinceID).getCivID();
        this.iCivB = iProvinceID;
        try {
            this.sAllianceName = CFG.plagueManager.getPlague_InGame(CFG.game.getProvince(iProvinceID).saveProvinceData.provincePlague.iPlagueID_InGame).getPlagueName();
        }
        catch (IndexOutOfBoundsException ex) {
            this.sAllianceName = CFG.langManager.get("Undiscovered");
        }
        catch (NullPointerException ex2) {
            this.sAllianceName = CFG.langManager.get("Undiscovered");
        }
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.sMess = CFG.langManager.get("Disease") + ":";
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
        this.drawLeftIcon(oSB, Images.disease, iPosX, iPosY, iWidth, iHeight, isActive);
        super.draw(oSB, nTurnID, iPosX, iPosY, iWidth, iHeight, isActive);
        try {
            oSB.setColor(new Color(CFG.game.getCiv(this.iCivA).getR() / 255.0f, CFG.game.getCiv(this.iCivA).getG() / 255.0f, CFG.game.getCiv(this.iCivA).getB() / 255.0f, 0.85f));
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, iPosX + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight(), 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.7f);
        try {
            CFG.game.getCiv(this.iCivA).getFlag().draw(oSB, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - CFG.game.getCiv(this.iCivA).getFlag().getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            CFG.drawText(oSB, CFG.game.getCiv(this.iCivA).getCivName(), iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_CIV_NAME);
        }
        catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.randomCivilizationFlag).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
            ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID), iPosY + (int)((iHeight - ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)) / 2.0f) - ImageManager.getImage(Images.flag_rect).getHeight(), (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * HistoryLog.getImageScale(Images.flag_rect)));
        }
        CFG.drawText(oSB, this.sMess, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth, iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_RANK);
        CFG.drawText(oSB, this.sAllianceName, iPosX + 2 + HistoryLog_Disease.ICON_WIDTH + CFG.PADDING * 2 + HistoryManager.lHistoryDatesWidth.get(nTurnID) + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * HistoryLog.getImageScale(Images.flag_rect)) + this.iCivAWidth + this.iMessWidth, iPosY + (int)((iHeight - CFG.TEXT_HEIGHT * 0.7f) / 2.0f), CFG.COLOR_TEXT_CIV_NAME);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected String getName() {
        return this.sAllianceName;
    }
}
