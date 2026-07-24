// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_InGame_ViewDetails extends SliderMenu
{
    protected Menu_InGame_ViewDetails() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.initMenu(null, 0, ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - (ImageManager.getImage(Images.top_left).getHeight() + CFG.PADDING * 2), menuElements, true, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
}
