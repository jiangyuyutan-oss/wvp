// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MoveUnits_Line_MigrateHighlighted extends MoveUnits_Line_Migrate
{
    protected MoveUnits_Line_MigrateHighlighted(final int fromProvinceID, final int toProvinceID) {
        super(fromProvinceID, toProvinceID);
    }
    
    @Override
    protected void updateColor(final SpriteBatch oSB) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, ((CFG.game.getProvince(this.getFromProvinceID()).getSeaProvince() ? 45 : 75) + (CFG.game.getProvinceAnimation_Active_Data().getBackAnimation() ? (30 - CFG.game.getProvinceAnimation_Active_Data().getStepID()) : CFG.game.getProvinceAnimation_Active_Data().getStepID())) / 255.0f));
    }
}
