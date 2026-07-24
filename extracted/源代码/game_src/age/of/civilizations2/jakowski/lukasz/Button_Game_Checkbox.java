// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Game_Checkbox extends Button
{
    protected Button_Game_Checkbox(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int nWidth, final boolean isClickable, final boolean checkBoxState) {
        super.init(sText, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, false, checkBoxState, null);
        super.setCheckbox(true);
    }
    
    @Override
    protected final void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            if (this.getCheckboxState()) {
                ImageManager.getImage(Images.btn_clear_checkbox_false).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btnh_clear).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth(), ImageManager.getImage(Images.btnh_clear).getHeight());
                ImageManager.getImage(Images.btn_clear_checkbox_false).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
            }
            else {
                ImageManager.getImage(Images.btn_clear_checkbox_true).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btnh_clear).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth(), ImageManager.getImage(Images.btnh_clear).getHeight());
                ImageManager.getImage(Images.btn_clear_checkbox_true).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
            }
        }
        else if (this.getCheckboxState()) {
            ImageManager.getImage(Images.btn_clear_checkbox_true).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btnh_clear).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth(), ImageManager.getImage(Images.btnh_clear).getHeight());
            ImageManager.getImage(Images.btn_clear_checkbox_true).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
        }
        else {
            ImageManager.getImage(Images.btn_clear_checkbox_false).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.btnh_clear).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth(), ImageManager.getImage(Images.btnh_clear).getHeight());
            ImageManager.getImage(Images.btn_clear_checkbox_false).draw(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.btnh_clear).getWidth() + iTranslateX, this.getPosY() + iTranslateY, true);
        }
    }
    
    @Override
    protected final Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? (this.getCheckboxState() ? (this.getIsHovered() ? new Color(0.33f, 0.48f, 0.008f, 1.0f) : new Color(0.396f, 0.576f, 0.012f, 1.0f)) : (this.getIsHovered() ? new Color(0.584f, 0.075f, 0.004f, 1.0f) : new Color(0.643f, 0.113f, 0.008f, 1.0f))) : new Color(0.674f, 0.09f, 0.066f, 0.5f));
    }
}
