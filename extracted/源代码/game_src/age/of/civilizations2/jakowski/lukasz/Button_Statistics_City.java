// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Statistics_City extends Button_Statistics
{
    protected int iImageID;
    protected int iProvinceID;
    
    protected Button_Statistics_City(final int nImageID, final int nProvinceID, final String sText, final int iTextPosX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
        this.iImageID = nImageID;
        this.iProvinceID = nProvinceID;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() + this.getWidth() - this.getTextPos() - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()) - (int)(this.getTextWidth() * 0.7f) - CFG.PADDING + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(this.iImageID).getHeight() + iTranslateY, (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale()));
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getWidth() - this.getTextPos() - (int)(this.getTextWidth() * 0.7f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex) {}
    }
    
    private final float getImageScale() {
        return (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(this.iImageID).getHeight() < 1.0f) ? (CFG.TEXT_HEIGHT / (float)ImageManager.getImage(this.iImageID).getHeight()) : 1.0f;
    }
    
    @Override
    protected int getCurrent() {
        return this.iProvinceID;
    }
}
