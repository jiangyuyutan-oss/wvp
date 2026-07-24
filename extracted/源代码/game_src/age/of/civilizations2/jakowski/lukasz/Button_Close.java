// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Close extends Button
{
    protected Button_Close(final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super.init("", 0, iPosX, iPosY, iWidth, iHeight, true, true, false, false, null);
    }
    
    @Override
    protected final void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(Images.btn_close).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + iTranslateY);
    }
}
