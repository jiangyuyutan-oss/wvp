// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class ServiceRibbon_Overlay_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private int iPosX;
    private int iWidth;
    private boolean reflected;
    
    protected ServiceRibbon_Overlay_GameData(final int iPosX, final int iWidth, final boolean reflected) {
        this.iPosX = iPosX;
        this.iWidth = iWidth;
        this.reflected = reflected;
    }
    
    protected final int getPosX() {
        return this.iPosX;
    }
    
    protected final void setPosX(final int iPosX) {
        this.iPosX = iPosX;
    }
    
    protected final int getWidth() {
        return this.iWidth;
    }
    
    protected final void setWidth(final int iWidth) {
        this.iWidth = iWidth;
    }
    
    protected final boolean getReflected() {
        return this.reflected;
    }
    
    protected final void setReflected(final boolean reflected) {
        this.reflected = reflected;
    }
}
