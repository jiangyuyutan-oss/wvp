// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_RandomGame_Players_Localization_Middle extends Button_New_Game_Players
{
    protected Button_RandomGame_Players_Localization_Middle(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final boolean isClickable) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, isClickable);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true, false);
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() * 2 + iTranslateY, this.getWidth(), ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true, true);
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.45f);
            ImageManager.getImage(Images.btn_localization).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.btn_localization).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_localization).getHeight() / 2 + iTranslateY, true);
        }
        else if (this.getIsHovered()) {
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true, false);
            ImageManager.getImage(Images.new_game_box_line_hover).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line_hover).getHeight() * 2 + iTranslateY, this.getWidth(), ImageManager.getImage(Images.new_game_box_line_hover).getHeight(), true, true);
            oSB.setColor(1.0f, 1.0f, 1.0f, 0.65f);
            ImageManager.getImage(Images.btn_localization).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.btn_localization).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_localization).getHeight() / 2 + iTranslateY, true);
        }
        else {
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box_line).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight(), true, false);
            ImageManager.getImage(Images.new_game_box_line).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.new_game_box_line).getHeight() * 2 + iTranslateY, this.getWidth(), ImageManager.getImage(Images.new_game_box_line).getHeight(), true, true);
            ImageManager.getImage(Images.btn_localization).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.btn_localization).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_localization).getHeight() / 2 + iTranslateY, true);
        }
        oSB.setColor(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + 1 + iTranslateX, this.getPosY() + 2 + iTranslateY, 1, this.getHeight() - 6);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
}
