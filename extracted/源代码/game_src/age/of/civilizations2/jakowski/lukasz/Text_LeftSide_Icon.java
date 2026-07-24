// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Text_LeftSide_Icon extends Text_LeftSide
{
    private int iImageID;
    
    protected Text_LeftSide_Icon(final String sText, final int iPosX, final int iPosY, final int iImageID) {
        super(sText, iPosX, iPosY);
        this.iImageID = iImageID;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() - CFG.PADDING - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(ImageManager.getImage(this.iImageID).getHeight())) + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(ImageManager.getImage(this.iImageID).getHeight()))) / 2 - ImageManager.getImage(this.iImageID).getHeight() + iTranslateY, (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(ImageManager.getImage(this.iImageID).getHeight())), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(ImageManager.getImage(this.iImageID).getHeight())));
        super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
    }
    
    private final float getImageScale(final int nImageHeight) {
        return (this.getHeight() / (float)nImageHeight < 1.0f) ? (this.getHeight() / (float)nImageHeight) : 1.0f;
    }
}
