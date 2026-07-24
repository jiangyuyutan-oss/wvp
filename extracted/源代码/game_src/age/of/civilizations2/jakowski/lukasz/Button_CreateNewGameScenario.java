// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button_CreateNewGameScenario extends Button
{
    protected static final float FONT_SCALE = 0.8f;
    
    protected Button_CreateNewGameScenario(final String sText, final int iTextPositionX, final int iPosX, final int iPosY, final int nWidth) {
        super.init(sText, iTextPositionX, iPosX, iPosY, nWidth, ImageManager.getImage(Images.new_game_top).getHeight() - CFG.PADDING * 2, true, true, false, false, null);
    }
    
    @Override
    protected void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (isActive || this.getIsHovered()) {
            oSB.setColor(new Color(0.925f, 0.925f, 1.0f, 0.975f));
            final int iBGImageID = Images.new_game_top_edge;
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight() - ImageManager.getImage(iBGImageID).getHeight(), false, false);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight() - ImageManager.getImage(iBGImageID).getHeight(), true, false);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(iBGImageID).getHeight() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, ImageManager.getImage(iBGImageID).getHeight(), false, true);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(iBGImageID).getHeight() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, ImageManager.getImage(iBGImageID).getHeight(), true, true);
        }
        else {
            final int iBGImageID = Images.new_game_top_edge;
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight() - ImageManager.getImage(iBGImageID).getHeight(), false, false);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, this.getHeight() - ImageManager.getImage(iBGImageID).getHeight(), true, false);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(iBGImageID).getHeight() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, ImageManager.getImage(iBGImageID).getHeight(), false, true);
            ImageManager.getImage(iBGImageID).draw2(oSB, this.getPosX() + this.getWidth() / 2 + iTranslateX, this.getPosY() + this.getHeight() - ImageManager.getImage(iBGImageID).getHeight() - ImageManager.getImage(iBGImageID).getHeight() + iTranslateY, this.getWidth() / 2, ImageManager.getImage(iBGImageID).getHeight(), true, true);
        }
        oSB.setColor(Color.WHITE);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE : (this.getClickable() ? (this.getIsHovered() ? CFG.COLOR_BUTTON_GAME_TEXT_HOVERED : CFG.COLOR_TEXT_CNG_TOP_SCENARIO_INFO) : new Color(0.78f, 0.78f, 0.78f, 0.7f));
    }
    
    @Override
    protected void drawText(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        CFG.fontMain.getData().setScale(0.8f);
        if (isActive) {
            CFG.drawText(oSB, this.getTextToDraw(), this.getPosX() + (int)(this.getWidth() / 2.0f - this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.8f) / 2 + iTranslateY, this.getColor(isActive));
        }
        else {
            CFG.drawTextWithShadow(oSB, this.getTextToDraw(), this.getPosX() + (int)(this.getWidth() / 2.0f - this.getTextWidth() * 0.8f / 2.0f) + iTranslateX, this.getPosY() + this.getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.8f) / 2 + iTranslateY, this.getColor(isActive));
        }
        CFG.fontMain.getData().setScale(1.0f);
    }
}
