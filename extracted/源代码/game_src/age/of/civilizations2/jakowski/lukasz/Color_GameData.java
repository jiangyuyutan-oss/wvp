// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Color_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private float fR;
    private float fG;
    private float fB;
    
    protected Color_GameData(final float fR, final float fG, final float fB) {
        this.fR = fR;
        this.fB = fB;
        this.fG = fG;
    }
    
    protected final float getR() {
        return this.fR;
    }
    
    protected final void setR(final float fR) {
        this.fR = fR;
    }
    
    protected final float getG() {
        return this.fG;
    }
    
    protected final void setG(final float fG) {
        this.fG = fG;
    }
    
    protected final float getB() {
        return this.fB;
    }
    
    protected final void setB(final float fB) {
        this.fB = fB;
    }
}
