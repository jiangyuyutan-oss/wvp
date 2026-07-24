// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Stats_Image extends Button_Stats
{
    private int iImageID;
    
    protected Button_Stats_Image(final int iImageID, final String sText, final float FONT_SCALE, final int iPosX, final int iPosY, final int iMinWidth, final int iHeight, final boolean isClickable, final boolean isVisible) {
        super(sText, FONT_SCALE, iPosX, iPosY, iMinWidth, iHeight, isClickable, isVisible);
        this.iImageID = 0;
        this.iImageID = iImageID;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - ImageManager.getImage(this.iImageID).getHeight() - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale() / 2.0f) + iTranslateY, (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale()));
        CFG.fontMain.getData().setScale(this.FONT_SCALE);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + CFG.PADDING + (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        this.setWidth(this.iMinWidth);
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)(CFG.glyphLayout.width * this.FONT_SCALE);
            this.iTextHeight = (int)(CFG.glyphLayout.height * this.FONT_SCALE);
            if (super.getWidth() < this.iTextWidth + CFG.PADDING * 2 + (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale())) {
                this.setWidth(this.iTextWidth + CFG.PADDING * 2 + (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale()));
            }
        }
        catch (NullPointerException ex) {}
        catch (IllegalArgumentException ex2) {}
    }
    
    private final float getImageScale() {
        return 1.0f;
    }
}
