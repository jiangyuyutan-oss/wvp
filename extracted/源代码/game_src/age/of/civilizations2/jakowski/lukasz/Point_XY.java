// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

class Point_XY
{
    private int iPosX;
    private int iPosY;
    
    protected Point_XY(final int nPosX, final int nPosY) {
        this.iPosX = nPosX;
        this.iPosY = nPosY;
    }
    
    protected final int getPosX() {
        return this.iPosX;
    }
    
    protected final void setPosX(final int iPosX) {
        this.iPosX = iPosX;
    }
    
    protected final int getPosY() {
        return this.iPosY;
    }
    
    protected final void setPosY(final int iPosY) {
        this.iPosY = iPosY;
    }
}
