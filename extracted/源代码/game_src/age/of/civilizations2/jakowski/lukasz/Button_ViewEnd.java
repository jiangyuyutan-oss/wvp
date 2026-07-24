// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_ViewEnd extends Button_View
{
    protected Button_ViewEnd(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super(sText, iPosX, iPosY, iWidth, iHeight, isClickable);
    }
    
    @Override
    protected final void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(isActive ? Images.top_view_right_h : Images.top_view_right_last).draw2(oSB, this.getPosX() + iTranslateX, this.getHeight() - ImageManager.getImage(Images.top_view_right_last).getHeight() * 2, this.getWidth(), ImageManager.getImage(Images.top_view_right_last).getHeight(), true);
    }
}
