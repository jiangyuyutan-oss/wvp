// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

class MoveUnits_Line
{
    private int fromProvinceID;
    private int toProvinceID;
    protected static int MOVE_SRC_X;
    protected static int MOVE_WIDTH;
    private int iWidth;
    private float fAngle;
    protected int offsetX;
    protected int offsetY;
    protected long lMovingTime;
    protected float fMovingPercentage;
    
    protected MoveUnits_Line() {
        this.offsetX = 0;
        this.offsetY = 0;
        this.lMovingTime = 0L;
        this.fMovingPercentage = 0.0f;
    }
    
    protected MoveUnits_Line(final int fromProvinceID, final int toProvinceID) {
        this.offsetX = 0;
        this.offsetY = 0;
        this.lMovingTime = 0L;
        this.fMovingPercentage = 0.0f;
        this.fromProvinceID = fromProvinceID;
        this.toProvinceID = toProvinceID;
        if (!CFG.game.getProvince(fromProvinceID).getDrawProvince()) {
            CFG.game.updateDrawProvince(fromProvinceID);
        }
        if (!CFG.game.getProvince(toProvinceID).getDrawProvince()) {
            CFG.game.updateDrawProvince(toProvinceID);
        }
        this.iWidth = (int)Math.ceil(Math.sqrt((CFG.game.getProvince(toProvinceID).getCenterX() + CFG.game.getProvince(toProvinceID).getShiftX() + CFG.game.getProvince(toProvinceID).getTranslateProvincePosX() - (CFG.game.getProvince(fromProvinceID).getCenterX() + CFG.game.getProvince(fromProvinceID).getShiftX() + CFG.game.getProvince(fromProvinceID).getTranslateProvincePosX())) * (CFG.game.getProvince(toProvinceID).getCenterX() + CFG.game.getProvince(toProvinceID).getShiftX() + CFG.game.getProvince(toProvinceID).getTranslateProvincePosX() - (CFG.game.getProvince(fromProvinceID).getCenterX() + CFG.game.getProvince(fromProvinceID).getShiftX() + CFG.game.getProvince(fromProvinceID).getTranslateProvincePosX())) + (CFG.game.getProvince(fromProvinceID).getCenterY() + CFG.game.getProvince(fromProvinceID).getShiftY() - (CFG.game.getProvince(toProvinceID).getCenterY() + CFG.game.getProvince(toProvinceID).getShiftY())) * (CFG.game.getProvince(fromProvinceID).getCenterY() + CFG.game.getProvince(fromProvinceID).getShiftY() - (CFG.game.getProvince(toProvinceID).getCenterY() + CFG.game.getProvince(toProvinceID).getShiftY()))));
        this.fAngle = (float)(Math.atan2(CFG.game.getProvince(fromProvinceID).getCenterY() + CFG.game.getProvince(fromProvinceID).getShiftY() - (CFG.game.getProvince(toProvinceID).getCenterY() + CFG.game.getProvince(toProvinceID).getShiftY()), -(CFG.game.getProvince(fromProvinceID).getCenterX() + CFG.game.getProvince(fromProvinceID).getShiftX() + CFG.game.getProvince(fromProvinceID).getTranslateProvincePosX()) + (CFG.game.getProvince(toProvinceID).getCenterX() + CFG.game.getProvince(toProvinceID).getShiftX() + CFG.game.getProvince(toProvinceID).getTranslateProvincePosX())) * 180.0 / 3.141592653589793);
        float tempAngle;
        if (this.fAngle > 90.0f) {
            tempAngle = 90.0f - this.fAngle % 90.0f;
        }
        else if (this.fAngle < -90.0f) {
            tempAngle = -(90.0f + this.fAngle % 90.0f);
        }
        else {
            tempAngle = this.fAngle;
        }
        this.offsetX = -(int)(this.getImageID().getHeight() / 2.0f * (tempAngle / 90.0f));
        this.offsetY = -(int)(this.getImageID().getHeight() / 2.0f * ((90.0f - Math.abs(this.fAngle)) / 90.0f));
        this.lMovingTime = System.currentTimeMillis();
        this.fMovingPercentage = 0.1f;
        MoveUnits_Line.MOVE_WIDTH = CFG.linesManager.moveLandImage.getWidth();
    }
    
    protected void updateColor(final SpriteBatch oSB) {
        oSB.setColor(Color.WHITE);
    }
    
    protected void updateMovingLine() {
        this.fMovingPercentage += (System.currentTimeMillis() - this.lMovingTime) / 600.0f * 0.9f;
    }
    
    protected void drawLine(final SpriteBatch oSB, final float nScale) {
        this.updateColor(oSB);
        this.drawLine2(oSB, nScale);
    }
    
    protected void drawLine2(final SpriteBatch oSB, final float nScale) {
        this.updateMovingLine();
        this.lMovingTime = System.currentTimeMillis();
        if (this.fMovingPercentage >= 1.0f) {
            this.fMovingPercentage = 1.0f;
        }
        else {
            CFG.setRender_3(true);
        }
        this.getImageID().draw(oSB, (int)((CFG.game.getProvince(this.fromProvinceID).getCenterX() + CFG.game.getProvince(this.fromProvinceID).getShiftX() + CFG.game.getProvince(this.fromProvinceID).getTranslateProvincePosX()) * nScale) + this.offsetX, (int)((CFG.game.getProvince(this.fromProvinceID).getCenterY() + CFG.game.getProvince(this.fromProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale) + this.offsetY, (int)(this.iWidth * this.fMovingPercentage * nScale), this.getImageID().getHeight(), this.fAngle, this.getMoveSrcX(), this.getFlipX());
        oSB.setColor(Color.WHITE);
    }
    
    protected int getMoveSrcX() {
        return MoveUnits_Line.MOVE_SRC_X;
    }
    
    protected boolean getFlipX() {
        return CFG.linesManager.moveLandFlipX;
    }
    
    protected Image getImageID() {
        return CFG.linesManager.moveLandImage;
    }
    
    protected final int getFromProvinceID() {
        return this.fromProvinceID;
    }
    
    protected final void setFromProvinceID(final int fromProvinceID) {
        this.fromProvinceID = fromProvinceID;
    }
    
    protected final int getToProvinceID() {
        return this.toProvinceID;
    }
    
    protected final void setToProvinceID(final int toProvinceID) {
        this.toProvinceID = toProvinceID;
    }
    
    protected final int getWidth() {
        return this.iWidth;
    }
    
    protected final void setWidth(final int iWidth) {
        this.iWidth = iWidth;
    }
    
    protected final float getAngle() {
        return this.fAngle;
    }
    
    protected final void setAngle(final float fAngle) {
        this.fAngle = fAngle;
    }
    
    protected final float getMovingPercentage() {
        return this.fMovingPercentage;
    }
    
    protected final void updateMoveTime() {
        this.lMovingTime = System.currentTimeMillis();
        this.fMovingPercentage = 0.1f;
    }
    
    static {
        MoveUnits_Line.MOVE_SRC_X = 0;
        MoveUnits_Line.MOVE_WIDTH = 0;
    }
}
