// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Transparent_WithHoverEnabled extends Button
{
    protected Button_Transparent_WithHoverEnabled(final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init("", 0, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
    }
    
    protected Button_Transparent_WithHoverEnabled(final int iTextPos, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final boolean isClickable) {
        super.init("", iTextPos, iPosX, iPosY, iWidth, iHeight, isClickable, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
    }
}
