// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_NewGameStyle_Middle extends Button
{
    protected Button_NewGameStyle_Middle(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final boolean isClickable) {
        super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, (int)(CFG.BUTTON_HEIGHT * 0.65f), isClickable, true, false, false);
    }
    
    protected Button_NewGameStyle_Middle(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_box_line_hover).getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight());
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_box_line_hover).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_box_line_hover).getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true);
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_box_line_hover).getWidth(), ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), false, true);
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_box_line_hover).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() * 2 + iTranslateY, ImageManager.getImage(Images.new_game_box_line_hover).getWidth(), ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true, true);
        }
        else {
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_box_line).getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight());
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_box_line).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_box_line).getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight(), true);
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight() * 2 + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_box_line).getWidth(), ImageManager.getImage(Images.new_game_box_line).getHeight(), false, true);
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_box_line).getWidth() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight() * 2 + iTranslateY, ImageManager.getImage(Images.new_game_box_line).getWidth(), ImageManager.getImage(Images.new_game_box_line).getHeight(), true, true);
        }
        oSB.setColor(new Color(CFG.COLOR_INFO_BOX_GRADIENT.r, CFG.COLOR_INFO_BOX_GRADIENT.g, CFG.COLOR_INFO_BOX_GRADIENT.b, 0.215f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - 4);
        oSB.setColor(new Color(CFG.COLOR_FLAG_FRAME.r, CFG.COLOR_FLAG_FRAME.g, CFG.COLOR_FLAG_FRAME.b, 0.325f));
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + 1 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        ImageManager.getImage(Images.line_32_off1).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - 2 - ImageManager.getImage(Images.line_32_off1).getHeight() + iTranslateY, this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            CFG.fontMain.getData().setScale(0.8f);
            CFG.drawText(oSB, this.getText(), this.getPosX() + ((this.getTextPos() < 0) ? (this.getWidth() / 2 - (int)(this.getTextWidth() * 0.8f / 2.0f)) : this.getTextPos()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f / 2.0f) + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
        else {
            CFG.fontMain.getData().setScale(0.8f);
            CFG.drawText(oSB, this.getText(), this.getPosX() + ((this.getTextPos() < 0) ? (this.getWidth() / 2 - (int)(this.getTextWidth() * 0.8f / 2.0f)) : this.getTextPos()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.getTextHeight() * 0.8f / 2.0f) + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return CFG.getColor_CivInfo_Text(isActive, this.getIsHovered());
    }
}
