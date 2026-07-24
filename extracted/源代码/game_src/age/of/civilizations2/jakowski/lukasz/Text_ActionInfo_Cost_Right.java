// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Text_ActionInfo_Cost_Right extends Text_ActionInfo
{
    protected Text_ActionInfo_Cost_Right(final String sText, final int iPosX, final int iPosY) {
        super(sText, iPosX, iPosY);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        iTranslateX += (int)(this.getWidth() - this.getWidth() * CFG.fMOVE_MENU_PERCENTAGE / 100.0f);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.9f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight(), false, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), ImageManager.getImage(Images.civ_name_bg).getHeight(), false, true);
        oSB.setColor(new Color(CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.r, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.g, CFG.COLOR_CREATE_NEW_GAME_BOX_PLAYERS.b, 0.75f));
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(Images.civ_name_bg).getHeight() + iTranslateY, this.getWidth(), 1, false, false);
        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(0.8f);
        CFG.drawTextWithShadow(oSB, this.sText, this.getPosX() + CFG.PADDING * 2 + iTranslateX, this.getPosY() + (int)((this.getHeight() - this.iTextHeight * 0.8f) / 2.0f) + iTranslateY, this.getColor(isActive));
        CFG.fontMain.getData().setScale(1.0f);
        ImageManager.getImage(Images.top_gold).draw(oSB, this.getPosX() + CFG.PADDING * 3 + (int)(this.iTextWidth * 0.8f) + iTranslateX, this.getPosY() + (int)(this.getHeight() - ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())) / 2 - ImageManager.getImage(Images.top_gold).getHeight(), (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())), (int)(ImageManager.getImage(Images.top_gold).getHeight() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight())));
    }
    
    private final float getImageScale(final int nImageHeight) {
        return (CFG.TEXT_HEIGHT * 0.8f / nImageHeight < 1.0f) ? (CFG.TEXT_HEIGHT * 0.8f / nImageHeight) : 1.0f;
    }
    
    @Override
    protected int getPosX() {
        return CFG.GAME_WIDTH - this.getWidth();
    }
    
    @Override
    protected int getWidth() {
        return (int)(this.iTextWidth * 0.8f) + CFG.PADDING * 4 + (int)(ImageManager.getImage(Images.top_gold).getWidth() * this.getImageScale(ImageManager.getImage(Images.top_gold).getHeight()));
    }
    
    @Override
    protected int getSFX() {
        return SoundsManager.SOUND_GOLD;
    }
}
