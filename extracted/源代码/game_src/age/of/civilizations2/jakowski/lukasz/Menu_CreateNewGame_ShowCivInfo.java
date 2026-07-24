// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_CreateNewGame_ShowCivInfo extends SliderMenu
{
    protected Menu_CreateNewGame_ShowCivInfo() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_ShowMenu(0, 0, CFG.BUTTON_WIDTH * 3 / 5, CFG.BUTTON_WIDTH * 3 / 5, true));
        this.initMenu(null, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 / 5, ImageManager.getImage(Images.new_game_top).getHeight() + CFG.PADDING * 4 + (int)(CFG.TEXT_HEIGHT * 0.6f), CFG.BUTTON_WIDTH * 3 / 5, CFG.BUTTON_WIDTH * 3 / 5 + 1, menuElements, false, false);
        this.updateLanguage();
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        if (Menu_Civilization_Info.lTime + 250L >= System.currentTimeMillis()) {
            iTranslateX += this.getWidth() - (int)(this.getWidth() * ((System.currentTimeMillis() - Menu_Civilization_Info.lTime) / 250.0f));
            CFG.setRender_3(true);
        }
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }
    
    @Override
    protected void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                CFG.menuManager.setVisible_CreateNewGame_CivInfo(true);
                break;
            }
        }
    }
    
    @Override
    protected void setVisible(final boolean visible) {
        if (visible && !this.getVisible()) {
            Menu_Civilization_Info.lTime = System.currentTimeMillis();
        }
        super.setVisible(visible);
    }
}
