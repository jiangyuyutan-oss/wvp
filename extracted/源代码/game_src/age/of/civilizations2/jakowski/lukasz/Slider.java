// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Slider extends MenuElement
{
    protected int iMin;
    protected int iMax;
    public int iCurrentPosX;
    private String sText;
    private int iCurrent;
    private int iTextWidth;
    private int iTextHeight;
    private long lTime;
    protected int iDifference_CurrentPosX;
    private int iDifference_PosX;
    
    protected Slider() {
        this.iCurrentPosX = -1;
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.lTime = 0L;
        this.iDifference_CurrentPosX = 0;
        this.iDifference_PosX = 0;
    }
    
    protected Slider(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.iCurrentPosX = -1;
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.lTime = 0L;
        this.iDifference_CurrentPosX = 0;
        this.iDifference_PosX = 0;
        this.initSlider("", iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    protected Slider(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.iCurrentPosX = -1;
        this.sText = null;
        this.iTextWidth = -1;
        this.iTextHeight = -1;
        this.lTime = 0L;
        this.iDifference_CurrentPosX = 0;
        this.iDifference_PosX = 0;
        this.initSlider(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    protected void initSlider(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.setPosX(iPosX);
        this.setPosY(iPosY);
        this.setWidth(iWidth);
        this.setHeight(iHeight);
        this.sText = sText;
        this.iMin = iMin;
        this.iMax = iMax;
        this.iCurrent = iCurrent;
        this.updateSlider(-1);
        this.typeOfElement = TypeOfElement.SLIDER;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawSliderBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        this.drawSliderText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        this.drawSliderBorder(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        oSB.setColor(Color.WHITE);
    }
    
    protected final void drawSliderBG_UpdateAnimation() {
        if (this.iDifference_CurrentPosX != 0) {
            if (this.lTime == 0L) {
                this.lTime = System.currentTimeMillis();
            }
            this.iDifference_CurrentPosX = this.iDifference_PosX - (int)(this.iDifference_PosX * ((System.currentTimeMillis() - this.lTime) / 375.0f));
            CFG.setRender_3(true);
            if (System.currentTimeMillis() >= this.lTime + 375L) {
                this.iDifference_CurrentPosX = 0;
            }
        }
    }
    
    protected void drawSliderBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        this.drawSliderBG_UpdateAnimation();
        oSB.setColor(this.getColorLEFT().r, this.getColorLEFT().g, this.getColorLEFT().b, 0.7f);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getHeight());
        oSB.setColor(this.getColorLEFT().r * 1.3f, this.getColorLEFT().g * 1.3f, this.getColorLEFT().b * 1.3f, 1.0f);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, this.getHeight(), false, false);
        oSB.setColor(this.getColorRIGHT().r, this.getColorRIGHT().g, this.getColorRIGHT().b, 0.6f);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.iCurrentPosX + this.iDifference_CurrentPosX + iTranslateX, this.getPosY() - 1 + iTranslateY, this.getWidth() - this.iCurrentPosX - this.iDifference_CurrentPosX, this.getHeight());
        oSB.setColor(this.getColorRIGHT().r, this.getColorRIGHT().g, this.getColorRIGHT().b, 0.6f);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.iCurrentPosX + this.iDifference_CurrentPosX + iTranslateX, this.getPosY() - 1 + iTranslateY, this.getWidth() - this.iCurrentPosX - this.iDifference_CurrentPosX, this.getHeight(), true, false);
    }
    
    protected Color getColorLEFT() {
        return CFG.COLOR_SLIDER_LEFT_BG;
    }
    
    protected Color getColorRIGHT() {
        return CFG.COLOR_SLIDER_RIGHT_BG;
    }
    
    protected void drawSliderText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        CFG.drawTextWithShadow(oSB, this.getDrawText(), this.getPosX() + this.getWidth() / 2 - this.getTextWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.getTextHeight() / 2 + iTranslateY, new Color(0.945f, 0.945f, 0.945f, 1.0f));
    }
    
    protected void drawSliderBorder(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        oSB.setColor(new Color(0.008f, 0.012f, 0.014f, 0.3f));
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + iTranslateY, this.getWidth(), this.getHeight() / 4);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + this.getHeight() - this.getHeight() / 4 + iTranslateY, this.getWidth(), this.getHeight() / 4, false, true);
        oSB.setColor(0.05f, 0.06f, 0.065f, 0.45f);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY + 1, this.getWidth(), 1);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight() - 2 + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, this.getClickable() ? 1.0f : 0.5f));
        ImageManager.getImage(Images.slider_rect_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_rect_edge).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.slider_rect_edge).getWidth(), this.getHeight() - ImageManager.getImage(Images.slider_rect_edge).getHeight());
        ImageManager.getImage(Images.slider_rect_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.slider_rect_edge).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.slider_rect_edge).getHeight() + iTranslateY, ImageManager.getImage(Images.slider_rect_edge).getWidth(), this.getHeight() - ImageManager.getImage(Images.slider_rect_edge).getHeight(), true, false);
        ImageManager.getImage(Images.slider_rect_edge).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_rect_edge).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.slider_rect_edge).getWidth(), ImageManager.getImage(Images.slider_rect_edge).getHeight(), false, true);
        ImageManager.getImage(Images.slider_rect_edge).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.slider_rect_edge).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.slider_rect_edge).getHeight() * 2 + iTranslateY, ImageManager.getImage(Images.slider_rect_edge).getWidth(), ImageManager.getImage(Images.slider_rect_edge).getHeight(), true, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.3f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.line_32_off1).getHeight() + this.getHeight() - 1 + iTranslateY, this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
    }
    
    protected String getDrawText() {
        return this.sText + this.iCurrent;
    }
    
    @Override
    protected void updateSlider(int nX) {
        if (nX >= 0) {
            nX -= this.getPosX();
            this.iCurrent = (int)(nX * 100.0f / this.getWidth() * (this.iMax - this.iMin) / 100.0f + this.iMin);
        }
        if (this.iCurrent < this.iMin) {
            this.iCurrent = this.iMin;
        }
        else if (this.iCurrent > this.iMax) {
            this.iCurrent = this.iMax;
        }
        this.updateCurrentPosX();
        this.updateTextWidth();
        this.iDifference_CurrentPosX = 0;
        this.iDifference_PosX = 0;
    }
    
    private final void updateCurrentPosX() {
        this.iCurrentPosX = (int)((this.iCurrent - this.iMin) * 100.0f / (this.iMax - this.iMin) * this.getWidth() / 100.0f);
    }
    
    protected final void updateTextWidth() {
        CFG.glyphLayout.setText(CFG.fontMain, this.getDrawText());
        this.iTextWidth = (int)CFG.glyphLayout.width;
        this.iTextHeight = (int)CFG.glyphLayout.height;
    }
    
    @Override
    protected final String getText() {
        return this.sText;
    }
    
    @Override
    protected void setText(final String sText) {
        this.sText = sText;
        this.updateTextWidth();
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        final int tempCurr = this.iCurrentPosX;
        if (nCurrent > this.iMax) {
            this.iCurrent = this.iMax;
        }
        else if (nCurrent < this.iMin) {
            this.iCurrent = this.iMin;
        }
        else {
            this.iCurrent = nCurrent;
        }
        this.updateCurrentPosX();
        this.updateTextWidth();
        if (tempCurr != this.iCurrentPosX) {
            this.lTime = 0L;
            this.iDifference_CurrentPosX = tempCurr - this.iCurrentPosX;
            this.iDifference_PosX = this.iDifference_CurrentPosX;
        }
        CFG.setRender_3(true);
    }
    
    @Override
    protected final int getCurrent() {
        return this.iCurrent;
    }
    
    @Override
    protected int getTextWidth() {
        return this.iTextWidth;
    }
    
    @Override
    protected final int getTextHeight() {
        return this.iTextHeight;
    }
    
    @Override
    protected void setMin(final int iMin) {
        this.iMin = iMin;
        if (this.iCurrent < iMin) {
            this.iCurrent = iMin;
            this.updateTextWidth();
        }
    }
    
    @Override
    protected void setMax(final int iMax) {
        this.iMax = iMax;
        if (this.iCurrent > iMax) {
            this.iCurrent = iMax;
            this.updateTextWidth();
        }
    }
    
    @Override
    protected int getTextPos() {
        return this.iMax;
    }
    
    @Override
    protected void srollByWheel(final int nScoll) {
        this.setCurrent(this.getCurrent() + nScoll);
    }
    
    @Override
    protected boolean getIsScrollable() {
        return true;
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_CLICK3;
    }
}
