// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.List;
import java.util.ArrayList;

class Menu_GenerateFlag extends SliderMenu
{
    protected Menu_GenerateFlag() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Button_Transparent(0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, true));
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);
    }
    
    @Override
    protected void draw(final SpriteBatch oSB, final int iTranslateX, final int iTranslateY, final boolean sliderMenuIsActive) {
        CFG.flagManager.saveFlagTexture(oSB);
        CFG.toast.setInView(CFG.langManager.get("Saved"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
        this.onBackPressed();
    }
    
    @Override
    protected void actionElement(final int nMenuElementID) {
    }
    
    @Override
    protected final void onBackPressed() {
        try {
            if (CFG.backToMenu == Menu.eINGAME_CREATE_VASSAL) {
                CFG.createVassal_Data.setCivTag(CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            }
        }
        catch (NullPointerException ex) {}
        CFG.menuManager.setViewIDWithoutAnimation(CFG.backToMenu);
        CFG.menuManager.setBackAnimation(true);
        CFG.map.getMapBG().updateWorldMap_Shaders();
        Game_Render_Province.updateDrawProvinces();
    }
}
