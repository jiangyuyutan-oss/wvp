// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Move_Units
{
    private int iFromProvinceID;
    private int iToProvinceID;
    private int iNumOfUnits;
    private int iNumOfUnitsWidth;
    private MoveUnits_Line moveUnitsLine;
    
    protected Move_Units(final int iFromProvinceID, final int iToProvinceID, final int iNumOfUnits, final boolean buildLane) {
        this.moveUnitsLine = null;
        this.iFromProvinceID = iFromProvinceID;
        this.iToProvinceID = iToProvinceID;
        this.iNumOfUnits = iNumOfUnits;
        this.buildMoveUnitsLine();
    }
    
    protected Move_Units(final int iFromProvinceID, final int iToProvinceID, final int iNumOfUnits, final boolean buildLane, final boolean migrateLine) {
        this.moveUnitsLine = null;
        this.iFromProvinceID = iFromProvinceID;
        this.iToProvinceID = iToProvinceID;
        this.iNumOfUnits = iNumOfUnits;
        if (buildLane) {
            this.buildMoveUnitsLine_Migrate();
        }
    }
    
    protected final void draw(final SpriteBatch oSB, final float nScale) {
        this.moveUnitsLine.drawLine(oSB, nScale);
    }
    
    protected final void draw2(final SpriteBatch oSB, final float nScale) {
        this.moveUnitsLine.drawLine2(oSB, nScale);
    }
    
    protected final int getNumOfUnits() {
        return this.iNumOfUnits;
    }
    
    protected final void setNumOfUnits(final int iNumOfUnits) {
        try {
            this.iNumOfUnits = iNumOfUnits;
            if (this.moveUnitsLine != null) {
                this.moveUnitsLine.lMovingTime = System.currentTimeMillis();
                this.moveUnitsLine.fMovingPercentage = 0.1f;
            }
            CFG.glyphLayout.setText(CFG.fontArmy, "" + iNumOfUnits);
            this.iNumOfUnitsWidth = (int)CFG.glyphLayout.width;
        }
        catch (NullPointerException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
    
    protected final int getFromProvinceID() {
        return this.iFromProvinceID;
    }
    
    protected final int getToProvinceID() {
        return this.iToProvinceID;
    }
    
    protected final MoveUnits_Line getMoveUnitsLine() {
        return this.moveUnitsLine;
    }
    
    protected final int getUnitsWidth() {
        return this.iNumOfUnitsWidth;
    }
    
    protected final void buildMoveUnitsLine() {
        try {
            this.moveUnitsLine = new MoveUnits_Line(this.iFromProvinceID, this.iToProvinceID);
            CFG.glyphLayout.setText(CFG.fontArmy, "" + this.iNumOfUnits);
            this.iNumOfUnitsWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
    }
    
    protected final void buildMoveUnitsLine_Migrate() {
        try {
            this.moveUnitsLine = new MoveUnits_Line_Migrate(this.iFromProvinceID, this.iToProvinceID);
            CFG.glyphLayout.setText(CFG.fontArmy, "" + this.iNumOfUnits);
            this.iNumOfUnitsWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
    }
}
