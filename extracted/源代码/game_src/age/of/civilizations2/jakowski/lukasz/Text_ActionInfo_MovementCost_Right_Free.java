// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;

class Text_ActionInfo_MovementCost_Right_Free extends Text_ActionInfo_MovementCost_Right
{
    protected Text_ActionInfo_MovementCost_Right_Free(final String sText, final int iPosX, final int iPosY) {
        super(sText, iPosX, iPosY);
    }
    
    @Override
    protected Color getColor(final boolean isActive) {
        return isActive ? CFG.COLOR_TEXT_FREE_MOVE_ACTIVE : (this.getIsHovered() ? CFG.COLOR_TEXT_FREE_MOVE_HOVER : CFG.COLOR_TEXT_FREE_MOVE);
    }
}
