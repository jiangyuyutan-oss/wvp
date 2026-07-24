// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Button_Statistics_Color extends Button_Statistics
{
    protected Color oColor;
    
    protected Button_Statistics_Color(final Color oColor, final String sText, final int iTextPosX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
        this.oColor = oColor;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        oSB.setColor(this.oColor);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 2, (int)(this.iTextHeight * 0.7f));
        oSB.setColor(Color.WHITE);
        super.drawText(oSB, 2 + CFG.PADDING + iTranslateX, iTranslateY, isActive);
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
    }
}
