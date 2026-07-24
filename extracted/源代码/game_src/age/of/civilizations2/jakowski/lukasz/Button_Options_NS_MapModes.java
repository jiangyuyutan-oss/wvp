// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Options_NS_MapModes extends Button_Options_NS
{
    protected static final float FONT_SCALE = 0.7f;
    private int iCurrent;
    
    protected Button_Options_NS_MapModes(final int iCurrent, final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
        this.iCurrent = 0;
        this.iCurrent = iCurrent;
    }
    
    protected Button_Options_NS_MapModes(final int iCurrent, final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean checkboxState) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, checkboxState);
        this.iCurrent = 0;
        this.iCurrent = iCurrent;
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.pix255_255_255).getHeight(), this.getWidth(), this.getHeight() - CFG.PADDING);
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, isActive ? 0.225f : (this.getIsHovered() ? 0.175f : 0.4f)));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth() / 2, this.getHeight() - CFG.PADDING, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX + this.getWidth() - this.getWidth() / 2, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth() / 2, this.getHeight() - CFG.PADDING, true, false);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.45f);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.gradient).getHeight(), this.getWidth(), (this.getHeight() - CFG.PADDING) / 5);
        oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
        ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY + (this.getHeight() - CFG.PADDING) - (this.getHeight() - CFG.PADDING) / 5 - ImageManager.getImage(Images.gradient).getHeight(), this.getWidth(), (this.getHeight() - CFG.PADDING) / 5, false, true);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, (isActive || this.getIsHovered()) ? 0.4f : 0.3f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth(), 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY + (this.getHeight() - CFG.PADDING) - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth(), 1);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth(), 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY + (this.getHeight() - CFG.PADDING) - 1 - ImageManager.getImage(Images.slider_gradient).getHeight(), this.getWidth(), 1, true, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, (isActive || this.getIsHovered()) ? 0.325f : 0.225f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY - ImageManager.getImage(Images.line_32_off1).getHeight(), this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + iTranslateY + (this.getHeight() - CFG.PADDING) - 1 - ImageManager.getImage(Images.line_32_off1).getHeight(), this.getWidth(), 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.175f));
        CFG.drawRect(oSB, this.getPosX() + iTranslateX - 1, this.getPosY() + CFG.PADDING / 2 + iTranslateY - 2, this.getWidth() + 2, this.getHeight() - CFG.PADDING + 2);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected Checkbox buildCheckbox() {
        if (this.checkbox) {
            return new Checkbox() {
                @Override
                public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
                    if (Button_Options_NS_MapModes.this.getCheckboxState()) {
                        oSB.setColor(CFG.COLOR_TEXT_CHECKBOX_TRUE);
                    }
                    else {
                        oSB.setColor(CFG.COLOR_TEXT_CHECKBOX_FALSE);
                    }
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_Options_NS_MapModes.this.getPosX() + iTranslateX, Button_Options_NS_MapModes.this.getPosY() + CFG.PADDING / 2 + (Button_Options_NS_MapModes.this.getHeight() - CFG.PADDING) / 4 + iTranslateY - ImageManager.getImage(Images.gradient).getHeight(), Button_Options_NS_MapModes.this.getWidth(), (Button_Options_NS_MapModes.this.getHeight() - CFG.PADDING) * 3 / 4, false, true);
                    oSB.setColor(0.0f, 0.0f, 0.0f, 0.375f);
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_Options_NS_MapModes.this.getPosX() + iTranslateX, Button_Options_NS_MapModes.this.getPosY() + CFG.PADDING / 2 + iTranslateY + (Button_Options_NS_MapModes.this.getHeight() - CFG.PADDING) - (Button_Options_NS_MapModes.this.getHeight() - CFG.PADDING) / 5 - ImageManager.getImage(Images.gradient).getHeight(), Button_Options_NS_MapModes.this.getWidth(), (Button_Options_NS_MapModes.this.getHeight() - CFG.PADDING) / 5, false, true);
                    oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.65f));
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, Button_Options_NS_MapModes.this.getPosX() + iTranslateX, Button_Options_NS_MapModes.this.getPosY() + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), Button_Options_NS_MapModes.this.getWidth() / 4, Button_Options_NS_MapModes.this.getHeight(), false, false);
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, Button_Options_NS_MapModes.this.getPosX() + Button_Options_NS_MapModes.this.getWidth() - Button_Options_NS_MapModes.this.getWidth() / 4 + iTranslateX, Button_Options_NS_MapModes.this.getPosY() + iTranslateY - ImageManager.getImage(Images.slider_gradient).getHeight(), Button_Options_NS_MapModes.this.getWidth() / 4, Button_Options_NS_MapModes.this.getHeight(), true, false);
                    oSB.setColor(Color.WHITE);
                }
            };
        }
        return new Checkbox() {
            @Override
            public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
            }
        };
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        if (this.getTextPos() < 0) {
            if (isActive) {
                CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.7f / 2.0f) + iTranslateX, this.getPosY() + CFG.PADDING / 2 + (this.getHeight() - CFG.PADDING) / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
            }
            else {
                CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.7f / 2.0f) + iTranslateX, this.getPosY() + CFG.PADDING / 2 + (this.getHeight() - CFG.PADDING) / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
            }
        }
        else if (isActive) {
            CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + (this.getHeight() - CFG.PADDING) / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        else {
            CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + CFG.PADDING / 2 + (this.getHeight() - CFG.PADDING) / 2 - (int)(this.getTextHeight() * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected boolean getCheckboxState() {
        return this.getCurrent() == CFG.viewsManager.getActiveViewID();
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.iCurrent = nCurrent;
    }
    
    @Override
    protected int getCurrent() {
        return this.iCurrent;
    }
    
    @Override
    protected final Color getColor(final boolean isActive) {
        return (isActive || this.getCheckboxState()) ? CFG.COLOR_TEXT_TOP_VIEWS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_TOP_VIEWS_HOVER : CFG.COLOR_TEXT_TOP_VIEWS) : CFG.COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE);
    }
}
