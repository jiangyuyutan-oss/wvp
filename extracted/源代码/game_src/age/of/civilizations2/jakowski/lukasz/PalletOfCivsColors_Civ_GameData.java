// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class PalletOfCivsColors_Civ_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Color_GameData oColor;
    
    protected PalletOfCivsColors_Civ_GameData(final Color_GameData oColor) {
        this.setColor(oColor);
    }
    
    protected final Color_GameData getColor() {
        return this.oColor;
    }
    
    protected final void setColor(final Color_GameData oColor) {
        this.oColor = oColor;
    }
}
