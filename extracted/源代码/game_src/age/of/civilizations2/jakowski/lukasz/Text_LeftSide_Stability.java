// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_LeftSide_Stability extends Text_LeftSide
{
    private int iCurrent;
    
    protected Text_LeftSide_Stability(final String sText, final int iPosX, final int iPosY) {
        super(sText, iPosX, iPosY);
        this.iCurrent = 0;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        ImageManager.getImage(Images.diplo_popstability).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.diplo_popstability).getHeight() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight()))) / 2 - ImageManager.getImage(Images.diplo_popstability).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.diplo_popstability).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight())), (int)(ImageManager.getImage(Images.diplo_popstability).getHeight() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight())));
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + (int)(ImageManager.getImage(Images.diplo_popstability).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight())) + CFG.PADDING + iTranslateX, this.getPosY() + (int)(this.getHeight() - this.iTextHeight * 0.7f) / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected int getPosX() {
        return super.getPosX() - (int)(ImageManager.getImage(Images.diplo_popstability).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight())) - CFG.PADDING;
    }
    
    @Override
    protected int getWidth() {
        return (int)(this.getTextWidth() * 0.7f) + (int)(ImageManager.getImage(Images.diplo_popstability).getWidth() * this.getImageScale(ImageManager.getImage(Images.diplo_popstability).getHeight())) + CFG.PADDING;
    }
    
    private final float getImageScale(final int nImageHeight) {
        return (this.getHeight() / (float)nImageHeight < 1.0f) ? (this.getHeight() / (float)nImageHeight) : 1.0f;
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.getColorStep(CFG.COLOR_TEXT_PROVINCE_STABILITY_MIN, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX, this.getCurrent(), 100, 1.0f) : (this.getClickable() ? (this.getIsHovered() ? CFG.getColorStep(CFG.COLOR_TEXT_PROVINCE_STABILITY_MIN, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX, this.getCurrent(), 100, 1.0f) : CFG.getColorStep(CFG.COLOR_TEXT_PROVINCE_STABILITY_MIN, CFG.COLOR_TEXT_PROVINCE_STABILITY_MAX, this.getCurrent(), 100, 1.0f)) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected int getCurrent() {
        return this.iCurrent;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.iCurrent = nCurrent;
        this.setText("" + this.iCurrent + "%");
    }
}
