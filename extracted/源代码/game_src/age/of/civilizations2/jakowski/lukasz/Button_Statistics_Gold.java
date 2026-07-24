// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_Statistics_Gold extends Button_Statistics
{
    private String sGold;
    
    protected Button_Statistics_Gold(final String sText, final String sGold, final int iTextPosX, final int iPosX, final int iPosY, final int iWidth, final int iHeight) {
        super(sText, iTextPosX, iPosX, iPosY, iWidth, iHeight);
        this.sGold = sGold;
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.drawTextWithShadow(oSB, this.sGold, this.getPosX() + this.textPosition.getTextPosition() + (int)(this.getTextWidth() * 0.7f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(this.iTextHeight * 0.7f / 2.0f) + iTranslateY, CFG.COLOR_INGAME_GOLD);
        CFG.fontMain.getData().setScale(1.0f);
    }
}
