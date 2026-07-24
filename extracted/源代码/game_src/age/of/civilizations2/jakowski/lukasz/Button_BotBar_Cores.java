// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_BotBar_Cores extends Button_BotBar
{
    private int iProvinceID;
    
    protected Button_BotBar_Cores(final String sText, final float FONT_SCALE, final int iPosX, final int iPosY, final int iMinWidth, final boolean isClickable, final boolean isVisible) {
        super(sText, FONT_SCALE, iPosX, iPosY, iMinWidth, isClickable, isVisible);
        this.iProvinceID = 0;
        this.iTextPositionX = CFG.PADDING * 2 + ImageManager.getImage(Images.bot_left).getWidth() / 2;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (CFG.game.getProvince(this.iProvinceID).getCore().getCivsSize() == 0) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getPosX() + this.getTextPos() + this.getTextWidth() + CFG.PADDING + iTranslateX, this.getPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
            ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getTextPos() + this.getTextWidth() + CFG.PADDING + iTranslateX, this.getPosY() - CFG.CIV_FLAG_HEIGHT + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
        }
        else {
            for (int i = 0; i < Math.min(3, CFG.game.getProvince(this.iProvinceID).getCore().getCivsSize()); ++i) {
                CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getCore().getCivID(i)).getFlag().draw(oSB, this.getPosX() + this.getTextPos() + this.getTextWidth() + CFG.PADDING + ((int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) + CFG.PADDING) * i + iTranslateX, this.getPosY() - CFG.game.getCiv(CFG.game.getProvince(this.iProvinceID).getCore().getCivID(i)).getFlag().getHeight() + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
                ImageManager.getImage(Images.flag_rect).draw(oSB, this.getPosX() + this.getTextPos() + this.getTextWidth() + CFG.PADDING + ((int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) + CFG.PADDING) * i + iTranslateX, this.getPosY() - CFG.CIV_FLAG_HEIGHT + this.getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale() / 2.0f) + iTranslateY, (int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * this.getImageScale()));
            }
        }
        CFG.fontMain.getData().setScale(this.FONT_SCALE);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected int getCurrent() {
        return this.iProvinceID;
    }
    
    @Override
    protected void setCurrent(final int iProvinceID) {
        this.iProvinceID = iProvinceID;
    }
    
    @Override
    public void setText(final String sText) {
        this.sText = sText;
        this.setWidth(this.iMinWidth);
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sText);
            this.iTextWidth = (int)(CFG.glyphLayout.width * this.FONT_SCALE);
            this.iTextHeight = (int)(CFG.glyphLayout.height * this.FONT_SCALE);
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    @Override
    protected int getWidth() {
        return this.iTextWidth + CFG.PADDING * 2 + 2 + ((int)(CFG.CIV_FLAG_WIDTH * this.getImageScale()) + CFG.PADDING) * ((CFG.game.getProvince(this.iProvinceID).getCore().getCivsSize() > 1) ? Math.min(3, CFG.game.getProvince(this.iProvinceID).getCore().getCivsSize()) : 1) + CFG.PADDING + ImageManager.getImage(Images.bot_left).getWidth() / 2;
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT;
    }
}
