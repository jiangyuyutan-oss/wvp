// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Graph_Vertical_Data_Value_PopulationByProvinces extends Graph_Vertical_Data_Value
{
    protected Graph_Vertical_Data_Value_PopulationByProvinces(final int iValue, final int iColorDataID) {
        super(iValue, iColorDataID);
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final Color nColor) {
        oSB.setColor(this.getColor(0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - nHeight - this.iHeight, nWidth, this.iHeight);
        oSB.setColor(this.getColor(0.7f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - nHeight - this.iHeight - ImageManager.getImage(Images.gradient).getHeight(), nWidth, this.iHeight, false, true);
        oSB.setColor(this.getColor(0.2f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - nHeight - this.iHeight - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 3, this.iHeight, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 3, nPosY - nHeight - this.iHeight - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 3, this.iHeight, true, false);
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int nAnimationHeight, final Color nColor) {
        oSB.setColor(this.getColor(0.35f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX, nPosY - nHeight - nAnimationHeight, nWidth, nAnimationHeight);
        oSB.setColor(this.getColor(0.7f));
        ImageManager.getImage(Images.gradient).draw(oSB, nPosX, nPosY - nHeight - nAnimationHeight - ImageManager.getImage(Images.gradient).getHeight(), nWidth, nAnimationHeight, false, true);
        oSB.setColor(this.getColor(0.2f));
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX, nPosY - nHeight - nAnimationHeight - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 3, nAnimationHeight, false, false);
        ImageManager.getImage(Images.slider_gradient).draw(oSB, nPosX + nWidth - nWidth / 3, nPosY - nHeight - nAnimationHeight - ImageManager.getImage(Images.slider_gradient).getHeight(), nWidth / 3, nAnimationHeight, true, false);
    }
    
    protected final Color getColor(final float fAlpha) {
        try {
            return new Color(CFG.game.getCiv(CFG.game.getProvince(this.iColorDataID).getCivID()).getR() / 255.0f, CFG.game.getCiv(CFG.game.getProvince(this.iColorDataID).getCivID()).getG() / 255.0f, CFG.game.getCiv(CFG.game.getProvince(this.iColorDataID).getCivID()).getB() / 255.0f, fAlpha);
        }
        catch (IndexOutOfBoundsException ex) {
            return new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, fAlpha);
        }
    }
}
