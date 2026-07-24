// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Continent_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sName;
    private float fR;
    private float fG;
    private float fB;
    
    protected Continent_GameData() {
        this.sName = "";
    }
    
    protected final String getName() {
        return this.sName;
    }
    
    protected final void setName(final String sName) {
        this.sName = sName;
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
