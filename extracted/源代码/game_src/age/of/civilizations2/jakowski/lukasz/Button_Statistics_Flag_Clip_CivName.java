// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Statistics_Flag_Clip_CivName extends Button_Statistics_Flag
{
    private String sCivName;
    
    protected Button_Statistics_Flag_Clip_CivName(final int iCivID, final String sText, final String sName, final int iTextPosX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(iCivID, sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
        this.sCivName = sName;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)this.getWidth(), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        try {
            if (this.iCivID >= 0) {
                oSB.setColor(new Color(CFG.game.getCiv(this.iCivID).getR() / 255.0f, CFG.game.getCiv(this.iCivID).getG() / 255.0f, CFG.game.getCiv(this.iCivID).getB() / 255.0f, 0.85f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 + iTranslateY, 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
                oSB.setColor(Color.WHITE);
                CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
                ImageManager.getImage(Images.flag_rect).draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
            }
            else {
                oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85f));
                ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 + iTranslateY, 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
                oSB.setColor(Color.WHITE);
                ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
                ImageManager.getImage(Images.flag_rect).draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
            }
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(new Color(CFG.RANDOM_CIVILIZATION_COLOR.r, CFG.RANDOM_CIVILIZATION_COLOR.g, CFG.RANDOM_CIVILIZATION_COLOR.b, 0.85f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 + iTranslateY, 2, (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
            ImageManager.getImage(Images.flag_rect).draw(oSB, 2 + this.getPosX() + this.getTextPos() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()) / 2 - ImageManager.getImage(Images.flag_rect).getHeight() + iTranslateY, (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()), (int)(ImageManager.getImage(Images.flag_rect).getHeight() * this.getImageScale()));
        }
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.textPosition.getTextPosition() + 2 + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(0.6f);
        CFG.drawTextWithShadow(oSB, this.sCivName, this.getPosX() + this.textPosition.getTextPosition() + (int)(this.getTextWidth() * 0.7f) + CFG.PADDING + 2 + CFG.PADDING + (int)(ImageManager.getImage(Images.flag_rect).getWidth() * this.getImageScale()) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.6f / 2.0f) + iTranslateY, CFG.COLOR_TEXT_OPTIONS_NS_ACTIVE);
        CFG.fontMain.getData().setScale(1.0f);
        try {
            oSB.flush();
            ScissorStack.popScissors();
        }
        catch (IllegalStateException ex2) {}
    }
    
    private final float getImageScale() {
        return CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT;
    }
}
