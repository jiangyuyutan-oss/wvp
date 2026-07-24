// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Slider_FlagAction_Goods extends Slider_FlagAction
{
    protected Slider_FlagAction_Goods(final String sText, final int iPosX, final int iPosY, final int iWidth, final int iHeight, final int iMin, final int iMax, final int iCurrent) {
        super(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY) {
        super.draw(oSB, iTranslateX, iTranslateY);
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        super.setCurrent(nCurrent);
        final int tempSpend = (int)CFG.game_NextTurnUpdate.getGoodsSpendings(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).iBudget);
        this.drawSpendings = (tempSpend != 0);
        this.sSpendings = CFG.getNumberWithSpaces("" + tempSpend);
        CFG.glyphLayout.setText(CFG.fontMain, this.sSpendings);
        this.iSpendingsWidth = (int)(CFG.glyphLayout.width * 0.7f);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive, final boolean scrollableY) {
        if (this.getCurrent() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) * 100.0f) {
            oSB.setColor(new Color(CFG.COLOR_TEXT_MODIFIER_NEGATIVE.r, CFG.COLOR_TEXT_MODIFIER_NEGATIVE.g, CFG.COLOR_TEXT_MODIFIER_NEGATIVE.b, 0.275f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())), this.getSliderHeight());
            ImageManager.getImage(Images.slider_gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.slider_gradient).getHeight() + iTranslateY, (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())), this.getSliderHeight());
            oSB.setColor(Color.WHITE);
        }
        super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
        oSB.setColor(new Color(CFG.COLOR_NEW_GAME_EDGE_LINE.r, CFG.COLOR_NEW_GAME_EDGE_LINE.g, CFG.COLOR_NEW_GAME_EDGE_LINE.b, 0.9f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.375f));
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() - 1 + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        ImageManager.getImage(Images.pix255_255_255).draw2(oSB, this.getPosX() + 1 + (int)(this.getWidth() * CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).getMin_Goods(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) + iTranslateX, this.getPosY() + 1 + this.getHeight() - CFG.PADDING - this.getSliderHeight() - ImageManager.getImage(Images.pix255_255_255).getHeight() + iTranslateY, 1, this.getSliderHeight() - 1);
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected int getSliderHeight() {
        return (int)(CFG.PADDING * 2.5f);
    }
}
