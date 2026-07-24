// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

public class Slider_FlagAction_Taxes extends Slider
{
    protected static final Color bgColor;
    protected static final float TEXT_SCALE = 0.7f;
    protected static final float TEXT2_SCALE = 0.85f;
    private String sTextLeft;
    private String sHappiness;
    private int iHappinessWidth;
    private int iImageID;
    private String sText2;
    private int iText2Width;
    private Color tColor;
    private String sText3;
    private int iText3Width;
    private String sText4;
    private int iText4Width;
    
    protected Slider_FlagAction_Taxes(final String sText, final String nTextLeft, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.iHappinessWidth = 0;
        this.iText2Width = 0;
        this.iText3Width = 0;
        this.iText4Width = 0;
        this.initSlider(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
        this.setText(sText);
        this.sText2 = " " + CFG.langManager.get("PerTurn");
        CFG.glyphLayout.setText(CFG.fontMain, this.sText2);
        this.iText2Width = (int)(CFG.glyphLayout.width * 0.7f);
        this.sTextLeft = nTextLeft;
        this.sText3 = " " + CFG.langManager.get("Happiness") + ": ";
        this.sText4 = "" + CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getHappiness() + "%";
        CFG.glyphLayout.setText(CFG.fontMain, this.sText3);
        this.iText3Width = (int)(CFG.glyphLayout.width * 0.7f);
        CFG.glyphLayout.setText(CFG.fontMain, this.sText4);
        this.iText4Width = (int)(CFG.glyphLayout.width * 0.7f);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawSliderBG_UpdateAnimation();
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.25f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() + CFG.PADDING * 2, this.getHeight());
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth() + CFG.PADDING * 2, this.getHeight() * 3 / 5, false, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.275f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 4, this.getHeight(), false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() - CFG.PADDING + this.getWidth() + CFG.PADDING * 2 - this.getWidth() / 4 + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 4, this.getHeight(), true, false);
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.65f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() + CFG.PADDING * 2, 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth() + CFG.PADDING * 2, 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.175f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getSliderHeight());
        oSB.setColor(new Color(this.getColorLEFT().r, this.getColorLEFT().g, this.getColorLEFT().b, this.getColorLEFT().a));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getSliderHeight());
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getSliderHeight());
        oSB.setColor(new Color(this.getColorLEFT().r, this.getColorLEFT().g, this.getColorLEFT().b, this.getColorLEFT().a * 0.92f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getSliderHeight());
        for (int i = 1; i < 10; ++i) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.04f));
            ImageManager.getImage(Images.line_32_vertical).draw2(oSB, this.getPosX() + this.getWidth() / 10 * i + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, this.getSliderHeight());
        }
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - CFG.PADDING + 1 - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), CFG.PADDING, false, true);
        oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE.r, CFG.COLOR_NEW_GAME_EDGE_LINE.g, CFG.COLOR_NEW_GAME_EDGE_LINE.b, 0.7f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        if (isActive) {
            oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.045f));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
            ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        }
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.65f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING + 1 - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.8f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 8, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 8, 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 8 + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 8, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() - this.getWidth() / 8 + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.getWidth() / 8, 1, true, false);
        oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE.r, CFG.COLOR_NEW_GAME_EDGE_LINE.g, CFG.COLOR_NEW_GAME_EDGE_LINE.b, 0.9f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).ACCEPTABLE_TAXATION) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.375f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() - 1 + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).ACCEPTABLE_TAXATION) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + 1 + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).ACCEPTABLE_TAXATION) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sTextLeft, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(CFG.TEXT_HEIGHT * 0.8f) + iTranslateY, this.getColor(isActive));
        ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 3 - this.iHappinessWidth - this.iText2Width - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID)) - ImageManager.getImage(this.iImageID).getHeight() + iTranslateY, (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID)));
        CFG.fontMain.getData().setScale(0.7f);
        if (this.getIsHovered() || isActive) {
            oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.85f));
            ImageManager.getImage(Images.line_32_vertical).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 4 - this.iHappinessWidth - this.iText2Width - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID)) - ImageManager.getImage(Images.line_32_vertical).getHeight() + iTranslateY, 1, (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID)));
            oSB.setColor(Color.WHITE);
            CFG.drawTextWithShadow(oSB, this.sText4, this.getPosX() + this.getWidth() - CFG.PADDING * 5 - this.iText4Width - this.iHappinessWidth - this.iText2Width - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, CFG.COLOR_TEXT_NUM_OF_PROVINCES);
            CFG.drawTextWithShadow(oSB, this.sText3, this.getPosX() + this.getWidth() - CFG.PADDING * 5 - this.iText4Width - this.iText3Width - this.iHappinessWidth - this.iText2Width - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)) + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS);
        }
        CFG.drawTextWithShadow(oSB, this.sHappiness, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iHappinessWidth - this.iText2Width + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, this.tColor);
        CFG.drawTextWithShadow(oSB, this.sText2, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iText2Width + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING * 2 - this.getSliderHeight() - (int)(CFG.TEXT_HEIGHT * 0.7f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColorLEFT() {
        return new Color(CFG.COLOR_GRADIENT_TITLE_BLUE.r, CFG.COLOR_GRADIENT_TITLE_BLUE.g, CFG.COLOR_GRADIENT_TITLE_BLUE.b, 0.75f);
    }
    
    protected Color getColor(final boolean isActive) {
        return isActive ? new Color(0.71f, 0.71f, 0.71f, 1.0f) : (this.getIsHovered() ? new Color(0.82f, 0.82f, 0.82f, 1.0f) : Color.WHITE);
    }
    
    @Override
    protected String getDrawText() {
        return this.getText();
    }
    
    protected int getSliderHeight() {
        return CFG.PADDING * 3;
    }
    
    private final float getImageScale(final float fScale, final int nImageID) {
        return this.getTextHeight() * fScale / ImageManager.getImage(nImageID).getHeight();
    }
    
    @Override
    protected final void setText(final String sText) {
        this.sHappiness = sText.substring(0, (sText.length() > 7) ? 7 : sText.length());
        CFG.glyphLayout.setText(CFG.fontMain, this.sHappiness);
        this.iHappinessWidth = (int)(CFG.glyphLayout.width * 0.7f);
    }
    
    @Override
    protected void setMax(final int iMax) {
        this.iImageID = ((iMax == 0) ? Images.happiness : ((iMax == 1) ? Images.happiness1 : Images.happiness2));
        this.tColor = ((iMax == 0) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
    }
    
    static {
        bgColor = new Color(0.0f, 0.0f, 0.0f, 0.3f);
    }
}
