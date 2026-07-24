// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Slider_BG extends Slider
{
    protected Slider_BG(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.initSlider("", iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    protected Slider_BG(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        this.initSlider(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        ImageManager.getImage(Images.btn_menu_h).draw(oSB, iTranslateX, this.getPosY() - CFG.PADDING + iTranslateY, CFG.GAME_WIDTH);
        super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
}
