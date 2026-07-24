// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MenuElement_Hover_v2_Element_Type_Image implements MenuElement_Hover_v2_Element_Type
{
    private int iImageID;
    private int offsetLeft;
    private int offsetRight;
    
    protected MenuElement_Hover_v2_Element_Type_Image(final int iImageID) {
        this.iImageID = iImageID;
        this.offsetLeft = 0;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Image(final int iImageID, final int offsetLeft) {
        this.iImageID = iImageID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = CFG.PADDING;
    }
    
    protected MenuElement_Hover_v2_Element_Type_Image(final int iImageID, final int offsetLeft, final int offsetRight) {
        this.iImageID = iImageID;
        this.offsetLeft = offsetLeft;
        this.offsetRight = offsetRight;
    }
    
    @Override
    public void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float nAlpha) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, nAlpha));
        ImageManager.getImage(this.iImageID).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING - ImageManager.getImage(this.iImageID).getHeight() + CFG.TEXT_HEIGHT / 2 - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale() / 2.0f), (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale()));
    }
    
    @Override
    public int getWidth() {
        return this.offsetLeft + this.offsetRight + (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale());
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT * 0.75f / ImageManager.getImage(this.iImageID).getHeight();
    }
}
