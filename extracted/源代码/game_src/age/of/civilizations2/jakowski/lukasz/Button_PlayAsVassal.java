// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_PlayAsVassal extends Button
{
    protected Button_PlayAsVassal(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean checkboxState) {
        super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, true, checkboxState, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Checkbox buildCheckbox() {
        if (this.checkbox) {
            return new Checkbox() {
                @Override
                public void drawCheckBox(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean scrollableY) {
                    if (Button_PlayAsVassal.this.getCheckboxState()) {
                        oSB.setColor(new Color(0.55f, 0.8f, 0.0f, 0.4f));
                    }
                    else {
                        oSB.setColor(new Color(0.8f, 0.137f, 0.0f, 0.4f));
                    }
                    ImageManager.getImage(Images.slider_gradient).draw(oSB, Button_PlayAsVassal.this.getPosX() + Button_PlayAsVassal.this.getWidth() - Button_PlayAsVassal.this.getWidth() / 2 + iTranslateX, Button_PlayAsVassal.this.getPosY() - ImageManager.getImage(Images.slider_gradient).getHeight() + 1 + iTranslateY, Button_PlayAsVassal.this.getWidth() / 2, Button_PlayAsVassal.this.getHeight() - 2, true, false);
                    oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.3f));
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_PlayAsVassal.this.getPosX() + iTranslateX, Button_PlayAsVassal.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + 1 + iTranslateY, Button_PlayAsVassal.this.getWidth(), Button_PlayAsVassal.this.getHeight() / 4, false, false);
                    ImageManager.getImage(Images.gradient).draw(oSB, Button_PlayAsVassal.this.getPosX() + iTranslateX, Button_PlayAsVassal.this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + Button_PlayAsVassal.this.getHeight() - 1 + iTranslateY - Button_PlayAsVassal.this.getHeight() / 4, Button_PlayAsVassal.this.getWidth(), Button_PlayAsVassal.this.getHeight() / 4, false, true);
                    oSB.setColor(Color.WHITE);
                    CFG.drawRect_InfoBox_Left(oSB, Button_PlayAsVassal.this.getPosX() + iTranslateX, Button_PlayAsVassal.this.getPosY() + iTranslateY, Button_PlayAsVassal.this.getWidth(), Button_PlayAsVassal.this.getHeight());
                    if (Button_PlayAsVassal.this.getCheckboxState()) {
                        ImageManager.getImage(Images.icon_check_true).draw(oSB, Button_PlayAsVassal.this.getPosX() + Button_PlayAsVassal.this.getWidth() - CFG.PADDING - ImageManager.getImage(Images.icon_check_true).getWidth() + iTranslateX, Button_PlayAsVassal.this.getPosY() + Button_PlayAsVassal.this.getHeight() / 2 - ImageManager.getImage(Images.icon_check_true).getHeight() / 2 + iTranslateY);
                    }
                    else {
                        ImageManager.getImage(Images.icon_check_false).draw(oSB, Button_PlayAsVassal.this.getPosX() + Button_PlayAsVassal.this.getWidth() - CFG.PADDING - ImageManager.getImage(Images.icon_check_true).getWidth() + iTranslateX, Button_PlayAsVassal.this.getPosY() + Button_PlayAsVassal.this.getHeight() / 2 - ImageManager.getImage(Images.icon_check_false).getHeight() / 2 + iTranslateY);
                    }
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
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_HOVER : CFG.COLOR_TEXT_OPTIONS_NS) : CFG.COLOR_BUTTON_MENU_TEXT_NOT_CLICKABLE);
    }
}
