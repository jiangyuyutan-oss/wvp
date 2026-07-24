// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Province_Border_Line
{
    private int iPosX;
    private int iPosY;
    private int iWidth;
    private float fAngle;
    
    protected Province_Border_Line(final int nPosX, final int nPosY, final int nPosX2, final int nPosY2) {
        this.iPosX = nPosX;
        this.iPosY = nPosY;
        this.iWidth = (int)Math.ceil(Math.sqrt((nPosX2 - nPosX) * (nPosX2 - nPosX) + (nPosY - nPosY2) * (nPosY - nPosY2)));
        this.fAngle = (float)(Math.atan2(nPosY - nPosY2, -nPosX + nPosX2) * 180.0 / 3.141592653589793);
    }
    
    protected int getPosX() {
        return this.iPosX;
    }
    
    protected int getPosY() {
        return this.iPosY;
    }
    
    protected int getWidth() {
        return this.iWidth;
    }
    
    protected float getAngle() {
        return this.fAngle;
    }
}
