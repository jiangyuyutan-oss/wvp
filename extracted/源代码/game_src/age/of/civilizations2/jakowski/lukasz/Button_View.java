// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_View extends Button
{
    protected Button_View(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init(sText, -1, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(isActive ? Images.top_view_right_h : Images.top_view_right).draw2(oSB, this.getPosX() + iTranslateX, this.getHeight() - ImageManager.getImage(Images.top_view_right).getHeight() * 2, this.getWidth(), ImageManager.getImage(Images.top_view_right).getHeight(), true);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            CFG.fontMain.getData().setScale(0.6f);
            CFG.drawText(oSB, this.getText(), this.getPosX() + ((this.getTextPos() < 0) ? (this.getWidth() / 2 - (int)(this.getTextWidth() * 0.6f / 2.0f)) : this.getTextPos()) + iTranslateX, this.getPosY() + ImageManager.getImage(Images.top_left2).getHeight() + (this.getHeight() - ImageManager.getImage(Images.top_left2).getHeight() - 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.6f / 2.0f) + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
        else {
            CFG.fontMain.getData().setScale(0.6f);
            CFG.drawText(oSB, this.getText(), this.getPosX() + ((this.getTextPos() < 0) ? (this.getWidth() / 2 - (int)(this.getTextWidth() * 0.6f / 2.0f)) : this.getTextPos()) + iTranslateX, this.getPosY() + ImageManager.getImage(Images.top_left2).getHeight() + (this.getHeight() - ImageManager.getImage(Images.top_left2).getHeight() - 2) / 2 - (int)(CFG.TEXT_HEIGHT * 0.6f / 2.0f) + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
    }
    
    @Override
    protected final Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_TOP_VIEWS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_TOP_VIEWS_HOVER : CFG.COLOR_TEXT_TOP_VIEWS) : CFG.COLOR_TEXT_TOP_VIEWS_NOT_CLICKABLE);
    }
}
