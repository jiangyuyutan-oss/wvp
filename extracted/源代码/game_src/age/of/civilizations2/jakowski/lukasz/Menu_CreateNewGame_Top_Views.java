// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_CreateNewGame_Top_Views extends SliderMenu
{
    protected Menu_CreateNewGame_Top_Views() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.updateLanguage();
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, int iTranslateY, final boolean sliderMenuIsActive) {
        iTranslateY -= (int)(CFG.GAME_HEIGHT * (100.0f - Menu_CreateNewGame_Top.fMovePercentage) / 100.0f);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box).getHeight() + iTranslateY, this.getWidth() - ImageManager.getImage(Images.new_game_box).getWidth(), this.getHeight(), false, true);
        ImageManager.getImage(Images.new_game_box).draw2(oSB, this.getPosX() + this.getWidth() - ImageManager.getImage(Images.new_game_box).getWidth() + iTranslateX, this.getPosY() - ImageManager.getImage(Images.new_game_box).getHeight() + iTranslateY, ImageManager.getImage(Images.new_game_box).getWidth(), this.getHeight(), true, true);
        this.drawBackgroundMode(oSB, sliderMenuIsActive);
        final Rectangle clipBounds = new Rectangle((float)(this.getPosX() + 2 + iTranslateX), (float)(CFG.GAME_HEIGHT - this.getPosY() - iTranslateY), (float)(this.getWidth() - 4), (float)(-this.getHeight()));
        oSB.flush();
        ScissorStack.pushScissors(clipBounds);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
}
