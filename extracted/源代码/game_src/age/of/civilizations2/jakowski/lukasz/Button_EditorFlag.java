// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class Button_EditorFlag extends Button
{
    private int nCivID;
    
    protected Button_EditorFlag(final int nCivID, final int iPosX, final int iPosY, final boolean isClickable) {
        super.init("", this.nCivID = 0, iPosX, iPosY, ImageManager.getImage(Images.top_flag_frame).getWidth(), CFG.BUTTON_HEIGHT, isClickable, true, false, false, null);
        this.setCurrent(nCivID);
    }
    
    @Override
    protected final void drawButtonBG(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean isActive) {
        if (CFG.game.getCiv(this.nCivID).getCivTag().equals("ran")) {
            oSB.setColor(new Color(CFG.game.getCiv(this.nCivID).getR() / 255.0f, CFG.game.getCiv(this.nCivID).getG() / 255.0f, CFG.game.getCiv(this.nCivID).getB() / 255.0f, 1.0f));
            CFG.game.getCiv(this.nCivID).getFlag().draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY - CFG.game.getCiv(this.nCivID).getFlag().getHeight(), ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight());
            oSB.setColor(Color.WHITE);
        }
        else {
            CFG.game.getCiv(this.nCivID).getFlag().draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY - CFG.game.getCiv(this.nCivID).getFlag().getHeight(), ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight());
        }
        if (this.getIsHovered()) {
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.0375f));
            ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.pix255_255_255).getHeight() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight());
            oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.425f));
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight() / 5);
            ImageManager.getImage(Images.gradient).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.gradient).getHeight() + ImageManager.getImage(Images.top_flag_frame).getHeight() - ImageManager.getImage(Images.top_flag_frame).getHeight() / 5 + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.top_flag_frame).getWidth(), ImageManager.getImage(Images.top_flag_frame).getHeight() / 5, false, true);
            oSB.setColor(Color.WHITE);
        }
        if (isActive || this.nCivID == CFG.iCreateScenario_AssignProvinces_Civ) {
            ImageManager.getImage(Images.top_flag_frame_h).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY);
        }
        else {
            ImageManager.getImage(Images.top_flag_frame).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() + CFG.BUTTON_HEIGHT / 2 - ImageManager.getImage(Images.top_flag_frame).getHeight() / 2 + iTranslateY);
        }
    }
    
    @Override
    protected final Color getColor(final boolean isActive) {
        return isActive ? new Color(0.941f, 1.0f, 0.0f, 1.0f) : (this.getClickable() ? new Color(0.376f, 0.388f, 0.376f, 1.0f) : new Color(0.674f, 0.09f, 0.066f, 0.5f));
    }
    
    @Override
    protected void setCurrent(final int nCurrent) {
        this.nCivID = nCurrent;
    }
    
    @Override
    protected int getCurrent() {
        return this.nCivID;
    }
}
