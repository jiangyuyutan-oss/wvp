// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_BotBar extends Button
{
    protected float FONT_SCALE;
    protected int iMinWidth;
    
    protected Button_BotBar(final String sText, final float FONT_SCALE, final int iPosX, final int iPosY, final int iMinWidth, final boolean isClickable, final boolean isVisible) {
        this.FONT_SCALE = 0.8f;
        this.iMinWidth = 0;
        super.init(sText, CFG.PADDING, iPosX, iPosY, iMinWidth, ImageManager.getImage(Images.bot_left).getHeight(), isClickable, isVisible, false, false, null);
        this.FONT_SCALE = FONT_SCALE;
        this.iMinWidth = iMinWidth;
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(Images.bot_left).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.bot_left).getHeight() + iTranslateY, this.getWidth() + ImageManager.getImage(Images.bot_left).getWidth() / 2, this.getHeight(), true, true);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(this.FONT_SCALE);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? new Color(0.56f, 0.56f, 0.56f, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? new Color(0.68f, 0.68f, 0.68f, 1.0f) : new Color(0.82f, 0.82f, 0.82f, 1.0f)) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        this.setWidth(this.iMinWidth);
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)(CFG.glyphLayout.width * this.FONT_SCALE);
            this.iTextHeight = (int)(CFG.glyphLayout.height * this.FONT_SCALE);
            if (super.getWidth() < this.iTextWidth + CFG.PADDING * 2) {
                this.setWidth(this.iTextWidth + CFG.PADDING * 2);
            }
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
}
