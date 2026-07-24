// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

class Civilization_ServiceRibbon_GameData implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String sSRTAG;
    private List<Color_GameData> lColors;
    
    Civilization_ServiceRibbon_GameData() {
        this.lColors = new ArrayList<Color_GameData>();
    }
    
    protected final String getSRTAG() {
        return this.sSRTAG;
    }
    
    protected final void setSRTAG(final String sSRTAG) {
        this.sSRTAG = sSRTAG;
    }
    
    protected final List<Color_GameData> getColors() {
        return this.lColors;
    }
    
    protected final Color_GameData getColor(final int i) {
        return this.lColors.get(i);
    }
}
