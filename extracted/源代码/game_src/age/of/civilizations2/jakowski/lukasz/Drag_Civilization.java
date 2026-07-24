// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Drag_Civilization
{
    private int iCivID;
    private int iPosX;
    private int iPosY;
    private boolean visible;
    
    Drag_Civilization() {
        this.iCivID = 0;
        this.visible = false;
    }
    
    protected final void draw(final SpriteBatch oSB, final int iTranslateX) {
        if (this.visible) {
            final int tFlagW = (int)(CFG.game.getCiv(this.iCivID).getCivNameHeight() * 100.0f / CFG.CIV_FLAG_HEIGHT * CFG.CIV_FLAG_WIDTH / 100.0f);
            final int tFlagH = (int)(CFG.CIV_FLAG_HEIGHT * CFG.game.getCiv(this.iCivID).getCivNameHeight() * 100.0f / CFG.CIV_FLAG_HEIGHT / 100.0f);
            oSB.setColor(new Color(0.015686275f, 0.015686275f, 0.015686275f, 1.0f));
            CFG.game.drawCivNameBG(oSB, this.iPosX - CFG.game.getCiv(this.iCivID).getCivNameWidth() / 2 - CFG.CIV_COLOR_WIDTH - tFlagW / 2 - CFG.CIV_NAME_BG_EXTRA_WIDTH + iTranslateX, this.iPosY - CFG.game.getCiv(this.iCivID).getCivNameHeight() / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT, CFG.game.getCiv(this.iCivID).getCivNameWidth() + CFG.CIV_NAME_BG_EXTRA_WIDTH * 2 + tFlagW + CFG.CIV_COLOR_WIDTH, CFG.game.getCiv(this.iCivID).getCivNameHeight() + CFG.CIV_NAME_BG_EXTRA_HEIGHT * 2);
            CFG.drawText(oSB, CFG.game.getCiv(this.iCivID).getCivName(), this.iPosX - CFG.game.getCiv(this.iCivID).getCivNameWidth() / 2 + tFlagW / 2 + iTranslateX, this.iPosY - CFG.game.getCiv(this.iCivID).getCivNameHeight() / 2, new Color(0.9843137f, 0.9843137f, 0.9843137f, 1.0f));
            oSB.setColor(new Color(1.0f, 1.0f, 1.0f, 1.0f));
            CFG.game.getCiv(this.iCivID).getFlag().draw(oSB, this.iPosX - CFG.game.getCiv(this.iCivID).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH + iTranslateX, this.iPosY - CFG.game.getCiv(this.iCivID).getCivNameHeight() / 2 - CFG.game.getCiv(this.iCivID).getFlag().getHeight(), tFlagW, tFlagH);
            ImageManager.getImage(Images.flag_rect).draw(oSB, this.iPosX - CFG.game.getCiv(this.iCivID).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH + iTranslateX, this.iPosY - CFG.game.getCiv(this.iCivID).getCivNameHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagW, tFlagH);
        }
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final void setCivID(final int iCivID) {
        this.iCivID = iCivID;
    }
    
    protected final int getPosX() {
        return this.iPosX;
    }
    
    protected final void setPosX(final int iPosX) {
        this.iPosX = iPosX;
        CFG.setRender_3(true);
    }
    
    protected final int getPosY() {
        return this.iPosY;
    }
    
    protected final void setPosY(final int iPosY) {
        this.iPosY = iPosY;
    }
    
    protected final boolean getVisible() {
        return this.visible;
    }
    
    protected final void setVisible(final boolean visible) {
        this.visible = visible;
    }
}
