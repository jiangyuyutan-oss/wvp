// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Game_ColorPicker extends Button_Game
{
    protected Button_Game_ColorPicker(final int iPosX, final int iPosY, final boolean isClickable) {
        super("", 0, iPosX, iPosY, isClickable);
    }
    
    protected Button_Game_ColorPicker(final int iPosX, final int iPosY, final int nWidth, final boolean isClickable) {
        super("", 0, iPosX, iPosY, nWidth, isClickable);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        if (isActive) {
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.8f));
            ImageManager.getImage(Images.pickeIcon).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.pickeIcon).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.pickeIcon).getHeight() / 2 + iTranslateY);
            oSB.setColor(Color.WHITE);
        }
        else {
            ImageManager.getImage(Images.pickeIcon).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.pickeIcon).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.pickeIcon).getHeight() / 2 + iTranslateY);
        }
    }
}
