// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_LeftSide_Ideology extends Text_LeftSide
{
    private int iCurrent;
    
    protected Text_LeftSide_Ideology(final String sText, final int iPosX, final int iPosY) {
        super(sText, iPosX, iPosY);
        this.iCurrent = 0;
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (this.iCurrent < 0) {
            ImageManager.getImage(Images.hre_crown_scaled).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + (this.getHeight() - (int)(ImageManager.getImage(Images.hre_crown_scaled).getHeight() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight()) * 6.0f / 5.0f)) / 2 - ImageManager.getImage(Images.hre_crown_scaled).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.hre_crown_scaled).getWidth() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight())), (int)(ImageManager.getImage(Images.hre_crown_scaled).getHeight() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight())));
            CFG.fontMain.getData().setScale(0.7f);
            CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + (int)(ImageManager.getImage(Images.hre_crown_scaled).getWidth() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight())) + CFG.PADDING + iTranslateX, this.getPosY() + (int)(this.getHeight() - this.iTextHeight * 0.7f) / 2 + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
        else {
            CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + (this.getHeight() - (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight()))) / 2 - CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight() + iTranslateY, (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getWidth() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight())), (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight())));
            CFG.fontMain.getData().setScale(0.7f);
            CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getWidth() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight())) + CFG.PADDING + iTranslateX, this.getPosY() + (int)(this.getHeight() - this.iTextHeight * 0.7f) / 2 + iTranslateY, this.getColor(isActive));
            CFG.fontMain.getData().setScale(1.0f);
        }
    }
    
    @Override
    protected int getPosX() {
        if (this.iCurrent < 0) {
            return super.getPosX() - (int)(ImageManager.getImage(Images.hre_crown_scaled).getWidth() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight())) - CFG.PADDING;
        }
        return super.getPosX() - (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getWidth() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight())) - CFG.PADDING;
    }
    
    @Override
    protected int getWidth() {
        if (this.iCurrent < 0) {
            return (int)(this.getTextWidth() * 0.7f) + (int)(ImageManager.getImage(Images.hre_crown_scaled).getWidth() * this.getImageScale(ImageManager.getImage(Images.hre_crown_scaled).getHeight())) + CFG.PADDING;
        }
        return (int)(this.getTextWidth() * 0.7f) + (int)(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getWidth() * this.getImageScale(CFG.ideologiesManager.getIdeology(this.iCurrent).getCrownImageScaled().getHeight())) + CFG.PADDING;
    }
    
    private final float getImageScale(final int nImageHeight) {
        return (this.getHeight() / (float)nImageHeight < 1.0f) ? (this.getHeight() / (float)nImageHeight) : 1.0f;
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_TEXT_OPTIONS_NS_HOVER : ((this.iCurrent < 0) ? HolyRomanEmpire_Manager.oColorHRE : new Color(CFG.ideologiesManager.getIdeology(this.iCurrent).getColor().r, CFG.ideologiesManager.getIdeology(this.iCurrent).getColor().g, CFG.ideologiesManager.getIdeology(this.iCurrent).getColor().b, 1.0f))) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected int getCurrent() {
        return this.iCurrent;
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.iCurrent = nCurrent;
    }
}
