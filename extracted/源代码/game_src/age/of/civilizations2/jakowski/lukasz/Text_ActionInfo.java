// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_ActionInfo extends Text
{
    protected static final float ALPHA = 0.9f;
    protected static final float ALPHA_LINE = 0.75f;
    protected static final float FONT_SCALE = 0.8f;
    
    protected Text_ActionInfo(final String sText, final int iPosX, final int iPosY) {
        super(sText, CFG.PADDING, iPosX, iPosY, CFG.TEXT_HEIGHT + CFG.PADDING * 2);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        iTranslateX -= (int)(this.getWidth() - this.getWidth() * CFG.fMOVE_MENU_PERCENTAGE / 100.0f);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.9f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, (int)(this.getWidth() * 0.8f) + CFG.PADDING * 3, this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight(), true, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, (int)(this.getWidth() * 0.8f) + CFG.PADDING * 3, ImageManager.getImage(Images.civ_name_bg).getHeight(), true, true);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.75f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, (int)(this.getWidth() * 0.8f) + CFG.PADDING * 3, 1, true, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, (int)(this.getWidth() * 0.8f) + CFG.PADDING * 3, 1, true, false);
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + this.textPosition.getTextPosition() + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.8f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (this.getClickable() ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL2 : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
}
