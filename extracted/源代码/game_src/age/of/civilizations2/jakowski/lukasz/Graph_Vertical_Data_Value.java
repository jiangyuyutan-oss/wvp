// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

class Graph_Vertical_Data_Value
{
    private int iValue;
    protected int iHeight;
    protected static final float ALPHA = 0.35f;
    protected static final float ALPHA_GRADIENT = 0.7f;
    protected static final float ALPHA_GRADIENT2 = 0.2f;
    protected static final Color COLOR_VALUE_BORDER;
    protected int iColorDataID;
    
    protected Graph_Vertical_Data_Value(final int iValue, final int iColorDataID) {
        this.iColorDataID = 0;
        this.iValue = iValue;
        this.iColorDataID = iColorDataID;
    }
    
    protected void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final Color nColor) {
        oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - nHeight - this.iHeight, nWidth, this.iHeight);
        oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.7f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - nHeight - this.iHeight - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.iHeight, false, true);
    }
    
    protected void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nAnimationHeight, final Color nColor) {
        oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - nHeight - nAnimationHeight, nWidth, nAnimationHeight);
        oSB.setColor(new Color(nColor.r, nColor.g, nColor.b, 0.7f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - nHeight - nAnimationHeight - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nAnimationHeight, false, true);
    }
    
    protected final int getValue() {
        return this.iValue;
    }
    
    protected final int getHeight() {
        return this.iHeight;
    }
    
    protected final void setHeight(final int iHeight) {
        this.iHeight = iHeight;
        if (this.iHeight < 1) {
            this.iHeight = 1;
        }
    }
    
    protected final int getDataTypeID() {
        return this.iColorDataID;
    }
    
    static {
        COLOR_VALUE_BORDER = new Color(0.9f, 0.9f, 0.9f, 0.1f);
    }
}
