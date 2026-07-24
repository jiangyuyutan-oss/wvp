// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Text_Scrollable_CNG_Options extends Text_Scrollable
{
    protected Text_Scrollable_CNG_Options(final String sText, final int iPosX, final int iPosY, final int iWidth, final Color textColor) {
        super(sText, iPosX, iPosY, iWidth, textColor);
    }
    
    protected Text_Scrollable_CNG_Options(final String sText, final int iPosX, final int iPosY, final int iWidth, final Color textColor, final float nTextScale) {
        super(sText, iPosX, iPosY, iWidth, textColor, nTextScale);
    }
    
    protected Text_Scrollable_CNG_Options(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final Color textColor, final float nTextScale) {
        super(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale);
    }
    
    @Override
    protected void draw_Element(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (isActive) {
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.45f));
        }
        else {
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.25f));
        }
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(new Color(0.20392157f, 0.23921569f, 0.26666668f, 0.1f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() * 2 + iTranslateY, this.getWidth(), 1);
        oSB.setColor(new Color(0.20392157f, 0.23921569f, 0.26666668f, 0.45f));
        ImageManager.getImage(Images.line_32).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.line_32).getHeight() * 2 + iTranslateY, this.getWidth(), 1);
        oSB.setColor(Color.WHITE);
        super.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
}
