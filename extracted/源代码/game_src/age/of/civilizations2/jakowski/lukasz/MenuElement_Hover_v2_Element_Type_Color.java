// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class MenuElement_Hover_v2_Element_Type_Color implements MenuElement_Hover_v2_Element_Type
{
    private Color oColor;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Color(final Color oColor) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.oColor = oColor;
        this.offsetLeft = 0;
        this.offsetRight = 0;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Color(final Color oColor, final int offsetLeft) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.oColor = oColor;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Color(final Color oColor, final int offsetLeft, final int offsetRight) {
        this.offsetLeft = 0;
        this.offsetRight = 0;
        this.oColor = oColor;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        oSB.setColor(new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(Images.pix255_255_255).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f), 2, (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    public int getWidth() {
        return this.offsetRight + this.offsetLeft + 2;
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT;
    }
}
