// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Game_ArrowDown extends Button_Game
{
    protected Button_Game_ArrowDown(final int iPosX, final int iPosY, final boolean isClickable) {
        super("", 0, iPosX, iPosY, isClickable);
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive) {
            ImageManager.getImage(Images.arrow_active).draw(oSB, this.getPosX() - ImageManager.getImage(Images.arrow_active).getHeight() / 2 + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 + ImageManager.getImage(Images.arrow_active).getWidth() / 2 - ImageManager.getImage(Images.arrow_active).getHeight() + iTranslateY, ImageManager.getImage(Images.arrow_active).getWidth(), ImageManager.getImage(Images.arrow_active).getHeight(), 90.0f);
        }
        else {
            ImageManager.getImage(Images.arrow).draw(oSB, this.getPosX() - ImageManager.getImage(Images.arrow).getHeight() / 2 + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() / 2 + ImageManager.getImage(Images.arrow).getWidth() / 2 - ImageManager.getImage(Images.arrow).getHeight() + iTranslateY, ImageManager.getImage(Images.arrow).getWidth(), ImageManager.getImage(Images.arrow).getHeight(), 90.0f);
        }
    }
}
