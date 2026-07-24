// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_Scale extends Text
{
    private float fScale;
    
    protected Text_Scale(final String sText, final int iPosX, final int iPosY, final float nScale) {
        super(sText, iPosX, iPosY);
        this.fScale = 1.0f;
        this.fScale = nScale;
    }
    
    protected Text_Scale(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final float nScale) {
        super(sText, iTextPositionX, iPosX, iPosY, (int)(CFG.TEXT_HEIGHT * nScale));
        this.fScale = 1.0f;
        this.fScale = nScale;
    }
    
    protected Text_Scale(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iHeight, final float nScale) {
        super(sText, iTextPositionX, iPosX, iPosY, iHeight);
        this.fScale = 1.0f;
        this.fScale = nScale;
    }
    
    protected Text_Scale(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final float nScale) {
        super(sText, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
        this.fScale = 1.0f;
        this.fScale = nScale;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        CFG.fontMain.getData().setScale(this.fScale);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + (int)((this.iTextPositionX != 0) ? ((this.getWidth() - this.getTextWidth() * this.fScale) / 2.0f) : 0.0f) + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * this.fScale) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
}
