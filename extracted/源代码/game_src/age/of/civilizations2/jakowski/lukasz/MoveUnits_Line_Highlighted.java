// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MoveUnits_Line_Highlighted extends MoveUnits_Line
{
    protected static int MOVE_SRC_X2;
    protected static int MOVE_WIDTH2;
    
    protected MoveUnits_Line_Highlighted(final int fromProvinceID, final int toProvinceID) {
        super(fromProvinceID, toProvinceID);
        MoveUnits_Line_Highlighted.MOVE_WIDTH2 = this.getImageID().getWidth();
    }
    
    @Override
    protected void updateColor(final SpriteBatch oSB) {
        oSB.setColor(new Color(1.0f, 1.0f, 1.0f, ((CFG.game.getProvince(this.getFromProvinceID()).getSeaProvince() ? 45 : 75) + (CFG.game.getProvinceAnimation_Active_Data().getBackAnimation() ? (30 - CFG.game.getProvinceAnimation_Active_Data().getStepID()) : CFG.game.getProvinceAnimation_Active_Data().getStepID())) / 255.0f));
    }
    
    @Override
    protected boolean getFlipX() {
        return CFG.linesManager.highlightFlipX;
    }
    
    @Override
    protected int getMoveSrcX() {
        return MoveUnits_Line_Highlighted.MOVE_SRC_X2;
    }
    
    @Override
    protected Image getImageID() {
        return CFG.linesManager.highlightImage;
    }
    
    @Override
    protected void updateMovingLine() {
        this.fMovingPercentage += (System.currentTimeMillis() - this.lMovingTime) / 350.0f * 0.9f;
    }
    
    static {
        MoveUnits_Line_Highlighted.MOVE_SRC_X2 = 0;
        MoveUnits_Line_Highlighted.MOVE_WIDTH2 = 0;
    }
}
