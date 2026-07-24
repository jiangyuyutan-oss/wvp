// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class GraphLine_Simple extends GraphLine
{
    private int iHeight;
    
    protected GraphLine_Simple(final int fromPosX, final int fromPosY, final int toPosX, final int toPosY) {
        super(fromPosX, fromPosY, toPosX, toPosY);
        this.setWidth(toPosX - fromPosX);
        this.iHeight = toPosY - fromPosY;
    }
    
    @Override
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int i) {
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX - i, nPosY + this.getPosY(), this.getWidth());
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, nPosX - i + this.getWidth(), nPosY + this.getPosY(), 1, this.iHeight);
    }
}
