// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_Menu_LR_MainMenu_TextScale_Important extends Button_Menu_LR_MainMenu
{
    protected Button_Menu_LR_MainMenu_TextScale_Important(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable);
    }
    
    protected Button_Menu_LR_MainMenu_TextScale_Important(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable, final boolean checkboxState) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, checkboxState);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.9f);
        if (isActive) {
            CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.9f / 2.0f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.9f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        else {
            CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() / 2 - (int)(this.getTextWidth() * 0.9f / 2.0f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.9f / 2.0f) + iTranslateY, this.getColor(isActive));
        }
        CFG.fontMain.getData().setScale(1.0f);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, isActive ? 0.0f : (this.getIsHovered() ? 0.3f : 0.25f)));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + (int)(this.getTextWidth() * 0.9f) / 2 + CFG.PADDING * 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, false, false);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, isActive ? 0.0f : (this.getIsHovered() ? 0.3f : 0.2f)));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() - 1 + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + (int)(this.getTextWidth() * 0.9f) / 2 + CFG.PADDING * 2 + iTranslateX, this.getPosY() - 1 + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + 1 + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, true, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + this.getWidth() / 2 + (int)(this.getTextWidth() * 0.9f) / 2 + CFG.PADDING * 2 + iTranslateX, this.getPosY() + 1 + this.getHeight() / 2 - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (this.getWidth() - CFG.PADDING * 8) / 2 - (int)(this.getTextWidth() * 0.9f) / 2, 1, false, false);
        oSB.setColor(Color.WHITE);
    }
}
