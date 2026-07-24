// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Add extends Button
{
    protected Button_Add(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (this.getClickable()) {
            if (isActive) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.75f));
            }
            else if (this.getIsHovered()) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.8f));
            }
            else {
                oSB.setColor(Color.WHITE);
            }
        }
        else if (isActive) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.35f));
        }
        else {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.5f));
        }
        ImageManager.getImage(Images.btn_add).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btn_add).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btn_add).getWidth(), this.getHeight() - ImageManager.getImage(Images.btn_add).getHeight());
        ImageManager.getImage(Images.btn_add).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btn_add).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btn_add).getHeight() + iTranslateY, ImageManager.getImage(Images.btn_add).getWidth(), this.getHeight() - ImageManager.getImage(Images.btn_add).getHeight(), true);
        ImageManager.getImage(Images.btn_add).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.btn_add).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btn_add).getWidth(), ImageManager.getImage(Images.btn_add).getHeight(), false, true);
        ImageManager.getImage(Images.btn_add).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btn_add).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.btn_add).getHeight() + iTranslateY, true, true);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected final Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? new Color(0.82f, 0.82f, 0.82f, 1.0f) : new Color(0.7f, 0.7f, 0.7f, 1.0f)) : new Color(0.764f, 0.764f, 0.764f, 0.6f));
    }
}
