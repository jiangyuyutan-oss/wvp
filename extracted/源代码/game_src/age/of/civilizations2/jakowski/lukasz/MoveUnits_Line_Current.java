// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MoveUnits_Line_Current extends MoveUnits_Line
{
    protected MoveUnits_Line_Current(final int fromProvinceID, final int toProvinceID) {
        super(fromProvinceID, toProvinceID);
        MoveUnits_Line_Current.MOVE_WIDTH = this.getImageID().getWidth();
    }
    
    @Override
    protected void updateColor(final SpriteBatch oSB) {
        try {
            oSB.setColor(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(CFG.activeCivilizationArmyID)).getR() / 255.0f, CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(CFG.activeCivilizationArmyID)).getG() / 255.0f, CFG.game.getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(CFG.activeCivilizationArmyID)).getB() / 255.0f, 1.0f);
        }
        catch (IndexOutOfBoundsException ex) {
            oSB.setColor(Color.WHITE);
        }
    }
}
