// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import java.util.ArrayList;

class Menu_Download_Pallets_List extends SliderMenu
{
    protected Menu_Download_Pallets_List() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT * 3 / 4 + CFG.BUTTON_HEIGHT, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - (CFG.BUTTON_HEIGHT * 3 / 4 + CFG.BUTTON_HEIGHT * 2), menuElements);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
    }
    
    @Override
    protected final void actionElement(final int iID) {
    }
}
