// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Game_Decline extends Button_Game
{
    protected Button_Game_Decline(final int iPosX, final int iPosY, final boolean isClickable) {
        super("", 0, iPosX, iPosY, isClickable);
    }
    
    @Override
    protected final void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
        if (isActive) {
            ImageManager.getImage(Images.btn_x_active).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.btn_x_active).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_x_active).getHeight() / 2 + iTranslateY);
        }
        else {
            if (this.getIsHovered()) {
                oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 0.8f));
            }
            ImageManager.getImage(Images.btn_x).draw(oSB, this.getPosX() + this.getWidth() / 2 - ImageManager.getImage(Images.btn_x).getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(Images.btn_x).getHeight() / 2 + iTranslateY);
            oSB.setColor(Color.WHITE);
        }
    }
}
