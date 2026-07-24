// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.List;
import com.badlogic.gdx.graphics.Color;
import java.util.ArrayList;

class Menu_InGame_ActionInfo_RecruitOccupied extends SliderMenu
{
    protected Menu_InGame_ActionInfo_RecruitOccupied() {
        final List<MenuElement> menuElements = new ArrayList<MenuElement>();
        menuElements.add(new Text_ActionInfo(null, 0, CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight() - CFG.PADDING - (CFG.TEXT_HEIGHT + CFG.PADDING * 2) - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) {
            @Override
            protected Color getColor(final boolean isActive) {
                return isActive ? CFG.COLOR_INGAME_MOVEMENT_ZERO_ACTIVE : (this.getIsHovered() ? CFG.COLOR_INGAME_MOVEMENT_ZERO_HOVER : CFG.COLOR_INGAME_MOVEMENT_ZERO);
            }
        });
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, false, false);
        this.updateLanguage();
    }
    
    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("YouCantRecruitArmyInOccupiedProvince") + ".");
    }
    
    @Override
    protected final void actionElement(final int iID) {
        switch (iID) {
            case 0: {
                this.setVisible(false);
                break;
            }
        }
    }
    
    @Override
    protected void onHovered() {
        CFG.menuManager.setOrderOfMenu_InGame_Recruit();
    }
}
