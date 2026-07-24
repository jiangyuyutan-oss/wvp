// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_Chatbox extends SliderMenu
{
    protected Menu_Chatbox() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        for (int i = 0; i < 10; ++i) {
            menuElements.add(new Text("Hej" + i, CFG.PADDING, CFG.PADDING + CFG.TEXT_HEIGHT * i + CFG.PADDING * i));
        }
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT * 2, menuElements);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        oSB.setColor(new Color(0.0f, 0.0f, 0.0f, 0.55f));
        ImageManager.getImage(Images.pix255_255_255).draw(oSB, this.getPosX() + iTranslateX, this.getPosY() - 1 + iTranslateY, this.getWidth(), this.getHeight());
        oSB.setColor(Color.WHITE);
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
}
