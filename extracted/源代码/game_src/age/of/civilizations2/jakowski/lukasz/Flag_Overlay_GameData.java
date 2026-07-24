// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

public class Flag_Overlay_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    protected int iOverlayID;
    protected Color_GameData oColor;
    protected int iPosX;
    protected int iPosY;
    protected int iWidth;
    protected int iHeight;
    
    protected Flag_Overlay_GameData(final int iOverlayID) {
        this.iOverlayID = 0;
        this.oColor = new Color_GameData(1.0f, 1.0f, 1.0f);
        this.iPosX = 0;
        this.iPosY = 0;
        this.iWidth = 0;
        this.iHeight = 0;
        this.iOverlayID = iOverlayID;
    }
}
