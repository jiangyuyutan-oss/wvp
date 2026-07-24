// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import com.badlogic.gdx.graphics.Color;
import java.util.List;

class Menu_GameEditor_Regions extends SliderMenu
{
    protected static List<Color> lColors;
    
    protected Menu_GameEditor_Regions() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.initMenu(null, 0, 0, CFG.PADDING, CFG.PADDING, menuElements);
        for (int i = 0; i < CFG.game.getRegions().size(); ++i) {
            Menu_GameEditor_Regions.lColors.add(CFG.getRandomColor());
        }
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            default: {}
        }
    }
    
    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eMAP_EDITOR_EDIT);
        CFG.menuManager.setBackAnimation(true);
        Editor_Regions.lUndo.clear();
        CFG.brushTool = false;
        CFG.editorManager.resetInUseEditors();
        Game_Render_Province.updateDrawProvinces();
        for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            CFG.game.getProvince(i).getArmy_Obj(0).updateArmyWidth_Just(i);
        }
    }
    
    static {
        Menu_GameEditor_Regions.lColors = new ArrayList<Color>();
    }
}
