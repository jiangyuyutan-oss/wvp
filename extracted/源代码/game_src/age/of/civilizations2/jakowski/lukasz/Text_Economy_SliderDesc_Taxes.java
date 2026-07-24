// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;

public class Text_Economy_SliderDesc_Taxes extends Text
{
    protected static final float TEXT_SCALE = 0.7f;
    protected static final float TEXT2_SCALE = 0.85f;
    private int iImageID;
    private String sText2;
    private int iText2Width;
    private Color tColor;
    
    protected Text_Economy_SliderDesc_Taxes(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(sText, CFG.PADDING, iPosX, iPosY, iWidth, iHeight);
        this.iText2Width = 0;
        this.sText2 = " " + CFG.langManager.get("PerTurn");
        CFG.glyphLayout.setText(CFG.fontMain, this.sText2);
        this.iText2Width = (int)(CFG.glyphLayout.width * 0.7f);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        oSB.setColor(Slider_FlagAction.bgColor);
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() - CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, this.getWidth() + CFG.PADDING * 2, this.getHeight());
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(this.iImageID).draw(oSB, this.getPosX() + this.getWidth() - CFG.PADDING * 3 - (int)(this.getTextWidth() * 0.7f) - this.iText2Width - (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)) + iTranslateX, this.getPosY() - ImageManager.getImage(this.iImageID).getHeight() + (this.getHeight() - (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID))) / 2 + iTranslateY, (int)(ImageManager.getImage(this.iImageID).getWidth() * this.getImageScale(0.85f, this.iImageID)), (int)(ImageManager.getImage(this.iImageID).getHeight() * this.getImageScale(0.85f, this.iImageID)));
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getText(), this.getPosX() + this.getWidth() - CFG.PADDING * 2 - (int)(this.getTextWidth() * 0.7f) - this.iText2Width + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.7f) / 2.0f) + iTranslateY, this.tColor);
        CFG.drawTextWithShadow(oSB, this.sText2, this.getPosX() + this.getWidth() - CFG.PADDING * 2 - this.iText2Width + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.7f) / 2.0f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS);
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    private final float getImageScale(final float fScale, final int nImageID) {
        return this.iTextHeight * fScale / ImageManager.getImage(nImageID).getHeight();
    }
    
    @Override
    public void setText(final String sText) {
        super.setText(sText.substring(0, (sText.length() > 7) ? 7 : sText.length()));
    }
    
    @Override
    protected void setMax(final int iMax) {
        this.iImageID = ((iMax == 0) ? Images.happiness : ((iMax == 1) ? Images.happiness1 : Images.happiness2));
        this.tColor = ((iMax == 0) ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
    }
}
